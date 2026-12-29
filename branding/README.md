<img src="logo.gif" alt="Food Enhancements" width="520">

# Branding

The logo, banners, section headers and badges for Food Enhancements. They are
all drawn in code, from the HTML pages in [`src/`](src), and rendered to GIF and
PNG with Chromium, so they stay crisp and can be re-rendered when something
changes.

## Assets

| File | Size | Used for |
| --- | --- | --- |
| [`icon.gif`](icon.gif) | 512 × 512 | Project avatar on CurseForge |
| [`logo.gif`](logo.gif) | 1381 × 300 | Icon and wordmark, transparent background |
| [`banner.gif`](banner.gif) | 1600 × 512 | Hero banner at the top of the README and the CurseForge page |
| [`menu.gif`](menu.gif) | 1600 × 800 | Every dish in the mod, by course, using the in-game textures |
| [`footer.gif`](footer.gif) | 1600 × 208 | Closing banner |
| [`headers/`](headers) | 1600 × 160 | Section headers |
| [`badges/`](badges) | 80 px high | Download, loader, version and dependency badges. Show them at `height="40"` |
| [`items/`](items) | 64 × 64 | Every item texture at 4×, plus one per jelly and ice cream colour, for the tables in the README and on the CurseForge page. Show them at 32 px |
| [`../shared/resources/food_enhancements.png`](../shared/resources/food_enhancements.png) | 256 × 256 | The in-game mod icon (mod list, Mod Menu) |

Every GIF has a PNG of the same name next to it: its first frame, for places that
don't show GIFs. Don't delete those, because older versions of the CurseForge
page load them.

The full-width images share the same width, so they line up when shown at 100%.
The badges are rendered at twice their display size so they stay sharp on
high-density screens.

## Where they're used

- [`README.md`](../README.md) uses relative paths.
- [`curseforge.html`](../curseforge.html) (pasted into CurseForge's description
  editor in source mode) loads the images from
  `https://raw.githubusercontent.com/ISenseHostility/Food-Enhancements/HEAD/branding/…`
  (`HEAD` is the repository's default branch), so they only show up once this
  folder is on the default branch.

## Rendering

```bash
cd branding
npm install
npx playwright install chromium
npm run render              # everything
npm run render -- headers/  # only outputs whose path contains "headers/"
npm run render -- .gif      # only what moves
npm run render -- sprites   # a preview sheet of every sprite, in build/
```

[`render.js`](render.js) lists every output: to add a section header, add a line
to its `headers` list and run the render again.

### Movement

A page that moves hands its drawing to `show` in [`pixel.js`](src/lib/pixel.js),
which draws one frame at a time. `clock` holds the current frame, and everything
that moves reads it, mostly through `sway`, `loop` and `hop`. A frame takes 80 ms.

- The first frame has to be the picture without any movement, because it's also
  the PNG.
- Use a multiple of 24 frames, so that everything is back in its place at the end
  of the loop.
- To add movement to a page, list it with `moving` in [`render.js`](render.js).

### Sources

| Source | What it draws |
| --- | --- |
| [`src/lib/pixel.js`](src/lib/pixel.js) | Palette, sprites (caramel apple, soup, bottle, skewer, pie, apples, section icons) and helpers for dithered gradients, glows, gingham, trees, frames and movement. The 32 × 32 mod icon is `PX.icon()` |
| [`src/lib/base.css`](src/lib/base.css) | Fonts, the wordmark styles and chips |
| [`src/icon.html`](src/icon.html) | The mod icon, `?scale=` sets the size |
| [`src/logo.html`](src/logo.html) | Icon and wordmark |
| [`src/banner.html`](src/banner.html) | The hero banner (200 × 64 pixel scene at 8×) |
| [`src/menu.html`](src/menu.html) | The menu board, drawn from the textures in `shared/resources` |
| [`src/header.html`](src/header.html) | Section headers, `?title=…&icon=…` |
| [`src/badge.html`](src/badge.html) | Badges, `?kind=platform\|loader\|requires\|minecraft` |
| [`src/item.html`](src/item.html) | One item texture, scaled up, `?texture=…` |
| [`src/footer.html`](src/footer.html) | The footer |
| [`src/sprites.html`](src/sprites.html) | A preview sheet of every sprite (not published) |

## Palette

| Name | Hex | Use |
| --- | --- | --- |
| Ink | `#200f0b` | Outlines |
| Crust | `#552817` | Panels, badge labels, chips |
| Cream | `#fff4dd` | Text, the gingham cloth |
| Tomato | `#e0483b` | Accent colour, "Food" in the wordmark |
| Caramel | `#e39a34` | Highlights, the caramel apple |
| Leaf | `#6fbf3a` | Green apples, the orchard |
| Dusk | `#93365e` | The evening sky |
| Sun | `#fff1b0` | The setting sun |

## Credits

- Fonts: [Jersey 10](https://fonts.google.com/specimen/Jersey+10),
  [Silkscreen](https://fonts.google.com/specimen/Silkscreen) and
  [Pixelify Sans](https://fonts.google.com/specimen/Pixelify+Sans), under the
  SIL Open Font License 1.1 (see [`src/fonts/OFL.txt`](src/fonts/OFL.txt)).
- CurseForge and GitHub glyphs: [Simple Icons](https://simpleicons.org/) (CC0).
  The names and logos belong to their owners.
- Everything else (pixel art, layouts, item textures) is part of Food Enhancements.
