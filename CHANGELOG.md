# Changelog

Versions are numbered `<Minecraft minor>.<Minecraft patch>.<revision>`: 21.1.0 is the first release for Minecraft 1.21.1, 20.1.0 the first for 1.20.1. Minecraft 26.1 and later are numbered `<year>.<drop>.<hotfix>`, and the mod follows the year and drop: 26.1.0 is the first release for Minecraft 26.1, which also covers its 26.1.1 and 26.1.2 hotfixes. Each release workflow run uses the section whose heading names its version as the changelog on CurseForge and GitHub.

## 26.4.13 · 26.1.12 · 21.1.13 · 20.1.13

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- Milk bottles do for a milk bucket when you bake. You get the glass bottles back:
  - Cake: 3 milk bottles in place of the 3 milk buckets.
  - Milk and honey bread: 3 milk bottles in place of the milk bucket, with the same 3 honeyed wheat.
- French toast: bread, an egg and a milk bottle, filling 5 drumsticks with 12.0 saturation. You get the glass bottle back. Composters take it like toast.
- Carrot cake: 2 grated carrot, wheat, an egg and sugar, filling 4½ drumsticks with 7.2 saturation. Composters always add a layer for it, like a pumpkin pie.

### Compatibility

- With Farmer's Delight, a cake made with milk bottles comes from its own recipe, which takes the mod's milk bottles too, so the two mods don't give the same recipe twice.
- French toast and carrot cake are in `c:foods`.

## 26.4.12 · 26.1.11 · 21.1.12 · 20.1.12

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- More animals eat the mod's food:
  - Pigs and rabbits eat grated carrot, like carrots. One carrot grates into 2, so it feeds two animals.
  - Chickens eat roasted pumpkin seeds, like seeds, and wild parrots can be tamed with them.
  - On 1.20.1, pigs, rabbits and chickens eat these from your hand, but holding them doesn't make the animals follow you.
- Loaded potato: a baked potato with cooked bacon, filling 5 drumsticks with 13.0 saturation.
- Fish and chips: a cooked fish fillet and a baked potato, filling 6 drumsticks with 14.4 saturation.

### Compatibility

- With Farmer's Delight, its cooked bacon goes on a loaded potato too, and its cooked cod and salmon slices into fish and chips.
- Loaded potatoes and fish and chips are in `c:foods`. On 1.21.1 and newer, grated carrot is in `minecraft:pig_food` and `minecraft:rabbit_food`, and roasted pumpkin seeds in `minecraft:chicken_food` and `minecraft:parrot_food`.

## 26.4.11 · 26.1.10 · 21.1.11 · 20.1.11

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- Hot soups and stews thaw you if powder snow has frozen you, like hot cocoa and mulled cider: pumpkin soup, fish soup, spider soup, bat soup, fiery stew, fungi stew and fish stock. Their tooltips say so.
- Baked apple: any apple, red or green, cooked in a furnace, smoker or campfire, filling 3 drumsticks with 4.8 saturation. Composters take it like an apple.
- Fish skewer: 2 cooked fish fillets on a stick, filling 6½ drumsticks with 16.9 saturation. You get the stick back. The "Stick to the Plan" advancement, for eating every kind of skewer, asks for it too.

### Compatibility

- With Tough As Nails, all of these soups and stews warm you up. Only fiery stew did before. They are in its `toughasnails:heating_consumed_items` item tag.
- With Farmer's Delight, its cooked cod and salmon slices go on a fish skewer too.
- Baked apples and fish skewers are in `c:foods`.

## 26.4.10 · 26.1.9 · 21.1.10 · 20.1.10

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- Mulled cider: apple cider warmed in a furnace, smoker or campfire, filling 2 drumsticks with 4.0 saturation. It gives Speed for 20 seconds and thaws you if powder snow has frozen you, like hot cocoa. You get the glass bottle back.
- Composters take apple pie, sweet berry pie and glow berry pie, which always add a layer, like a pumpkin pie, and milk and honey bread, like bread.

### Compatibility

- With Tough As Nails, ice cream cools you down, and hot cocoa, mulled cider and fiery stew warm you up. They are in its `toughasnails:cooling_consumed_items` and `heating_consumed_items` item tags.
- Mulled cider is in Tough As Nails' thirst and hydration tags with the same values as apple cider, and in `c:drinks/juice` (`c:foods` on 1.20.1).

## 26.4.9 · 26.1.8 · 21.1.9 · 20.1.9

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- Milk straight into a glass bottle: use an empty glass bottle on a cow, mooshroom or goat for a milk bottle, no bucket needed. Baby animals give no milk. JEI, REI and EMI say so on the milk bottle's information page.
- Apple pie: any apple, red or green, with an egg and sugar, filling 4 drumsticks with 4.8 saturation, like a pumpkin pie.

### Fixed

- Shears that can't wear out, such as unbreakable ones from a data pack or another mod, were used up when you cut a pumpkin into slices or a porkchop into bacon. They now stay in the crafting grid. Ordinary shears still lose one point of durability.

### Compatibility

- Apple pie is in `c:foods/pie` (`c:foods` on 1.20.1).
- The animals that can be milked into a bottle are in the `food_enhancements:gives_milk` entity tag, so data packs and other mods can add theirs.

## 26.4.8 · 26.1.7 · 21.1.8 · 20.1.8

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- Pancakes: 2 wheat, an egg and a milk bottle, filling 4 drumsticks with 9.6 saturation. You get the glass bottle back. Composters take them like toast.
- Animals eat the mod's food:
  - Horses, donkeys and mules eat green apples, which heal, tame and grow them exactly like red ones. A wild horse used to throw a fit when you offered it one.
  - Cats and ocelots eat fish fillets, like raw cod and salmon.
  - Pigs eat roasted beetroot, like beetroot.
  - Dogs eat fish fillets, raw and cooked. This is for 26.1 and 26.4 only, where Minecraft lets dogs eat fish.
  - On 1.20.1, cats, ocelots and pigs eat these from your hand, but holding them doesn't make the animals follow you.
- Using an empty bowl on a cauldron of water fills it and takes a third of a full cauldron's water, like a glass bottle.

### Compatibility

- Pancakes are in `c:foods`. On 1.21.1 and newer, green apples are in `minecraft:horse_food`, fish fillets in `minecraft:cat_food` and `minecraft:ocelot_food`, and roasted beetroot in `minecraft:pig_food`. On 26.1 and 26.4, both fish fillets are in `minecraft:wolf_food`.

## 26.4.7 · 26.1.6 · 21.1.7 · 20.1.7

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- Jelly and ice cream give an effect that depends on their flavour, including the ones you already have:
  - Red: Regeneration
  - Green: Jump Boost
  - Yellow: Haste
  - Orange: Speed
  - Purple: Slow Falling
  - White: cures Nausea and Hunger
  - Brown: Health Boost
  - Fiery: Fire Resistance
- Jelly's effect lasts 15 seconds and ice cream's 30; Regeneration takes a third of that. The tooltip says what each one does.
- S'more: a smoldering marshmallow, a cookie and cocoa beans, filling 3½ drumsticks. You get the stick back.
- Hot cocoa: chocolate milk warmed in a furnace, smoker or campfire. It gives Regeneration and Health Boost for longer than chocolate milk does, and thaws you if powder snow has frozen you.
- Mushroom omelette: 2 eggs and a cooked mushroom, filling 5 drumsticks.
- Mystery pie: illager flesh, a red mushroom and wheat, filling 3½ drumsticks. It gives one effect at random, as likely a good one as a bad one.
- An advancement tab with 12 advancements, from burning a marshmallow to eating every ice cream flavour and tasting everything the mod adds.
- Using an empty bowl on water fills it, like a glass bottle. Crafting it with a water bottle still works.
- Fishermen sell 4 sushi rolls for an emerald from Apprentice level.

### Fixed

- Honeyed wheat and Farmer's Delight's honey cookies were crafted from the same ingredients, so with both mods installed only one of them could be made. Honeyed wheat now takes 3 wheat and a honey bottle and makes 3 (was 2 and 2), so a honey bottle is enough for a loaf of milk and honey bread.
- The same went for fungi stew and Farmer's Delight's nether salad. With Farmer's Delight installed, fungi stew comes from the cooking pot only.

### Changed

- Food that gave far more saturation than what it's made from gives less: toast 7.2 (was 10.0), honey toast 12.8 (was 16.0), creamy honey toast 15.3 (was 18.0), marshmallows 3.6, on a stick too (was 8.0), smoldering marshmallow 4.0 (was 8.0), pumpkin soup 5.0 (was 12.0) and green apple 2.4, like an apple (was 8.0).
- Milk and honey bread fills 4 drumsticks with 12.8 saturation, instead of 3½ and 16.9.

### Compatibility

- Mystery pie is in `c:foods/pie`, hot cocoa in `c:drinks/milk` and Tough As Nails' thirst and hydration tags, and s'mores and omelettes in `c:foods` (`c:foods` for all four on 1.20.1).

## 26.4.6 · 26.1.5 · 21.1.6 · 20.1.6

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- Ice cream: a milk bottle, a snowball, sugar and a flavour, filling 3 drumsticks. It takes the same flavours as jelly and comes in the same 8 colours. You get the glass bottle back.
- Bacon: a raw porkchop cut with shears gives 2 rashers. Cooked in a furnace, smoker or campfire, a rasher fills 2 drumsticks.
- Full breakfast: a fried egg, toast and cooked bacon, filling 8 drumsticks.
- Sushi roll: dried kelp and a fish fillet, filling 2 drumsticks. No cooking needed, and it's eaten in half the time, like dried kelp.

### Fixed

- Skewers fill you up at least as much as the two pieces on them. They used to give less, so a steak skewer was worth little more than one of its two steaks.
- No food promises more than 20 saturation, the most a player can have.
- Making a bowl of water gives the glass bottle back.
- A bowl of water can no longer be eaten for nothing. It's an ingredient, like the bowl of fish bones.
- Flavours and apples that data packs and other mods add give jelly and caramel apples a colour. There's an item tag per colour: `food_enhancements:flavours/red`, `green`, `yellow`, `orange`, `purple`, `white`, `brown` and `fiery`, and `food_enhancements:apples/red` and `green`. Additions to `food_enhancements:jelly_ingredients` still work, without a colour.

### Changed

- Skewers, in drumsticks and saturation:
  - Steak, pork: 8½ and 20.0 (was 4½ and 16.2)
  - Mixed grill: 8½ and 20.0 (was 6½ and 23.4)
  - Honey roasted chicken: 10 and 20.0 (was 5½ and 19.8)
  - Seasoned pork: 9½ and 20.0 (was 5½ and 19.8)
  - Mutton: 6½ and 20.0 (was 3½ and 12.6)
  - Chicken: 6½ and 16.9 (was 3½ and 12.6)
  - Rabbit: 5½ and 14.3 (was 3½ and 12.6)
  - Squid and glow squid tentacle: 6½ and 18.2 (was 4½ and 14.9)
  - Spider leg and cave spider leg: 5½ and 14.3 (was 4 and 9.6)
- Food that was far more filling than what it's made from gives less saturation: honey roasted chicken 13.0 (was 26.0), seasoned pork 14.4 (was 21.6), fried egg 4.8 (was 10.0), boiled egg 3.6 (was 8.0), sweet berry and glow berry pie 4.2 (was 14.8), golden berry pie 8.4 (was 14.8), spider soup 19.8 (was 22.0) and cookie crumbs 0.2 (was 2.0), so 2 crumbs give what the cookie does.
- Mashed potatoes fill 5 drumsticks with 15.0 saturation, instead of 4½ and 22.0.
- Chocolate milk gives Regeneration for 5 seconds instead of Instant Health, which made it a potion of healing that stacks. It still gives Health Boost.

### Compatibility

- With Farmer's Delight, its fried egg and cooked bacon go into a full breakfast too.
- Bacon and cooked bacon are in `c:foods/raw_bacon` and `c:foods/cooked_bacon`, and in the raw meat, cooked meat and `minecraft:meat` tags (`forge:raw_bacon`, `forge:cooked_bacon` and `c:foods` on 1.20.1). Sushi rolls, full breakfasts and ice cream are in `c:foods`.

## 26.4.5 · 26.1.4 · 21.1.5 · 20.1.5

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- Jerky: rotten flesh dried in a smoker or over a campfire (a furnace won't do it). It fills 2½ drumsticks, without the food poisoning, and counts as meat, so wolves eat it too.
- Roasted beetroot: beetroot cooked in a furnace, smoker or campfire, filling 1½ drumsticks. Composters take it like beetroot.
- Beetroot salad: beetroot, roasted beetroot and a bowl, filling 3½ drumsticks. You get the bowl back.
- Fungi stew: a crimson fungus, a warped fungus and a bowl, made and filling just like mushroom stew (3 drumsticks). With Farmer's Delight it also cooks in the cooking pot.
- Chinese (Simplified) translation, by Ginsakura. It was made in 2022 and is now brought up to date with the newer items, tooltips and information pages.

### Compatibility

- Jerky is in `c:foods/cooked_meat`, `minecraft:meat` and `diet:proteins`, and fungi stew in `c:foods/soup` and `diet:vegetables`. On 1.20.1 both are in `c:foods` instead of the `c:foods/…` tags, and jerky counts as meat through its food properties, as 1.20.1 has no meat tag.

## 26.4.4 · 26.1.3 · 21.1.4 · 20.1.4

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4 (with 26.4.1).

### New

- REI has an information page for spider legs, cave spider legs, squid and glow squid tentacles, bat wings, illager flesh and green apples, saying where to find them, like JEI and EMI. It works with REI on Fabric, on Forge for 1.20.1 and on NeoForge, which are the loaders REI is made for.

## 26.4.3

For Minecraft 26.4 and **26.4.1**.

### New

- Runs on Minecraft 26.4.1. The same jar still runs on 26.4. It is built against Forge 68, NeoForge 26.4.1 and Fabric API 0.170.0. Balm 26.4.0 works on both 26.4 and 26.4.1.

## 26.4.2 · 26.1.2 · 21.1.3 · 20.1.3

For the LTS versions: 1.20.1, 1.21.1, 26.1 and 26.4.

### New

- Glow squid drop glow squid tentacles, which cook like squid tentacles and go on a skewer. A raw one makes you glow for 10 seconds; cooked, it gives Night Vision for 30 seconds, and the skewer for a minute.
- Village houses in plains, taiga, savanna, snowy and desert villages sometimes keep green apples or apple cider in their chests, on top of the usual loot.
- Farmers and butchers sell some of the food. Apprentice farmers can sell 4 green apples and journeyman farmers 3 sweet berry pies; apprentice butchers can sell 4 chicken skewers and journeyman butchers 4 seasoned pork, each for an emerald.
- Farmer's Delight support:
  - Cooking pot recipes for boiled eggs, fish stock, fish soup, spider soup, bat soup, fiery stew, mashed potatoes and pumpkin soup, and cutting board recipes for grated carrot, grated golden carrot and cookie crumbs.
  - With Farmer's Delight installed, cooking an egg in a furnace, smoker or campfire gives its fried egg, and the boiled egg moves to the cooking pot, so the two mods no longer give two different results for the same egg.
  - Farmer's Delight's recipes take the mod's milk bottles, eggs and fish fillets, and fish soup takes its cooked cod and salmon slices. On 1.20.1 this also works with Farmer's Delight Refabricated.
  - These recipes are skipped when Farmer's Delight isn't installed. Each one carries Fabric's, Forge's and NeoForge's condition side by side, and each loader reads its own.
- Recipe viewers:
  - All 8 jelly colours and both caramel apples are listed on their own in the creative tab and in JEI, REI and EMI, and the jelly and caramel apple recipes show up for each of them.
  - JEI and EMI have an information page for spider legs, cave spider legs, squid and glow squid tentacles, bat wings, illager flesh and green apples, saying where to find them.
- Diet: the mob drops count as proteins and green apples as fruit.
- Tough As Nails: the 13 drinks quench thirst, with values close to its own drinks: apple cider like apple juice, cactus sap like cactus juice, and so on. A suspicious substance has a 25% chance of making you thirsty.

### Changed

- Bat soup gives 9.6 saturation, down from 30.4.
- The honey roasted chicken skewer fills 5½ drumsticks with 19.8 saturation, down from 7½ and 27.0. It still gives Health Boost.
- A cake cuts into 7 slices of 1 drumstick and 0.4 saturation, one for each bite of a placed cake. It used to give 9 slices with 6.0 saturation each.
- A suspicious substance no longer crafts into slime balls. Bones made it an endless source of slime.

## 26.4.1 · 26.1.1 · 21.1.2 · 20.1.2

Minecraft **1.20.1**, **1.21.1**, **26.1** and **26.4** are now the mod's long-term support (LTS) versions: they get new features and fixes from now on. 26.2 and 26.3 stay on 26.2.0 and 26.3.0.

### New

- Tooltips show what each food does when you eat it: every effect with its level, duration and chance, plus the teleport of chorus foods and the cure of milk bottles.
- Milk bottles clear your status effects, like a bucket of milk.
- Composters take green apples, pumpkin slices, grated carrot, cookie crumbs, toast, roasted pumpkin seeds, honeyed wheat, cooked mushrooms and cake slices.
- Illusioners drop illager flesh too, and so do illagers from other mods: on 1.21.1 and newer, every mob in the `#minecraft:illager` entity tag. The list is the `#food_enhancements:drops_illager_flesh` entity tag, so data packs can change it.
- Piglins love the golden foods: golden berries, golden berry pie, golden berry wine, golden apple cider, grated golden carrot, golden carrot salad, glistering melon juice and the glistering fruit bowl.
- Better compatibility with other mods:
  - The mod's food is in the common tags other mods read: `c:foods/raw_meat`, `c:foods/cooked_meat`, `c:foods/raw_fish`, `c:foods/cooked_fish`, `c:foods/soup`, `c:foods/pie`, `c:foods/candy`, `c:foods/golden`, `c:foods/food_poisoning`, `c:drinks/juice`, `c:drinks/milk`, `c:drink_containing/bottle` and more on 1.21.1 and newer, and `c:foods` and the `forge:` food tags on 1.20.1.
  - Recipes take eggs, milk bottles and pumpkin slices from other mods (such as Farmer's Delight's milk bottle and pumpkin slice), and shears from other mods.

### Changed

- Pumpkin slices are cut with shears: a pumpkin and shears in the crafting grid give 9 slices, and the shears lose one point of durability. Minecraft's own recipe for pumpkin seeds (a pumpkin on its own) works again; the mod used to replace it with one that made seeds from a pumpkin slice.
- On 26.1 and 26.4, the boiled egg, fried egg and the berry pies can be made with blue and brown eggs.
- Cooked foods are listed under food in the furnace and smoker recipe books.
- The mod's drops are added to every loot table on every loader, including tables that a data pack or another mod replaces. On Fabric they used to be added only to Minecraft's own tables.

### Fixed

- Recipes now show up in the recipe book: each one unlocks when you pick up one of its ingredients. With the `doLimitedCrafting` game rule on, the mod's recipes could not be crafted at all.

## 26.4.0 · 26.3.0 · 26.2.0 · 26.1.0

Food Enhancements comes to the year-numbered Minecraft versions: **26.1** (with 26.1.1 and 26.1.2), **26.2**, **26.3** and **26.4**.

### New

- **Fabric**, **Forge** and **NeoForge** builds for Minecraft 26.1, 26.3 and 26.4, and **Fabric** and **NeoForge** builds for 26.2. There's no Forge build for 26.2, because Balm was never released for Forge on that version.
- Every food, drink, recipe and drop from the 1.21.1 version, with the same values. Balm for the same Minecraft version is required on every loader, and Fabric also needs Fabric API.
- On 26.3 and 26.4, smoking and blasting recipes follow Minecraft's new cooking times, so smokers and blast furnaces still cook the mod's food twice as fast as a furnace.

### Fixed

- Items show their textures. In 20.1.0 and 21.1.0 every item had the purple-and-black missing texture.

## 21.1.1 · 20.1.1

### Fixed

- Every item showed the purple-and-black missing texture, because the textures were in a folder Minecraft stopped reading in 1.19.3. They've been moved to where Minecraft looks for them.

## 21.1.0 · 20.1.0

Food Enhancements moves from Forge 1.19.2 to Minecraft **1.20.1** and **1.21.1**, with one codebase for every loader.

### New

- **Fabric** and **Forge** builds for Minecraft 1.20.1, and **Fabric**, **Forge** and **NeoForge** builds for 1.21.1. The mod now runs on [Balm](https://www.curseforge.com/minecraft/mc-mods/balm), which is required on every loader; Fabric also needs Fabric API.
- New look: a pixel-art icon, banner and pages.

### Fixed

- Chorus juice and caramel chorus were eaten twice per bite, using up two items and filling you up twice. They now work exactly like chorus fruit.
- Finishing a drink, bowl or skewer with a full inventory lost the glass bottle, bowl or stick. It's now dropped at your feet.
- Crafting with a bowl food (fish stock into fish soup) gave back an extra bowl, and chocolate milk gave back an extra glass bottle, so both could be used to duplicate them.
- Birch leaves dropped a green apple *instead of* their normal drops, ignored Fortune, and still dropped apples when cut with shears or Silk Touch. Green apples are now an extra drop with the same odds and rules as apples from oak leaves.
- Spider legs, squid tentacles, bat wings and illager flesh used to replace the vanilla loot tables of those mobs, wiping out changes from datapacks and other mods. They're now added on top.
- Caramel apples and jelly always looked the same whatever went into them. The red and green caramel apples and all eight jelly colours show up again.
- The bowl of water recipe only accepted water bottles on Forge; it now needs a water bottle on every loader.
- Removed leftovers from the mod template: example mod metadata, outdated pack format, committed game logs and the Forge MDK readme and changelog.
