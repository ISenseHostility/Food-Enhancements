# Changelog

Versions are numbered `<Minecraft minor>.<Minecraft patch>.<revision>`: 21.1.0 is the first release for Minecraft 1.21.1, 20.1.0 the first for 1.20.1. Each release workflow run uses the section whose heading names its version as the changelog on CurseForge, Modrinth and GitHub.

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
