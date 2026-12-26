#!/usr/bin/env python3
"""Writes the mod's recipes, advancements, tags, compost values and villager trades for every LTS version.

The sources live in shared/data/ and are written once, in Minecraft 26.1's recipe format. This script
turns them into the files each Minecraft version reads and puts them in
<version>/common/src/generated/resources/, which the common project adds to its resources. It also
writes the list of compostable items as a Java class, which the loaders that register compost values
in code read, and the same for villager trades on versions that don't load them from data.

Run it after changing anything in shared/data/ and commit what it writes:

    python3 tools/generate_data.py           write the files
    python3 tools/generate_data.py --check   only check that the committed files are up to date (CI)

Sources
-------
shared/data/recipes/<name>.json, or <folder>/<name>.json
    A recipe in 26.1's format: ingredients are "namespace:item", "#namespace:tag" or a list of items.
    Smoking and blasting times are given the way 26.2 and older count them (half a furnace's time).
    Farmer's Delight's cooking pot ("farmersdelight:cooking") and cutting board ("farmersdelight:cutting")
    recipes are written in the format Farmer's Delight uses on 26.1.
    Keys starting with "$" are for this script and are left out of the output:
      "$versions": [...]          only write it for these Minecraft versions
      "$unlocked_by": [...]       the ingredients that unlock it in the recipe book, instead of the ones
                                  worked out from the recipe
      "$requires_mods": [...]     only load it, and its advancement, when these mods are installed
      "$unless_mods": [...]       only load it, and its advancement, when these mods are not installed
    The last two are written as each loader's own load conditions, side by side in the same file:
    Fabric, Forge and NeoForge each read theirs and ignore the others'.

shared/data/advancements/<name>.json
    One advancement of the mod's own tab, which is given for eating things:
      "parent"            the advancement it comes after; the one without a parent is the tab itself
      "display"           "icon" (an item's "id", and "custom_data" for its variant), and if needed "frame",
                          "background", "show_toast" and "announce_to_chat", as in 26.1's format
      "eats"              what to eat: a list of items, "#namespace:tag"s and objects with an item's "id" and
                          "custom_data", or "every_food" for everything the mod adds that can be eaten or drunk
      "needs"             "all" of them (the default) or "any"
      "rewards"           as in 26.1's format
    The title and description are the translations advancements.food_enhancements.<name>.title and
    .description, which every language file must have.

shared/data/tags/<registry>/<namespace>/<path>.json
    A tag ("item" or "entity_type" registry). A value can be a string or an object with "id" and
    "required": false for entries from other mods. A value object, or the whole file, can carry
    "$versions": [...] to only be written for those versions.

shared/data/compostables.json
    {"item name": chance}: the chance (0.3, 0.5, 0.65, 0.85 or 1.0, as in vanilla) that the item
    raises a composter's level.

shared/data/villager_trade/<profession>/<level>/<name>.json
    A villager trade in 26.1's format (wants, gives, max_uses, xp, reputation_discount). 26.1 and newer
    read it as data and get it added to the vanilla minecraft:<profession>/level_<level> trade tag;
    older versions get it as a Java class that the loaders register.
"""

import argparse
import filecmp
import json
import shutil
import sys
import tempfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SOURCE = ROOT / 'shared' / 'data'
LANG = ROOT / 'shared' / 'resources' / 'assets' / 'food_enhancements' / 'lang'
MOD_ID = 'food_enhancements'
JAVA_PACKAGE = 'com.isensehostility.food_enhancements.init'

# What changes from one Minecraft version to the next.
VERSIONS = {
    '1.20.1': {
        'plural_dirs': True,            # data/<ns>/recipes, advancements, tags/items
        'object_ingredients': True,     # {"item": ...} / {"tag": ...}
        'result_key': 'item',           # results name their item with "item" ...
        'cooking_result_string': True,  # ... and cooking results are a bare item id
        'item_predicate_lists': True,   # advancement item predicates: {"items": [...]} / {"tag": ...}
        'recipe_unlocked_key': 'recipe',
        'telemetry_flag': True,
        'nbt_items': True,              # items carry NBT, not components
        'background_paths': True,       # advancement backgrounds are a texture's full path
        'fast_cooking_factor': 1,
        'neoforge_compostables': False,
        'data_trades': False,           # trades are registered in code, not loaded from data
        'legacy_conditions': True,      # Forge's "conditions" list; there's no NeoForge build
        'nested_chance_results': False,  # Farmer's Delight cutting results: {"item": id, "count": n}
    },
    '1.21.1': {
        'plural_dirs': False,
        'object_ingredients': True,
        'result_key': 'id',
        'cooking_result_string': False,
        'item_predicate_lists': False,
        'recipe_unlocked_key': 'recipe',
        'telemetry_flag': False,
        'nbt_items': False,
        'background_paths': True,
        'fast_cooking_factor': 1,
        'neoforge_compostables': True,
        'data_trades': False,
        'legacy_conditions': False,     # Forge's "forge:condition" and NeoForge's "neoforge:conditions"
        'nested_chance_results': True,  # {"item": {"id": id, "count": n}}
    },
    '26.1': {
        'plural_dirs': False,
        'object_ingredients': False,
        'result_key': 'id',
        'cooking_result_string': False,
        'item_predicate_lists': False,
        'recipe_unlocked_key': 'recipe',
        'telemetry_flag': False,
        'nbt_items': False,
        'background_paths': False,
        'fast_cooking_factor': 1,
        'neoforge_compostables': True,
        'data_trades': True,
        'legacy_conditions': False,     # Forge's "forge:condition" and NeoForge's "neoforge:conditions"
        'nested_chance_results': True,  # {"item": {"id": id, "count": n}}
    },
    '26.4': {
        'plural_dirs': False,
        'object_ingredients': False,
        'result_key': 'id',
        'cooking_result_string': False,
        'item_predicate_lists': False,
        # Since 26.3 the criterion takes a list of recipes.
        'recipe_unlocked_key': 'recipes',
        'telemetry_flag': False,
        'nbt_items': False,
        'background_paths': False,
        # Since 26.3 smokers and blast furnaces take a furnace's time and cook twice as fast.
        'fast_cooking_factor': 2,
        # NeoForge's compostables data map is gone: compost values are an item component.
        'neoforge_compostables': False,
        'data_trades': True,
        'legacy_conditions': False,     # Forge's "forge:condition" and NeoForge's "neoforge:conditions"
        'nested_chance_results': True,  # {"item": {"id": id, "count": n}}
    },
}

COOKING_TYPES = {'minecraft:smelting', 'minecraft:smoking', 'minecraft:blasting', 'minecraft:campfire_cooking'}
FAST_COOKING_TYPES = {'minecraft:smoking', 'minecraft:blasting'}

# Ingredients that are in so many recipes that having one shouldn't unlock them all.
COMMON_INGREDIENTS = {
    'minecraft:stick', 'minecraft:glass_bottle', 'minecraft:bowl', 'minecraft:sugar',
    '#food_enhancements:shears',
}

# Recipe results that aren't food, for the recipe book folder their advancement goes in.
NOT_FOOD = {
    'food_enhancements:honeyed_wheat', 'food_enhancements:fish_bones', 'food_enhancements:bowl_of_water',
    'food_enhancements:bowl_of_fish_bones', 'minecraft:pumpkin',
}

# Foods whose recipe can be left out for another mod's version of them, and the tag that has both.
FOOD_TAGS = {
    'food_enhancements:fried_egg': '#food_enhancements:fried_eggs',
}

COMPOST_CHANCES = (0.3, 0.5, 0.65, 0.85, 1.0)


def load(path):
    with open(path, encoding='utf-8') as file:
        return json.load(file)


def dump(path, data):
    path.parent.mkdir(parents=True, exist_ok=True)
    with open(path, 'w', encoding='utf-8', newline='\n') as file:
        file.write(json.dumps(data, indent=2, ensure_ascii=False) + '\n')


def applies(entry, version):
    return not isinstance(entry, dict) or version in entry.get('$versions', VERSIONS)


def strip(data):
    """The data without this script's own keys."""
    if isinstance(data, dict):
        return {key: strip(value) for key, value in data.items() if not key.startswith('$')}
    if isinstance(data, list):
        return [strip(value) for value in data]
    return data


def data_dir(out, version, kind):
    plural = {'recipe': 'recipes', 'advancement': 'advancements', 'item': 'items', 'entity_type': 'entity_types',
              'villager_trade': 'villager_trades'}
    name = plural[kind] if VERSIONS[version]['plural_dirs'] else kind
    return out / version / 'common' / 'src' / 'generated' / 'resources' / 'data', name


# Recipes

def ingredient(spec, version):
    if isinstance(spec, list):
        return [ingredient(item, version) for item in spec]
    if not VERSIONS[version]['object_ingredients']:
        return spec
    return {'tag': spec[1:]} if spec.startswith('#') else {'item': spec}


def item_stack(stack, version):
    converted = {VERSIONS[version]['result_key']: stack['id']}
    if stack.get('count', 1) != 1:
        converted['count'] = stack['count']
    return converted


def result(recipe, version):
    settings = VERSIONS[version]
    stack = recipe['result']
    if recipe['type'] == 'farmersdelight:cutting':
        # A list of results, each with an optional chance.
        converted = []
        for entry in stack:
            if settings['nested_chance_results']:
                converted_entry = {'item': item_stack(entry['item'], version)}
            else:
                converted_entry = item_stack(entry['item'], version)
            if 'chance' in entry:
                converted_entry['chance'] = entry['chance']
            converted.append(converted_entry)
        return converted
    if recipe['type'] in COOKING_TYPES and settings['cooking_result_string']:
        if stack.get('count', 1) != 1:
            raise ValueError(f'{version} cooking recipes can only make one item')
        return stack['id']
    return item_stack(stack, version)


def result_id(recipe):
    """The item the recipe makes (the first one, for the cutting board)."""
    stack = recipe['result']
    return stack[0]['item']['id'] if isinstance(stack, list) else stack['id']


def convert_recipe(recipe, version):
    converted = {}
    for key, value in strip(recipe).items():
        if key == 'ingredient':
            value = ingredient(value, version)
        elif key == 'ingredients':
            value = [ingredient(spec, version) for spec in value]
        elif key == 'key':
            value = {symbol: ingredient(spec, version) for symbol, spec in value.items()}
        elif key == 'result':
            value = result(recipe, version)
        elif key == 'container':
            # The item a cooking pot meal is served in.
            value = item_stack(value, version)
        elif key == 'tool':
            # The item a cutting board recipe is cut with.
            value = ingredient(value, version)
        elif key == 'cookingtime' and recipe['type'] in FAST_COOKING_TYPES:
            value = value * VERSIONS[version]['fast_cooking_factor']
        converted[key] = value
    return converted


def recipe_ingredients(recipe):
    if 'ingredient' in recipe:
        specs = [recipe['ingredient']]
    elif 'ingredients' in recipe:
        specs = recipe['ingredients']
    else:
        specs = [recipe['key'][symbol] for row in recipe['pattern'] for symbol in row if symbol != ' ']
    flat = []
    for spec in specs:
        for item in spec if isinstance(spec, list) else [spec]:
            if item not in flat:
                flat.append(item)
    return flat


def unlocked_by(recipe):
    if '$unlocked_by' in recipe:
        return recipe['$unlocked_by']
    ingredients = recipe_ingredients(recipe)
    specific = [spec for spec in ingredients if spec not in COMMON_INGREDIENTS]
    return specific or ingredients


def criterion_name(spec):
    return 'has_' + spec.lstrip('#').split(':', 1)[1].replace('/', '_')


def item_predicate(spec, version):
    if VERSIONS[version]['item_predicate_lists']:
        return {'tag': spec[1:]} if spec.startswith('#') else {'items': [spec]}
    return {'items': spec}


def load_conditions(source, version):
    """Each loader's conditions for loading a file that needs, or must not have, other mods."""
    required = source.get('$requires_mods', [])
    excluded = source.get('$unless_mods', [])
    if not required and not excluded:
        return {}
    fabric, forge, neoforge = [], [], []
    if required:
        fabric.append({'condition': 'fabric:all_mods_loaded', 'values': required})
        forge += [{'type': 'forge:mod_loaded', 'modid': mod} for mod in required]
        neoforge += [{'type': 'neoforge:mod_loaded', 'modid': mod} for mod in required]
    for mod in excluded:
        fabric.append({'condition': 'fabric:not', 'value': {'condition': 'fabric:all_mods_loaded', 'values': [mod]}})
        forge.append({'type': 'forge:not', 'value': {'type': 'forge:mod_loaded', 'modid': mod}})
        neoforge.append({'type': 'neoforge:not', 'value': {'type': 'neoforge:mod_loaded', 'modid': mod}})
    conditions = {'fabric:load_conditions': fabric}
    if VERSIONS[version]['legacy_conditions']:
        conditions['conditions'] = forge
    else:
        if len(forge) != 1:
            raise ValueError('Forge takes a single condition: give one mod in $requires_mods or $unless_mods')
        conditions['forge:condition'] = forge[0]
        conditions['neoforge:conditions'] = neoforge
    return conditions


def advancement(recipe_id, recipe, version):
    settings = VERSIONS[version]
    criteria = {}
    for spec in unlocked_by(recipe):
        criteria[criterion_name(spec)] = {
            'conditions': {'items': [item_predicate(spec, version)]},
            'trigger': 'minecraft:inventory_changed',
        }
    criteria['has_the_recipe'] = {
        'conditions': {settings['recipe_unlocked_key']: recipe_id},
        'trigger': 'minecraft:recipe_unlocked',
    }
    data = {
        'parent': 'minecraft:recipes/root',
        'criteria': criteria,
        'requirements': [['has_the_recipe'] + [name for name in criteria if name != 'has_the_recipe']],
        'rewards': {'recipes': [recipe_id]},
    }
    if settings['telemetry_flag']:
        data['sends_telemetry_event'] = False
    return data


def write_recipes(out, version):
    data, recipes_dir = data_dir(out, version, 'recipe')
    _, advancements_dir = data_dir(out, version, 'advancement')
    count = 0
    for path in sorted((SOURCE / 'recipes').rglob('*.json')):
        recipe = load(path)
        if not applies(recipe, version):
            continue
        relative = path.relative_to(SOURCE / 'recipes')
        recipe_id = f'{MOD_ID}:{relative.with_suffix("").as_posix()}'
        conditions = load_conditions(recipe, version)
        dump(data / MOD_ID / recipes_dir / relative, conditions | convert_recipe(recipe, version))
        count += 1
        folder = 'misc' if result_id(recipe) in NOT_FOOD else 'food'
        dump(data / MOD_ID / advancements_dir / 'recipes' / folder / relative,
             conditions | advancement(recipe_id, recipe, version))
    return count


# The mod's own advancements

def foods():
    """Everything the mod adds that can be eaten or drunk, which is every item it names except NOT_FOOD."""
    prefix = f'item.{MOD_ID}.'
    items = [f'{MOD_ID}:{key.removeprefix(prefix)}' for key in load(LANG / 'en_us.json') if key.startswith(prefix)]
    return [FOOD_TAGS.get(item, item) for item in items if item not in NOT_FOOD]


def snbt(custom_data):
    """Custom data as text, because plain JSON numbers don't tell which kind of number they are."""
    return '{' + ','.join(f'{key}:{value}' for key, value in custom_data.items()) + '}'


def eaten(spec, version):
    """The name and the conditions of the criterion for eating something."""
    if isinstance(spec, str):
        return spec.lstrip('#').split(':', 1)[1].replace('/', '_'), {'item': item_predicate(spec, version)}
    item = item_predicate(spec['id'], version)
    if VERSIONS[version]['nbt_items']:
        item['nbt'] = snbt(spec['custom_data'])
    else:
        item['predicates'] = {'minecraft:custom_data': snbt(spec['custom_data'])}
    return '_'.join(f'{key}_{value}' for key, value in spec['custom_data'].items()), {'item': item}


def display(source, name, version):
    settings = VERSIONS[version]
    shown = dict(source)
    icon = {settings['result_key']: source['icon']['id']}
    if 'custom_data' in source['icon']:
        if settings['nbt_items']:
            icon['nbt'] = snbt(source['icon']['custom_data'])
        else:
            icon['components'] = {'minecraft:custom_data': snbt(source['icon']['custom_data'])}
    shown['icon'] = icon
    if 'background' in source and settings['background_paths']:
        namespace, path = source['background'].split(':', 1)
        shown['background'] = f'{namespace}:textures/{path}.png'
    for text in ('title', 'description'):
        shown[text] = {'translate': f'advancements.{MOD_ID}.{name}.{text}'}
    return shown


def write_advancements(out, version):
    data, advancements_dir = data_dir(out, version, 'advancement')
    languages = {path.name: load(path) for path in sorted(LANG.glob('*.json'))}
    count = 0
    for path in sorted((SOURCE / 'advancements').glob('*.json')):
        source, name = load(path), path.stem
        converted = {'parent': source['parent']} if 'parent' in source else {}
        converted['display'] = display(source['display'], name, version)
        for text in ('title', 'description'):
            for language, translations in languages.items():
                if converted['display'][text]['translate'] not in translations:
                    raise ValueError(f'{language} has no {converted["display"][text]["translate"]}')
        eats = foods() if source['eats'] == 'every_food' else source['eats']
        criteria = {}
        for spec in eats:
            criterion, conditions = eaten(spec, version)
            criteria[criterion] = {'conditions': conditions, 'trigger': 'minecraft:consume_item'}
        converted['criteria'] = criteria
        converted['requirements'] = [list(criteria)] if source.get('needs') == 'any' else [[criterion] for criterion in criteria]
        if 'rewards' in source:
            converted['rewards'] = source['rewards']
        if VERSIONS[version]['telemetry_flag']:
            converted['sends_telemetry_event'] = False
        dump(data / MOD_ID / advancements_dir / f'{name}.json', converted)
        count += 1
    return count


# Tags

def write_tags(out, version):
    count = 0
    for path in sorted((SOURCE / 'tags').glob('*/*/**/*.json')):
        registry, namespace, *rest = path.relative_to(SOURCE / 'tags').parts
        tag = load(path)
        if not applies(tag, version):
            continue
        values = [strip(value) for value in tag['values'] if applies(value, version)]
        data, tags_dir = data_dir(out, version, registry)
        dump(data / namespace / 'tags' / tags_dir / Path(*rest), {'replace': False, 'values': values})
        count += 1
    return count


# Compost values

def compostables():
    chances = load(SOURCE / 'compostables.json')
    for name, chance in chances.items():
        if chance not in COMPOST_CHANCES:
            raise ValueError(f'{name}: compost chance {chance} is not one of {COMPOST_CHANCES}')
    return chances


def write_compostables(out, version):
    chances = compostables()
    if VERSIONS[version]['neoforge_compostables']:
        data, _ = data_dir(out, version, 'item')
        values = {f'{MOD_ID}:{name}': {'chance': chance} for name, chance in chances.items()}
        dump(data / 'neoforge' / 'data_maps' / 'item' / 'compostables.json', {'values': values})

    entries = ',\n'.join(f'            Map.entry("{name}", {chance}F)' for name, chance in chances.items())
    java = f'''// Written by tools/generate_data.py from shared/data/compostables.json: change that file and run the script.
package {JAVA_PACKAGE};

import java.util.Map;

/** The mod's items that go in a composter, and the chance that each raises its level. */
public final class Compostables {{

    /** Item name (in the mod's namespace) to the chance, from 0 to 1, that it raises the composter's level. */
    public static final Map<String, Float> CHANCES = Map.ofEntries(
{entries}
    );

    private Compostables() {{
    }}
}}
'''
    path = out / version / 'common' / 'src' / 'main' / 'java' / Path(*JAVA_PACKAGE.split('.')) / 'Compostables.java'
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(java, encoding='utf-8', newline='\n')


# Villager trades

def trades():
    """(profession, level, name, trade) for every trade, in a stable order."""
    found = []
    for path in sorted((SOURCE / 'villager_trade').glob('*/*/*.json')):
        profession, level = path.parent.parent.name, int(path.parent.name)
        if not 1 <= level <= 5:
            raise ValueError(f'{path}: villager levels go from 1 to 5')
        found.append((profession, level, path.stem, load(path)))
    return found


def java_string(value):
    return json.dumps(value)


def write_trades(out, version):
    found = trades()
    if VERSIONS[version]['data_trades']:
        data, _ = data_dir(out, version, 'item')
        levels = {}
        for profession, level, name, trade in found:
            dump(data / MOD_ID / 'villager_trade' / profession / str(level) / f'{name}.json', trade)
            levels.setdefault((profession, level), []).append(f'{MOD_ID}:{profession}/{level}/{name}')
        for (profession, level), values in levels.items():
            # The vanilla trade sets pick from these tags, so a trade in one can be offered at that level.
            dump(data / 'minecraft' / 'tags' / 'villager_trade' / profession / f'level_{level}.json',
                 {'replace': False, 'values': values})
        return len(found)

    entries = []
    for profession, level, name, trade in found:
        wants, gives = trade['wants'], trade['gives']
        entries.append(
            f'            new Trade({java_string(profession)}, {level}, '
            f'{java_string(wants["id"])}, {wants.get("count", 1)}, {java_string(gives["id"])}, {gives.get("count", 1)}, '
            f'{trade.get("max_uses", 4)}, {trade.get("xp", 1)}, {trade.get("reputation_discount", 0.0)}F)')
    java = f'''// Written by tools/generate_data.py from shared/data/villager_trade/: change those files and run the script.
package {JAVA_PACKAGE};

import java.util.List;

/** The trades the mod adds to villagers, which the loaders register. */
public final class Trades {{

    /**
     * A villager of {{@code profession}} (a vanilla profession's name) at {{@code level}} (1 to 5) takes
     * {{@code wantsCount}} of the item {{@code wants}} for {{@code givesCount}} of the item {{@code gives}}.
     */
    public record Trade(String profession, int level, String wants, int wantsCount, String gives, int givesCount,
                        int maxUses, int xp, float priceMultiplier) {{
    }}

    public static final List<Trade> TRADES = List.of(
{',\n'.join(entries)}
    );

    private Trades() {{
    }}
}}
'''
    path = out / version / 'common' / 'src' / 'main' / 'java' / Path(*JAVA_PACKAGE.split('.')) / 'Trades.java'
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(java, encoding='utf-8', newline='\n')
    return len(found)


def generate(out):
    for version in VERSIONS:
        shutil.rmtree(out / version / 'common' / 'src' / 'generated', ignore_errors=True)
        recipes = write_recipes(out, version)
        advancements = write_advancements(out, version)
        tags = write_tags(out, version)
        write_compostables(out, version)
        villager_trades = write_trades(out, version)
        print(f'Minecraft {version}: {recipes} recipes, {advancements} advancements, {tags} tags, '
              f'{villager_trades} villager trades')


def outputs(base, version):
    """Every file this script writes for one version, relative to the repository root."""
    generated = base / version / 'common' / 'src' / 'generated'
    files = {path.relative_to(base) for path in generated.rglob('*') if path.is_file()}
    java = Path(version, 'common', 'src', 'main', 'java', *JAVA_PACKAGE.split('.'))
    files.add(java / 'Compostables.java')
    if not VERSIONS[version]['data_trades']:
        files.add(java / 'Trades.java')
    return files


def check():
    with tempfile.TemporaryDirectory() as temp:
        out = Path(temp)
        generate(out)
        stale = []
        for version in VERSIONS:
            expected = outputs(out, version)
            committed = outputs(ROOT, version)
            for path in sorted(expected | committed):
                if not (ROOT / path).is_file() or not (out / path).is_file() or not filecmp.cmp(ROOT / path, out / path, shallow=False):
                    stale.append(path)
        if stale:
            print('These generated files are out of date; run python3 tools/generate_data.py and commit them:')
            for path in stale:
                print(f'  {path}')
            return 1
        print('Generated files are up to date.')
        return 0


def main():
    parser = argparse.ArgumentParser(description=__doc__.split('\n')[0])
    parser.add_argument('--check', action='store_true', help='check that the committed files are up to date')
    args = parser.parse_args()
    if args.check:
        sys.exit(check())
    generate(ROOT)


if __name__ == '__main__':
    main()
