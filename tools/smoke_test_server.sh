#!/usr/bin/env bash
# Starts a loader's development server with a throwaway data pack that checks the mod in game, and
# fails if the server logs an error loading recipes, advancements, tags or loot tables, or a check
# fails. Run it after building the version, from anywhere:
#
#   tools/smoke_test_server.sh 26.4 neoforge
#
# The data pack checks that:
#   - illagers (pillager, illusioner) drop illager flesh and other mobs don't, and the other mob
#     drops the mod adds (loot rolled as if each mob had been killed);
#   - cows, mooshrooms and goats are in the entity tag that says what can be milked into a bottle;
#   - village house chests hold green apples and apple cider (loot rolled from the vanilla tables);
#   - farmers, butchers and fishermen offer the mod's food (level 2 villagers pick their trades as a
#     zombie turns them into zombie villagers, which keep them);
#   - composters take the mod's food (hoppers feed them toast, pies and bread);
#   - a furnace boils an egg and a smoker fries one, the recipes that make way for Farmer's Delight's
#     fried egg when it's installed;
#   - a smoker dries rotten flesh into jerky while a furnace doesn't, and a furnace roasts beetroot
#     and cooks bacon, and a smoker warms chocolate milk into hot cocoa and a furnace apple cider into
#     mulled cider, and red and green apples bake;
#   - shears cut a pumpkin into slices and lose one point of durability, or break on their last
#     one, while unbreakable ones stay as they are, and a pumpkin on its own still crafts into
#     vanilla's pumpkin seeds (1.21.1 and newer,
#     which have the crafter);
#   - a cake crafts into 7 slices and suspicious substance no longer crafts into slime balls (1.21.1
#     and newer);
#   - a bowl of water hands the glass bottle back and isn't food, shears cut a porkchop into 2
#     rashers, and sushi rolls, full breakfasts, s'mores, omelettes, mystery pies, pancakes,
#     apple pies, fish skewers, loaded potatoes, fish and chips, french toast and carrot cakes craft,
#     and milk bottles do for the milk in cakes and milk and honey bread (1.21.1 and newer);
#   - jelly, ice cream and caramel apples take their colour from the item tags, including from
#     ingredients a data pack adds to them (1.21.1 and newer);
#   - ice cream and jelly give the effect of their flavour (1.21.1 and newer: a fox that holds food
#     eats it after 30 seconds), and so does mulled cider, and hot soups, stews and drinks thaw a
#     frozen fox while a cold drink doesn't;
#   - the mod's items are in the tags other mods read and in the ones that say what animals eat (1.21.1
#     and newer, which have `execute if items`).
#
# On 1.20.1, crafting, flavours and tags are checked by a small test mod instead, which also checks
# filling a bowl on water and at a cauldron, feeding and milking animals, and that eating everything completes the mod's advancements, with a player:
# 1.20.1/common/src/smoke. It's only loaded by the run this script starts and isn't in the mod's jars.
set -euo pipefail

if [ $# -ne 2 ]; then
  echo "usage: $0 <minecraft version folder> <fabric|forge|neoforge>" >&2
  exit 2
fi
version=$1 loader=$2
root=$(cd "$(dirname "$0")/.." && pwd)
project="$root/$version"
[ -d "$project/$loader" ] || { echo "no $loader project in $version" >&2; exit 2; }

run="$project/$loader/runs/server"
log="$project/$loader/build/smoke-test.log"
mkdir -p "$run" "$(dirname "$log")"
rm -rf "$run/world" "$run/logs" "$run/crash-reports"

echo "eula=true" > "$run/eula.txt"
cat > "$run/server.properties" <<'PROPS'
online-mode=false
level-type=minecraft\:flat
generator-settings={"layers":[{"block":"minecraft:bedrock","height":1},{"block":"minecraft:grass_block","height":1}],"biome":"minecraft:plains"}
generate-structures=false
spawn-protection=0
server-port=0
function-permission-level=4
PROPS

# The data pack: a load function that sets the checks up and a check function that runs once the
# crafters and the hopper have had time to work.
case "$version" in
  1.20.1)
    functions=functions item_tags=tags/items task=runSmokeServer
    mcmeta='{"pack":{"pack_format":15,"description":"Food Enhancements smoke test"}}'
    newer=false ;;
  1.21.1)
    functions=function item_tags=tags/item task=runServer
    mcmeta='{"pack":{"pack_format":48,"description":"Food Enhancements smoke test"}}'
    newer=true ;;
  *)
    functions=function item_tags=tags/item task=runServer
    mod_mcmeta="$project/common/src/main/resources/pack.mcmeta"
    min=$(grep -o '"min_format": *[0-9]*' "$mod_mcmeta" | grep -o '[0-9]*$')
    max=$(grep -o '"max_format": *[0-9]*' "$mod_mcmeta" | grep -o '[0-9]*$')
    mcmeta="{\"pack\":{\"min_format\":$min,\"max_format\":$max,\"description\":\"Food Enhancements smoke test\"}}"
    newer=true ;;
esac
case "$version" in
  26.*) egg=minecraft:blue_egg ;;
  *) egg=minecraft:egg ;;
esac

pack="$run/world/datapacks/fe_smoke"
mkdir -p "$pack/data/fe_smoke/$functions" "$pack/data/minecraft/tags/$functions"
echo "$mcmeta" > "$pack/pack.mcmeta"
echo '{"values":["fe_smoke:start"]}' > "$pack/data/minecraft/tags/$functions/load.json"
# Ingredients a data pack adds: beetroot flavours jelly and ice cream red, a potato passes for a green apple
mkdir -p "$pack/data/food_enhancements/$item_tags/flavours" "$pack/data/food_enhancements/$item_tags/apples"
echo '{"values":["minecraft:beetroot"]}' > "$pack/data/food_enhancements/$item_tags/flavours/red.json"
echo '{"values":["minecraft:potato"]}' > "$pack/data/food_enhancements/$item_tags/apples/green.json"
start="$pack/data/fe_smoke/$functions/start.mcfunction"
check="$pack/data/fe_smoke/$functions/check.mcfunction"
finish="$pack/data/fe_smoke/$functions/finish.mcfunction"

# The effect each flavour of ice cream gives, in the order of the numbers it stores; white (6) cures instead
flavour_effects=(regeneration jump_boost haste speed slow_falling cure health_boost fire_resistance)

# Food a hopper feeds into a composter of its own, besides toast
composted=(apple_pie sweet_berry_pie glow_berry_pie milk_and_honey_bread baked_apple french_toast carrot_cake)

# What thaws whoever has it, and at the end a drink that doesn't
thawing=(pumpkin_soup fish_soup spider_soup bat_soup fiery_stew fungi_stew fish_stock hot_cocoa mulled_cider apple_cider)

negate() { # turns "if ..." into "unless ..." and back
  case "$1" in if\ *) echo "unless ${1#if }" ;; unless\ *) echo "if ${1#unless }" ;; esac
}
check_line() { # <condition> <description>
  echo "execute $1 run say SMOKE OK: $2"
  echo "execute $(negate "$1") run say SMOKE FAIL: $2"
}

{
  # Two chunks: some of the checks sit past x = 15
  echo "forceload add 0 0 31 15"
  # Drops, rolled 20 times each as if the mob had been killed
  x=0
  for test in pillager:illager_flesh:drops illusioner:illager_flesh:drops zombie:illager_flesh:never \
              spider:spider_leg:drops cave_spider:cave_spider_leg:drops squid:squid_tentacle:drops \
              glow_squid:glow_squid_tentacle:drops bat:bat_wing:drops; do
    IFS=: read -r mob item expect <<< "$test"
    echo "setblock $x -50 0 minecraft:chest"
    echo "summon minecraft:$mob $x -50 4 {NoAI:1b,Silent:1b,Invulnerable:1b,Tags:[\"fe_smoke\"]}"
    for _ in $(seq 1 20); do echo "loot insert $x -50 0 kill @e[type=minecraft:$mob,tag=fe_smoke,limit=1]"; done
    if [ "$expect" = drops ]; then
      check_line "if data block $x -50 0 Items[{id:\"food_enhancements:$item\"}]" "$mob drops $item"
    else
      check_line "unless data block $x -50 0 Items[{id:\"food_enhancements:$item\"}]" "$mob drops no $item"
    fi
    x=$((x + 2))
  done
  echo "tp @e[tag=fe_smoke] 0 -400 0"

  # The animals that can be milked into a glass bottle
  for mob in cow mooshroom goat pig; do
    echo "summon minecraft:$mob 4 -50 6 {NoAI:1b,Silent:1b,Invulnerable:1b,Tags:[\"fe_smoke_milk\"]}"
    if [ "$mob" = pig ]; then expect=unless; else expect=if; fi
    check_line "$expect entity @e[type=#food_enhancements:gives_milk,tag=fe_smoke_milk]" "$mob is $([ "$mob" = pig ] && echo "not ")in #food_enhancements:gives_milk"
    echo "tag @e[tag=fe_smoke_milk] add fe_smoke_milked"
    echo "tag @e[tag=fe_smoke_milk] remove fe_smoke_milk"
    echo "tp @e[tag=fe_smoke_milked] 0 -400 0"
  done

  # Village house chests, rolled 15 times each; the items land on the ground, as there are too many for a chest
  for house in plains taiga savanna snowy desert; do
    for _ in $(seq 1 15); do echo "loot spawn 2 -60 14 loot minecraft:chests/village/village_${house}_house"; done
  done
  check_line "if entity @e[type=minecraft:item,nbt={Item:{id:\"food_enhancements:green_apple\"}}]" "village houses hold green apples"
  check_line "if entity @e[type=minecraft:item,nbt={Item:{id:\"food_enhancements:apple_cider\"}}]" "village houses hold apple cider"
  echo "kill @e[type=minecraft:item]"

  # A villager picks its trades the first time something asks for them. A zombie that kills one on
  # Hard does: it turns the villager into a zombie villager that keeps the trades, and saves them
  # (since 26.4, a villager saves no trades it hasn't picked yet). A level 2 villager offers 2 of its
  # level's trades, so with 20 of them one is all but sure to offer the mod's.
  echo "difficulty hard"
  echo "summon minecraft:zombie 10 -50 14 {NoAI:1b,Silent:1b,Invulnerable:1b,PersistenceRequired:1b,Tags:[\"fe_smoke_zombie\"]}"
  for test in farmer:green_apple butcher:cooked_chicken_skewer fisherman:sushi_roll; do
    profession=${test%%:*} item=${test#*:}
    for _ in $(seq 1 20); do
      echo "summon minecraft:villager 6 -50 14 {NoAI:1b,Silent:1b,Tags:[\"fe_smoke_$profession\"],VillagerData:{profession:\"minecraft:$profession\",level:2,type:\"minecraft:plains\"}}"
    done
    echo "execute as @e[type=minecraft:villager,tag=fe_smoke_$profession] run damage @s 100 minecraft:mob_attack by @e[tag=fe_smoke_zombie,limit=1]"
    check_line "if entity @e[type=minecraft:zombie_villager,nbt={Offers:{Recipes:[{sell:{id:\"food_enhancements:$item\"}}]}}]" "$profession sells $item"
    echo "tp @e[type=minecraft:zombie_villager] 0 -400 0"
  done
  echo "tp @e[tag=fe_smoke_zombie] 0 -400 0"
  echo "difficulty easy"

  # A furnace boils an egg and a smoker fries one
  echo "setblock 4 -50 4 minecraft:furnace"
  echo "item replace block 4 -50 4 container.0 with $egg"
  echo "item replace block 4 -50 4 container.1 with minecraft:coal"
  echo "setblock 6 -50 4 minecraft:smoker"
  echo "item replace block 6 -50 4 container.0 with $egg"
  echo "item replace block 6 -50 4 container.1 with minecraft:coal"

  # A smoker dries rotten flesh into jerky and a furnace doesn't; a furnace roasts beetroot and cooks
  # bacon; a smoker warms chocolate milk and a furnace apple cider. Furnaces are in the first chunk, as the
  # other one starts ticking too late for them to finish in time
  for cook in "8:smoker:minecraft:rotten_flesh" "10:furnace:minecraft:rotten_flesh" "12:furnace:minecraft:beetroot" \
              "14:furnace:food_enhancements:bacon" "16:smoker:food_enhancements:chocolate_milk_bottle" \
              "2:furnace:food_enhancements:apple_cider"; do
    IFS=: read -r fx block input_ns input <<< "$cook"
    echo "setblock $fx -50 4 minecraft:$block"
    echo "item replace block $fx -50 4 container.0 with $input_ns:$input"
    echo "item replace block $fx -50 4 container.1 with minecraft:coal"
  done

  # Any apple bakes, in a furnace, a smoker or (too slow to check here) over a campfire
  for cook in "8:furnace:minecraft:apple" "10:smoker:food_enhancements:green_apple"; do
    IFS=: read -r fx block input_ns input <<< "$cook"
    echo "setblock $fx -50 2 minecraft:$block"
    echo "item replace block $fx -50 2 container.0 with $input_ns:$input"
    echo "item replace block $fx -50 2 container.1 with minecraft:coal"
  done

  # A hopper feeds toast (composts 85% of the time) into a composter
  echo "setblock 0 -51 8 minecraft:composter"
  echo "setblock 0 -50 8 minecraft:hopper[facing=down]"
  echo "item replace block 0 -50 8 container.0 with food_enhancements:toast 64"
  # The same for pies and bread: a hopper hands over enough of them to fill the composter
  x=0
  for item in "${composted[@]}"; do
    echo "setblock $x -21 8 minecraft:composter"
    echo "setblock $x -20 8 minecraft:hopper[facing=down]"
    echo "item replace block $x -20 8 container.0 with food_enhancements:$item 64"
    x=$((x + 2))
  done

  if $newer; then
    # Crafters craft into the chest below them when powered
    for c in "4:minecraft:pumpkin:minecraft:shears" "8:minecraft:pumpkin:" \
             "12:minecraft:pumpkin:minecraft:shears[minecraft:damage=237]" "16:minecraft:cake:" \
             "20:food_enhancements:suspicious_substance:"; do
      IFS=: read -r cx input_ns input tool <<< "$c"
      echo "setblock $cx -51 8 minecraft:chest"
      echo "setblock $cx -50 8 minecraft:crafter[orientation=down_north]"
      echo "item replace block $cx -50 8 container.0 with $input_ns:$input"
      [ -n "$tool" ] && echo "item replace block $cx -50 8 container.1 with $tool"
      echo "setblock $((cx + 1)) -50 8 minecraft:redstone_block"
    done

    # The same with any number of ingredients, one per slot
    for c in "4 -40 food_enhancements:smoldering_marshmallow minecraft:cookie minecraft:cocoa_beans" \
             "8 -40 $egg $egg food_enhancements:cooked_mushroom" \
             "12 -40 food_enhancements:illager_flesh minecraft:red_mushroom minecraft:wheat" \
             "16 -40 minecraft:wheat minecraft:wheat $egg food_enhancements:milk_bottle" \
             "20 -40 minecraft:pumpkin minecraft:shears[minecraft:unbreakable={}]" \
             "24 -40 minecraft:apple $egg minecraft:sugar" \
             "28 -40 food_enhancements:green_apple $egg minecraft:sugar" \
             "4 -50 minecraft:bowl minecraft:potion[minecraft:potion_contents=\"minecraft:water\"]" \
             "8 -50 minecraft:porkchop minecraft:shears" \
             "12 -50 minecraft:dried_kelp food_enhancements:fish_fillet" \
             "16 -50 food_enhancements:fried_egg food_enhancements:toast food_enhancements:cooked_bacon" \
             "20 -50 food_enhancements:golden_berries minecraft:snowball minecraft:sugar food_enhancements:milk_bottle" \
             "24 -50 minecraft:sugar food_enhancements:gelatin food_enhancements:gelatin minecraft:beetroot" \
             "28 -50 minecraft:potato food_enhancements:caramel" \
             "0 -40 minecraft:air minecraft:air food_enhancements:cooked_fish_fillet minecraft:air food_enhancements:cooked_fish_fillet minecraft:air minecraft:stick" \
             "4 -45 minecraft:baked_potato food_enhancements:cooked_bacon" \
             "8 -45 food_enhancements:cooked_fish_fillet minecraft:baked_potato" \
             "12 -45 minecraft:bread $egg food_enhancements:milk_bottle" \
             "16 -45 food_enhancements:grated_carrot food_enhancements:grated_carrot minecraft:wheat $egg minecraft:sugar" \
             "20 -45 food_enhancements:milk_bottle food_enhancements:milk_bottle food_enhancements:milk_bottle minecraft:sugar $egg minecraft:sugar minecraft:wheat minecraft:wheat minecraft:wheat" \
             "24 -45 food_enhancements:milk_bottle food_enhancements:milk_bottle food_enhancements:milk_bottle food_enhancements:honeyed_wheat food_enhancements:honeyed_wheat food_enhancements:honeyed_wheat" \
             "0 -50 food_enhancements:marshmallow minecraft:snowball minecraft:sugar food_enhancements:milk_bottle"; do
      read -r cx cy ingredients <<< "$c"
      echo "setblock $cx $((cy - 1)) 10 minecraft:chest"
      echo "setblock $cx $cy 10 minecraft:crafter[orientation=down_north]"
      slot=0
      for ingredient in $ingredients; do
        echo "item replace block $cx $cy 10 container.$slot with $ingredient"
        slot=$((slot + 1))
      done
      echo "setblock $((cx + 1)) $cy 10 minecraft:redstone_block"
    done

    # Foxes that hold ice cream in each flavour, one with jelly and one with mulled cider, each in a glass box. The one with white
    # ice cream has Nausea and Hunger. They are all in the first chunk, because the entities in the other
    # one can't be selected yet when this runs.
    fox=0
    for flavour in 1 2 3 4 5 6 7 8 jelly cider; do
      fx=$((fox % 4 * 3 + 2)) fz=$((fox / 4 * 4 + 2))
      fox=$((fox + 1))
      echo "fill $((fx - 1)) -31 $((fz - 1)) $((fx + 1)) -28 $((fz + 1)) minecraft:glass hollow"
      echo "summon minecraft:fox $fx -30 $fz {Silent:1b,PersistenceRequired:1b,Tags:[\"fe_smoke_fox_$flavour\"]}"
      if [ "$flavour" = jelly ]; then
        food="food_enhancements:jelly[minecraft:custom_data={jelly_type:5}]"
      elif [ "$flavour" = cider ]; then
        food="food_enhancements:mulled_cider"
      else
        food="food_enhancements:ice_cream[minecraft:custom_data={ice_cream_type:$flavour}]"
      fi
      echo "item replace entity @e[tag=fe_smoke_fox_$flavour] weapon.mainhand with $food"
    done
    echo "effect give @e[tag=fe_smoke_fox_6] minecraft:nausea 600"
    echo "effect give @e[tag=fe_smoke_fox_6] minecraft:hunger 600"

    # Foxes frozen for longer than the test takes, each in a glass box with something to thaw it. They
    # can't be hurt, as being frozen hurts.
    fox=0
    for item in "${thawing[@]}"; do
      fx=$((fox % 4 * 3 + 2)) fz=$((fox / 4 * 4 + 2))
      fox=$((fox + 1))
      echo "fill $((fx - 1)) -11 $((fz - 1)) $((fx + 1)) -8 $((fz + 1)) minecraft:glass hollow"
      echo "summon minecraft:fox $fx -10 $fz {Silent:1b,Invulnerable:1b,PersistenceRequired:1b,TicksFrozen:100000,Tags:[\"fe_smoke_frozen_$item\"]}"
      echo "item replace entity @e[tag=fe_smoke_frozen_$item] weapon.mainhand with food_enhancements:$item"
    done

    # Tags other mods read, and the ones that say what animals eat. A chest holds 27 of the items.
    animal_tests=("food_enhancements:pancakes #c:foods" \
                  "food_enhancements:green_apple #minecraft:horse_food" \
                  "food_enhancements:fish_fillet #minecraft:cat_food" \
                  "food_enhancements:fish_fillet #minecraft:ocelot_food" \
                  "food_enhancements:roasted_beetroot #minecraft:pig_food" \
                  "food_enhancements:grated_carrot #minecraft:pig_food" \
                  "food_enhancements:grated_carrot #minecraft:rabbit_food" \
                  "food_enhancements:roasted_pumpkin_seeds #minecraft:chicken_food" \
                  "food_enhancements:roasted_pumpkin_seeds #minecraft:parrot_food")
    case "$version" in
      26.*) animal_tests+=("food_enhancements:cooked_fish_fillet #minecraft:wolf_food") ;;
    esac
    echo "setblock 0 -50 12 minecraft:chest"
    echo "setblock 2 -50 12 minecraft:chest"
    slot=0
    for test in "food_enhancements:golden_berries #minecraft:piglin_loved" \
                "food_enhancements:illager_flesh #c:foods/raw_meat" \
                "food_enhancements:cooked_fish_fillet #c:foods/cooked_fish" \
                "food_enhancements:milk_bottle #c:drinks/milk" \
                "food_enhancements:pumpkin_soup #c:foods/soup" \
                "minecraft:shears #food_enhancements:shears" \
                "$egg #food_enhancements:eggs" \
                "food_enhancements:pumpkin_slice #food_enhancements:pumpkin_slices" \
                "minecraft:cod #food_enhancements:raw_fish" \
                "!minecraft:pufferfish #food_enhancements:raw_fish" \
                "food_enhancements:glow_squid_tentacle #c:foods/raw_meat" \
                "food_enhancements:cooked_fish_fillet #food_enhancements:cooked_fish_fillets" \
                "food_enhancements:spider_leg #diet:proteins" \
                "food_enhancements:apple_cider #toughasnails:thirst/8_thirst_drinks" \
                "food_enhancements:cactus_sap #toughasnails:hydration/100_hydration_drinks" \
                "food_enhancements:mulled_cider #toughasnails:thirst/8_thirst_drinks" \
                "food_enhancements:mulled_cider #toughasnails:hydration/70_hydration_drinks" \
                "food_enhancements:mulled_cider #toughasnails:heating_consumed_items" \
                "food_enhancements:hot_cocoa #toughasnails:heating_consumed_items" \
                "food_enhancements:fiery_stew #toughasnails:heating_consumed_items" \
                "food_enhancements:pumpkin_soup #toughasnails:heating_consumed_items" \
                "food_enhancements:fish_stock #toughasnails:heating_consumed_items" \
                "food_enhancements:baked_apple #c:foods" \
                "food_enhancements:fish_skewer #c:foods" \
                "food_enhancements:loaded_potato #c:foods" \
                "food_enhancements:fish_and_chips #c:foods" \
                "food_enhancements:french_toast #c:foods" \
                "food_enhancements:carrot_cake #c:foods" \
                "food_enhancements:ice_cream #toughasnails:cooling_consumed_items" \
                "!food_enhancements:apple_cider #toughasnails:heating_consumed_items" \
                "food_enhancements:mulled_cider #c:drinks/juice" \
                "food_enhancements:jerky #c:foods/cooked_meat" \
                "food_enhancements:jerky #minecraft:meat" \
                "food_enhancements:fungi_stew #c:foods/soup" \
                "food_enhancements:fungi_stew #diet:vegetables" \
                "food_enhancements:cooked_bacon #c:foods/cooked_bacon" \
                "food_enhancements:bacon #minecraft:meat" \
                "food_enhancements:sushi_roll #c:foods" \
                "minecraft:cocoa_beans #food_enhancements:jelly_ingredients" \
                "food_enhancements:hot_cocoa #c:drinks/milk" \
                "food_enhancements:mystery_pie #c:foods/pie" \
                "food_enhancements:apple_pie #c:foods/pie" \
                "food_enhancements:smore #c:foods" \
                "!food_enhancements:bowl_of_water #c:foods" "${animal_tests[@]}"; do
      item=${test%% *} tag=${test#* }
      chest="$((slot / 27 * 2)) -50 12 container.$((slot % 27))"
      if [ "${item:0:1}" = "!" ]; then
        item=${item:1}
        echo "item replace block $chest with $item"
        check_line "unless items block $chest $tag" "$item is not in $tag"
      else
        echo "item replace block $chest with $item"
        check_line "if items block $chest $tag" "$item is in $tag"
      fi
      slot=$((slot + 1))
    done
  fi

  # Long enough for the furnace to cook an egg
  echo "schedule function fe_smoke:check 220t"
  # Long enough for the foxes to eat, but not for the effects to run out
  if $newer; then
    echo "schedule function fe_smoke:finish 650t"
    echo "tick sprint 700"
  else
    echo "schedule function fe_smoke:finish 221t"
  fi
} > "$start"

{
  check_line "unless block 0 -51 8 minecraft:composter[level=0]" "toast composts"
  x=0
  for item in "${composted[@]}"; do
    check_line "if block $x -21 8 minecraft:composter[level=8]" "$item composts"
    x=$((x + 2))
  done
  check_line "if data block 4 -50 4 Items[{id:\"food_enhancements:boiled_egg\"}]" "a furnace boils an egg"
  check_line "if data block 6 -50 4 Items[{id:\"food_enhancements:fried_egg\"}]" "a smoker fries an egg"
  check_line "if data block 8 -50 4 Items[{id:\"food_enhancements:jerky\"}]" "a smoker dries rotten flesh into jerky"
  check_line "unless data block 10 -50 4 Items[{id:\"food_enhancements:jerky\"}]" "a furnace makes no jerky"
  check_line "if data block 12 -50 4 Items[{id:\"food_enhancements:roasted_beetroot\"}]" "a furnace roasts beetroot"
  check_line "if data block 14 -50 4 Items[{id:\"food_enhancements:cooked_bacon\"}]" "a furnace cooks bacon"
  check_line "if data block 16 -50 4 Items[{id:\"food_enhancements:hot_cocoa\"}]" "a smoker warms chocolate milk into hot cocoa"
  check_line "if data block 2 -50 4 Items[{id:\"food_enhancements:mulled_cider\"}]" "a furnace warms apple cider into mulled cider"
  check_line "if data block 8 -50 2 Items[{id:\"food_enhancements:baked_apple\"}]" "a furnace bakes an apple"
  check_line "if data block 10 -50 2 Items[{id:\"food_enhancements:baked_apple\"}]" "a smoker bakes a green apple"
  if $newer; then
    check_line "if data block 4 -51 8 Items[{id:\"food_enhancements:pumpkin_slice\",count:9}]" "shears cut a pumpkin into 9 slices"
    check_line "if data block 4 -51 8 Items[{id:\"minecraft:shears\",components:{\"minecraft:damage\":1}}]" "shears lose one point of durability"
    check_line "if data block 8 -51 8 Items[{id:\"minecraft:pumpkin_seeds\",count:4}]" "a pumpkin still crafts into 4 pumpkin seeds"
    check_line "if data block 12 -51 8 Items[{id:\"food_enhancements:pumpkin_slice\",count:9}]" "worn-out shears still cut a pumpkin"
    check_line "unless data block 12 -51 8 Items[{id:\"minecraft:shears\"}]" "worn-out shears break"
    check_line "if data block 16 -51 8 Items[{id:\"food_enhancements:cake_slice\",count:7}]" "a cake crafts into 7 slices"
    check_line "unless data block 20 -51 8 Items[{id:\"minecraft:slime_ball\"}]" "suspicious substance crafts into no slime balls"
    check_line "if data block 4 -51 10 Items[{id:\"food_enhancements:bowl_of_water\"}]" "a bowl and a water bottle craft into a bowl of water"
    check_line "if data block 4 -51 10 Items[{id:\"minecraft:glass_bottle\",count:1}]" "a bowl of water hands the glass bottle back"
    check_line "unless items block 4 -51 10 container.* food_enhancements:bowl_of_water[minecraft:food]" "a bowl of water isn't food"
    check_line "if data block 8 -51 10 Items[{id:\"food_enhancements:bacon\",count:2}]" "shears cut a porkchop into 2 rashers"
    check_line "if data block 8 -51 10 Items[{id:\"minecraft:shears\",components:{\"minecraft:damage\":1}}]" "shears lose one point of durability on a porkchop"
    check_line "if data block 12 -51 10 Items[{id:\"food_enhancements:sushi_roll\"}]" "dried kelp and a fish fillet craft into a sushi roll"
    check_line "if data block 16 -51 10 Items[{id:\"food_enhancements:full_breakfast\"}]" "a fried egg, toast and bacon craft into a full breakfast"
    check_line "if data block 20 -51 10 Items[{id:\"food_enhancements:ice_cream\",components:{\"minecraft:custom_data\":{ice_cream_type:3}}}]" "golden berries make yellow ice cream"
    check_line "if data block 0 -51 10 Items[{id:\"food_enhancements:ice_cream\",components:{\"minecraft:custom_data\":{ice_cream_type:6}}}]" "marshmallow makes white ice cream"
    check_line "if data block 20 -51 10 Items[{id:\"minecraft:glass_bottle\",count:1}]" "ice cream hands the glass bottle back"
    check_line "if data block 24 -51 10 Items[{id:\"food_enhancements:jelly\",components:{\"minecraft:custom_data\":{jelly_type:1}}}]" "a flavour a data pack adds colours jelly"
    check_line "if data block 28 -51 10 Items[{id:\"food_enhancements:caramel_apple\",components:{\"minecraft:custom_data\":{apple_type:2}}}]" "an apple a data pack adds colours a caramel apple"
    check_line "if entity @e[type=minecraft:fox,tag=fe_smoke_fox_6,nbt={active_effects:[{id:\"minecraft:nausea\"}]}]" "a fox has nausea before it eats white ice cream"
    check_line "if data block 4 -41 10 Items[{id:\"food_enhancements:smore\"}]" "a smoldering marshmallow, a cookie and cocoa beans craft into a s'more"
    check_line "if data block 4 -41 10 Items[{id:\"minecraft:stick\",count:1}]" "a s'more hands the stick back"
    check_line "if data block 8 -41 10 Items[{id:\"food_enhancements:mushroom_omelette\"}]" "eggs and a cooked mushroom craft into an omelette"
    check_line "if data block 12 -41 10 Items[{id:\"food_enhancements:mystery_pie\"}]" "illager flesh, a red mushroom and wheat craft into a mystery pie"
    check_line "if data block 16 -41 10 Items[{id:\"food_enhancements:pancakes\"}]" "wheat, an egg and a milk bottle craft into pancakes"
    check_line "if data block 16 -41 10 Items[{id:\"minecraft:glass_bottle\",count:1}]" "pancakes hand the glass bottle back"
    check_line "if data block 20 -41 10 Items[{id:\"food_enhancements:pumpkin_slice\",count:9}]" "unbreakable shears cut a pumpkin"
    check_line "if data block 20 -41 10 Items[{id:\"minecraft:shears\"}]" "unbreakable shears aren't used up"
    check_line "if data block 24 -41 10 Items[{id:\"food_enhancements:apple_pie\"}]" "an apple, an egg and sugar craft into an apple pie"
    check_line "if data block 0 -41 10 Items[{id:\"food_enhancements:fish_skewer\"}]" "2 cooked fish fillets and a stick craft into a fish skewer"
    check_line "if data block 4 -46 10 Items[{id:\"food_enhancements:loaded_potato\"}]" "a baked potato and cooked bacon craft into a loaded potato"
    check_line "if data block 8 -46 10 Items[{id:\"food_enhancements:fish_and_chips\"}]" "a cooked fish fillet and a baked potato craft into fish and chips"
    check_line "if data block 12 -46 10 Items[{id:\"food_enhancements:french_toast\"}]" "bread, an egg and a milk bottle craft into french toast"
    check_line "if data block 12 -46 10 Items[{id:\"minecraft:glass_bottle\",count:1}]" "french toast hands the glass bottle back"
    check_line "if data block 16 -46 10 Items[{id:\"food_enhancements:carrot_cake\"}]" "grated carrot, wheat, an egg and sugar craft into a carrot cake"
    check_line "if data block 20 -46 10 Items[{id:\"minecraft:cake\"}]" "3 milk bottles do for the milk in a cake"
    check_line "if data block 20 -46 10 Items[{id:\"minecraft:glass_bottle\",count:3}]" "a cake hands the 3 glass bottles back"
    check_line "if data block 24 -46 10 Items[{id:\"food_enhancements:milk_and_honey_bread\"}]" "3 milk bottles do for the milk in milk and honey bread"
    check_line "if data block 24 -46 10 Items[{id:\"minecraft:glass_bottle\",count:3}]" "milk and honey bread hands the 3 glass bottles back"
    for item in "${thawing[@]}"; do
      check_line "if data entity @e[tag=fe_smoke_frozen_$item,limit=1] TicksFrozen" "a fox is frozen before it has $item"
    done
    check_line "if data block 28 -41 10 Items[{id:\"food_enhancements:apple_pie\"}]" "a green apple makes an apple pie too"
  fi
} > "$check"

{
  if $newer; then
    for flavour in 1 2 3 4 5 6 7 8; do
      fox="@e[type=minecraft:fox,tag=fe_smoke_fox_$flavour"
      effect=${flavour_effects[$((flavour - 1))]}
      if [ "$effect" = cure ]; then
        check_line "unless items entity $fox] weapon.mainhand food_enhancements:ice_cream" "a fox eats white ice cream"
        check_line "if entity $fox,nbt=!{active_effects:[{id:\"minecraft:nausea\"}]},nbt=!{active_effects:[{id:\"minecraft:hunger\"}]}]" "ice cream $flavour cures nausea and hunger"
      else
        check_line "if entity $fox,nbt={active_effects:[{id:\"minecraft:$effect\"}]}]" "ice cream $flavour gives $effect"
      fi
    done
    check_line "if entity @e[type=minecraft:fox,tag=fe_smoke_fox_jelly,nbt={active_effects:[{id:\"minecraft:slow_falling\"}]}]" "purple jelly gives slow_falling"
    check_line "if entity @e[type=minecraft:fox,tag=fe_smoke_fox_cider,nbt={active_effects:[{id:\"minecraft:speed\"}]}]" "mulled cider gives speed"
    for item in "${thawing[@]}"; do
      check_line "unless items entity @e[tag=fe_smoke_frozen_$item] weapon.mainhand food_enhancements:$item" "a fox finishes $item"
      if [ "$item" = apple_cider ]; then
        check_line "if data entity @e[tag=fe_smoke_frozen_$item,limit=1] TicksFrozen" "$item doesn't thaw a fox"
      else
        check_line "unless data entity @e[tag=fe_smoke_frozen_$item,limit=1] TicksFrozen" "$item thaws a fox"
      fi
    done
  fi
  echo "say SMOKE DONE"
  echo "stop"
} > "$finish"

echo "Starting the $loader server for Minecraft $version (log: $log)"
cd "$project"
status=0
timeout 1500 ./gradlew --console=plain ":$loader:$task" > "$log" 2>&1 < /dev/null || status=$?
if [ "$status" -eq 124 ]; then
  echo "The server did not stop within 25 minutes."
fi

# Errors the game logs while loading data, and errors in general
data_errors='Failed to (validate|load|parse)|Couldn.t (parse|load)|Parsing error|validation problem|No key [a-z_]+ in|Unknown (item|recipe|registry|element)|Error loading|/(ERROR|FATAL)\]'
noise='kqueue|SystemInfoProvider|oshi'
errors=$(grep -E "$data_errors" "$log" | grep -v -E "$noise" | grep -v -E '^\s+at ' || true)
results=$(grep -o -E 'SMOKE (OK|FAIL): .*|SMOKE DONE' "$log" || true)

echo "$results" | grep -E 'SMOKE (OK|FAIL)' || true
failed=false
if [ -n "$errors" ]; then
  echo "The server logged errors:"
  echo "$errors" | cut -c1-400 | head -50
  failed=true
fi
if echo "$results" | grep -q 'SMOKE FAIL'; then
  failed=true
fi
if ! echo "$results" | grep -q 'SMOKE DONE'; then
  echo "The checks did not finish. The end of the log:"
  tail -40 "$log"
  failed=true
fi

if [ "$task" = runSmokeServer ] && ! grep -q 'SMOKE MOD DONE' "$log"; then
  echo "The test mod's checks did not finish. Its errors, if any:"
  grep -n -A15 -E 'SmokeChecks|smoke\.' "$log" | head -60
  failed=true
fi

if $failed; then
  echo "Smoke test FAILED for $loader on Minecraft $version"
  exit 1
fi
echo "Smoke test passed for $loader on Minecraft $version: $(echo "$results" | grep -c 'SMOKE OK') checks"
