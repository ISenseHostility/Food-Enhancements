/*
 * Food Enhancements: a tiny pixel-art engine shared by every branding page.
 *
 * Art is drawn on small canvases (1 canvas pixel = 1 art pixel) and scaled up
 * with nearest-neighbour sampling, so every output image stays crisp.
 * Everything is deterministic: random scenery uses a seeded generator.
 */
(function (global) {
  'use strict';

  // ---------------------------------------------------------------- palette
  const C = {
    ink: '#200f0b',        // outlines

    // Warm browns: panels, badges, headers.
    b0: '#241009',
    b1: '#32170d',
    b2: '#421f12',
    b3: '#552817',
    b4: '#6a331c',
    b5: '#824124',
    b6: '#9c512d',

    cream: '#fff4dd',
    creamDim: '#f1d9ad',
    creamDark: '#d4ad74',
    white: '#ffffff',

    tomato: '#e0483b',
    tomatoLight: '#ff7a5c',
    tomatoDark: '#a32c2f',
    tomatoDeep: '#6b1b24',

    caramel: '#e39a34',
    caramelLight: '#ffc965',
    caramelDark: '#a9611d',
    caramelDeep: '#6e3a12',

    apple: '#d8352f',
    appleLight: '#f6624f',
    appleDark: '#8e1c26',

    green: '#6fbf3a',
    greenLight: '#a6e35e',
    greenDark: '#3e8a2b',
    greenDeep: '#25561f',

    wood: '#a8693a',
    woodLight: '#c98a52',
    woodDark: '#6d3f20',
    woodDeep: '#45240f',

    glass: '#d6edf5',
    glassDark: '#8fb5c7',

    pumpkin: '#f08a24',
    pumpkinLight: '#ffb54a',
    pumpkinDark: '#b5561a',

    berry: '#c22a4a',
    berryLight: '#ef5370',
    berryDark: '#7c1735',

    // Golden-hour sky, top to horizon.
    sky0: '#4a2250',
    sky1: '#6b2b5a',
    sky2: '#93365e',
    sky3: '#bd4a5c',
    sky4: '#de6a57',
    sky5: '#f2925a',
    sky6: '#fbba68',
    sky7: '#ffdb86',

    sun: '#fff1b0',
    sunLight: '#fffbe6',
    sunDark: '#ffd36b',

    hillFar: '#9c4466',
    hillFarTop: '#b8577090',
    hillMid: '#3f6a2c',
    hillMidTop: '#79a43c',
    grass: '#2f5424',
    grassTop: '#5f9634',
    grassDeep: '#1d3818',
  };

  // ----------------------------------------------------------------- random
  function rng(seed) {
    let a = seed >>> 0;
    return function () {
      a = (a + 0x6d2b79f5) >>> 0;
      let t = a;
      t = Math.imul(t ^ (t >>> 15), t | 1);
      t ^= t + Math.imul(t ^ (t >>> 7), t | 61);
      return ((t ^ (t >>> 14)) >>> 0) / 4294967296;
    };
  }

  // ---------------------------------------------------------------- canvas
  function canvas(w, h) {
    const c = document.createElement('canvas');
    c.width = w;
    c.height = h;
    const ctx = c.getContext('2d');
    ctx.imageSmoothingEnabled = false;
    return c;
  }

  function px(ctx, x, y, color) {
    if (!color) return;
    ctx.fillStyle = color;
    ctx.fillRect(x, y, 1, 1);
  }

  function rect(ctx, x, y, w, h, color) {
    ctx.fillStyle = color;
    ctx.fillRect(x, y, w, h);
  }

  /** Nearest-neighbour upscale of an art canvas into a new canvas. */
  function scaled(src, s) {
    const c = canvas(src.width * s, src.height * s);
    const ctx = c.getContext('2d');
    ctx.imageSmoothingEnabled = false;
    ctx.drawImage(src, 0, 0, c.width, c.height);
    return c;
  }

  /** Shades a hex colour by factor `f` (below 1 darkens, above 1 lightens). */
  function shade(hex, f) {
    return '#' + [0, 2, 4].map((i) => Math.max(0, Math.min(255,
      Math.round(parseInt(hex.slice(1 + i, 3 + i), 16) * f))).toString(16).padStart(2, '0')).join('');
  }

  // ------------------------------------------------------------- dithering
  const BAYER4 = [
    [0, 8, 2, 10],
    [12, 4, 14, 6],
    [3, 11, 1, 9],
    [15, 7, 13, 5],
  ];

  /** Picks between two colours using an ordered dither (t in 0..1). */
  function dither(x, y, t, a, b) {
    return (BAYER4[y & 3][x & 3] + 0.5) / 16 < t ? b : a;
  }

  /** Vertical gradient through `stops` (array of colours) with ordered dithering. */
  function vGradient(ctx, x0, y0, w, h, stops) {
    const n = stops.length - 1;
    for (let y = 0; y < h; y++) {
      const f = (y / Math.max(1, h - 1)) * n;
      const i = Math.min(n - 1, Math.floor(f));
      const t = f - i;
      for (let x = 0; x < w; x++) {
        px(ctx, x0 + x, y0 + y, dither(x0 + x, y0 + y, t, stops[i], stops[i + 1]));
      }
    }
  }

  /** Soft circular glow made of dithered rings, drawn only where `mask` allows. */
  function glow(ctx, cx, cy, radius, colors, mask) {
    const n = colors.length;
    for (let y = Math.floor(cy - radius); y <= cy + radius; y++) {
      for (let x = Math.floor(cx - radius); x <= cx + radius; x++) {
        if (mask && !mask(x, y)) continue;
        const d = Math.hypot(x + 0.5 - cx, y + 0.5 - cy) / radius;
        if (d >= 1) continue;
        const f = (1 - d) * n; // 0 at the rim, n at the centre
        const i = Math.floor(f);
        const t = f - i;
        if (i === 0) {
          if ((BAYER4[y & 3][x & 3] + 0.5) / 16 < t) px(ctx, x, y, colors[0]);
        } else {
          px(ctx, x, y, dither(x, y, t, colors[i - 1], colors[Math.min(i, n - 1)]));
        }
      }
    }
  }

  /**
   * Gingham: a cream cloth woven with red stripes every `k` pixels. Where two
   * stripes cross the colour is darkest. Returns a colour for (x, y).
   */
  function gingham(x, y, k = 3, cols = {}) {
    const a = Math.floor(x / k) % 2 === 0;
    const b = Math.floor(y / k) % 2 === 0;
    if (a && b) return cols.both || C.tomato;
    if (a || b) return cols.one || '#f4a08c';
    return cols.none || C.cream;
  }

  // ---------------------------------------------------------------- sprites
  /**
   * A sprite from an ASCII map. `.` and space are transparent; every other
   * character is looked up in `pal`.
   */
  function sprite(rows, pal) {
    const w = rows[0].length;
    rows.forEach((r, i) => {
      if (r.length !== w) throw new Error(`sprite row ${i} is ${r.length} wide, expected ${w}`);
      [...r].forEach((ch) => {
        if (ch !== '.' && ch !== ' ' && !(ch in pal)) throw new Error(`no colour for '${ch}'`);
      });
    });
    const data = rows.map((r) => [...r].map((ch) => (ch === '.' || ch === ' ' ? null : pal[ch])));
    return { w, h: rows.length, data };
  }

  /**
   * A shaded sprite from an inside-test: pixels touching the outside on the top
   * or left get the light shade, on the bottom or right the dark shade, and a
   * one-pixel outline is added around the shape (so the sprite grows by 2).
   */
  function bevel(w, h, inside, col) {
    const ins = (x, y) => x >= 0 && y >= 0 && x < w && y < h && inside(x, y);
    const data = [];
    for (let y = -1; y <= h; y++) {
      const row = [];
      for (let x = -1; x <= w; x++) {
        let c = null;
        if (ins(x, y)) {
          if (!ins(x, y - 1) || !ins(x - 1, y)) c = col.light || col.fill;
          else if (!ins(x, y + 1) || !ins(x + 1, y)) c = col.dark || col.fill;
          else c = col.fill;
          if (col.paint) c = col.paint(x, y, c) || c;
        } else if (col.outline && (ins(x - 1, y) || ins(x + 1, y) || ins(x, y - 1) || ins(x, y + 1))) {
          c = col.outline;
        }
        row.push(c);
      }
      data.push(row);
    }
    return { w: w + 2, h: h + 2, data };
  }

  /** Shaded sprite from a mask drawn with `#` (inside) and `.` (outside). */
  function mask(rows, col) {
    const w = rows[0].length;
    return bevel(w, rows.length, (x, y) => rows[y][x] === '#', col);
  }

  function draw(ctx, spr, x, y, opts = {}) {
    for (let j = 0; j < spr.h; j++) {
      for (let i = 0; i < spr.w; i++) {
        const c = spr.data[j][opts.flip ? spr.w - 1 - i : i];
        if (c) px(ctx, x + i, y + j, opts.tint || c);
      }
    }
  }

  /** Stacks sprites into one: each part is [sprite, x, y]; later parts sit on top. */
  function compose(w, h, parts) {
    const data = Array.from({ length: h }, () => Array(w).fill(null));
    parts.forEach(([spr, ox, oy]) => spr.data.forEach((row, j) => row.forEach((c, i) => {
      const X = ox + i, Y = oy + j;
      if (c && X >= 0 && Y >= 0 && X < w && Y < h) data[Y][X] = c;
    })));
    return { w, h, data };
  }

  /** Draws a sprite onto its own canvas, scaled by `s`. */
  function spriteCanvas(spr, s) {
    const c = canvas(spr.w, spr.h);
    draw(c.getContext('2d'), spr, 0, 0);
    return scaled(c, s);
  }

  // -------------------------------------------------------- sprite library
  const S = {};

  /** Where the caramel runs down: how far across the apple, and how long the drip is. */
  const DRIPS = [[0.2, 0.2], [0.47, 0.12], [0.76, 0.26]];

  /**
   * A caramel apple on a stick. `d` is the apple's width; the caramel coat
   * covers the top and drips down the sides.
   */
  S.caramelApple = (d = 12, opts = {}) => {
    const w = d, h = Math.round(d * 0.92);
    const coat = opts.coat || { fill: C.caramel, light: C.caramelLight, dark: C.caramelDark };
    const skin = opts.skin || { fill: C.apple, light: C.appleLight, dark: C.appleDark };
    const cx = w / 2, cy = h / 2 + 0.3;
    const notch = Math.max(1, Math.round(d / 8));
    const inside = (x, y) => {
      const dx = (x + 0.5 - cx) / (w / 2), dy = (y + 0.5 - cy) / (h / 2);
      if (dx * dx + dy * dy > 1) return false;
      // A small dimple at the top where the stick goes in.
      return !(y < notch && Math.abs(x + 0.5 - cx) < notch);
    };
    // Drip line: the caramel covers the top and runs down in a few drips.
    const base = Math.round(h * 0.46);
    const dw = d >= 14 ? 1 : 0.5;
    const drip = opts.drip || [0, 0, 0]; // extra length of each drip
    const drips = DRIPS.map(([f, len], i) => [f, Math.round(h * len) + drip[i]]);
    const coatTo = (x) => {
      let y = base;
      drips.forEach(([f, len]) => {
        const off = Math.abs(x + 0.5 - f * w);
        if (off <= dw) y = Math.max(y, base + len);
        else if (off <= dw + 1) y = Math.max(y, base + Math.floor(len / 3));
      });
      return y;
    };
    const apple = bevel(w, h, inside, {
      fill: skin.fill, light: skin.light, dark: skin.dark, outline: C.ink,
      paint: (x, y, c) => {
        if (y <= coatTo(x)) {
          if (c === skin.light) return coat.light;
          if (c === skin.dark) return coat.dark;
          if (y === coatTo(x)) return coat.dark;
          return coat.fill;
        }
        return null;
      },
    });
    // Glossy highlight on the caramel.
    const hx = Math.round(w * 0.27) + 1, hy = Math.round(h * 0.22) + 1;
    apple.data[hy][hx] = C.white;
    apple.data[hy + 1][hx] = coat.light;
    apple.data[hy][hx + 1] = coat.light;
    // The stick, poking out of the top.
    const sl = opts.stick ?? Math.round(d * 0.55);
    const stick = sprite(Array.from({ length: sl + 1 }, (_, i) => (i === 0 ? 'ooo' : 'oso')),
      { o: C.ink, s: C.woodLight });
    const sx = Math.floor(apple.w / 2) - 1;
    return compose(apple.w, apple.h + sl, [[stick, sx, 0], [apple, 0, sl]]);
  };

  const APPLE = [
    '....oo.oo..',
    '...ollooLo.',
    '..ooolLLo..',
    '.ohhaaaaoo.',
    'ohwhaaaaado',
    'ohhaaaaaado',
    'oaaaaaaaado',
    'oaaaaaaaado',
    '.oaaaaaddo.',
    '..odd.ddo..',
    '...oo.oo...',
  ];

  /** A green apple with a leaf. */
  S.greenApple = () => sprite(APPLE, {
    o: C.ink, l: C.woodDark, L: C.greenDark, h: C.greenLight, w: '#e6ffb8', a: C.green, d: C.greenDark,
  });

  /** A red apple with a leaf. */
  S.redApple = () => sprite(APPLE, {
    o: C.ink, l: C.woodDark, L: C.greenDark, h: C.appleLight, w: '#ffd0c4', a: C.apple, d: C.appleDark,
  });

  /** A wooden bowl of simmering soup, seen from slightly above. `soup` picks the colour. */
  S.bowl = (soup = { fill: C.pumpkin, light: C.pumpkinLight, dark: C.pumpkinDark }) => speckle(sprite([
    '....oooooooooo....',
    '..ooRRRRRRRRRRoo..',
    '.oRdSSSsSSSSsSSdRo',
    'oRSSSSsSSSSSSSSSRo',
    'oRrdSSSSSSSSSSdrRo',
    'oWRrrrrrrrrrrrrRdo',
    'oWwwwwwwwwwwwwwwdo',
    '.oWwwwwwwwwwwwwdo.',
    '..oWwwwwwwwwwwdo..',
    '...oDDDDDDDDDDo...',
    '....oooooooooo....',
  ], {
    o: C.ink, S: soup.fill, s: soup.light, d: soup.dark,
    R: C.woodLight, r: C.wood, W: C.woodLight, w: C.wood, D: C.woodDark,
  }), soup.fill, soup.light, [[4, 3, 0.12], [5, 3, 0.12], [12, 3, 0.36], [13, 3, 0.36], [8, 3, 0.62], [9, 3, 0.62], [9, 2, 0.66], [14, 3, 0.84]]
    .filter(([, , from]) => beat() > from && beat() < from + 0.17));

  /** Curling steam above something hot, `h` pixels tall. It curls upwards, with a gap now and then. `mirrored` starts the other way. */
  S.steam = (mirrored = 0, h = 8) => {
    const curl = ['.s.', 's..', 's..', '.s.', '..s', '..s'], risen = Math.floor(beat() * 12);
    const rows = Array.from({ length: h }, (_, j) => ((j + risen) % 12 < 10 ? curl[(j + risen) % 6] : '...'));
    return sprite(mirrored ? rows.map((r) => [...r].reverse().join('')) : rows, { s: '#fff4ddb0' });
  };

  /** A glass bottle with a cork, filled with fizzy `juice`. */
  S.bottle = (juice = { fill: C.berry, light: C.berryLight, dark: C.berryDark }) => speckle(sprite([
    '...ooooo...',
    '...occco...',
    '...oCCCo...',
    '...ooooo...',
    '....oGo....',
    '....oGo....',
    '..ooGgGoo..',
    '.oGgjjjjGo.',
    'oGgJjjjjjGo',
    'oGJjjjjjjdo',
    'oGjjjjjjjdo',
    'oGjjjjjjddo',
    '.oGdjjjddo.',
    '..ooooooo..',
  ], {
    o: C.ink, c: C.woodLight, C: C.wood, G: C.glass, g: C.white,
    J: juice.light, j: juice.fill, d: juice.dark,
  }), juice.fill, juice.light, [[4, 0.05], [7, 0.3], [5, 0.5], [6, 0.68]].map(([x, from]) => [x, Math.round(12.4 - 6 * (beat() - from) / 0.27)]));

  /** A skewer of grilled food, lying on its side. */
  S.skewer = () => sprite([
    '......oooo..oooo..oooo.....',
    '.....oMMMmooPPPpooMMMmo....',
    'ooooooMmmmdoPpppdoMmmmdoooo',
    'osssooMmmmdoPpppdoMmmmdosso',
    'ooooooMmmmdoPpppdoMmmmdoooo',
    '.....oddddooddddooddddo....',
    '......oooo..oooo..oooo.....',
  ], {
    o: C.ink, s: C.woodLight,
    M: '#c9774a', m: '#a3532e', d: '#6e3220',
    P: C.greenLight, p: C.green,
  });

  /** A slice of berry pie. */
  S.pie = () => sprite([
    '..........oo...',
    '........ooCco..',
    '......ooCCCco..',
    '....ooCCCCCbco.',
    '..ooCCCCCbCCCo.',
    'ooCCbCCCCCCCcco',
    'oCCCCCCCCCCcco.',
    'oJJJJJJJJJJJJo.',
    'oBjBjBjBjBjBjo.',
    'oddddddddddddo.',
    '.ooooooooooooo.',
  ], {
    o: C.ink, C: C.caramelLight, c: C.caramel, b: C.caramelDark,
    J: C.berryLight, j: C.berry, B: C.berryDark, d: C.caramelDark,
  });

  /** A wobbly jelly. */
  S.jelly = () => sprite([
    '...oooooo...',
    '..oWJJJJJo..',
    '.oWJJJJJJjo.',
    '.oJJJJJJJjo.',
    'ooJJJJJJJjoo',
    'oPjjjjjjjjPo',
    'oPPPPPPPPPPo',
    '.oooooooooo.',
  ], { o: C.ink, W: '#ffc2d8', J: '#ff6f9e', j: '#d33f78', P: C.cream });

  /** A four-pointed sparkle. */
  S.sparkle = (color = C.cream, core = C.white, rim = C.caramelLight) => sprite([
    '..a..',
    '..b..',
    'abcba',
    '..b..',
    '..a..',
  ], { a: rim, b: color, c: core });

  S.star = () => mask([
    '....#....',
    '....#....',
    '...###...',
    '..#####..',
    '#########',
    '..#####..',
    '...###...',
    '....#....',
    '....#....',
  ], { fill: C.caramelLight, light: '#fff1b8', dark: C.caramel, outline: C.ink });

  S.arrow = () => mask([
    '..#####..',
    '..#####..',
    '..#####..',
    '..#####..',
    '#########',
    '.#######.',
    '..#####..',
    '...###...',
    '....#....',
  ], { fill: C.green, light: C.greenLight, dark: C.greenDark, outline: C.ink });

  S.tray = () => mask([
    '#.........#',
    '#.........#',
    '###########',
  ], { fill: C.cream, light: C.white, dark: C.creamDark, outline: C.ink });

  S.question = () => mask([
    '.#####.',
    '###.###',
    '##...##',
    '....###',
    '...###.',
    '..###..',
    '..##...',
    '.......',
    '..##...',
    '..##...',
  ], { fill: C.caramelLight, light: '#fff1b8', dark: C.caramel, outline: C.ink });

  S.puzzle = () => mask([
    '....####........',
    '...######.......',
    '...######.......',
    '....####........',
    '############....',
    '############....',
    '############....',
    '############.##.',
    '..##############',
    '..##############',
    '..##############',
    '..##############',
    '############.##.',
    '############....',
    '############....',
    '############....',
  ], { fill: C.green, light: C.greenLight, dark: C.greenDark, outline: C.ink });

  /** A speech bubble. `typed` is how many of its three dots are there. */
  S.bubble = (typed = 3) => {
    const inside = (x, y) => {
      const X = x + 0.5, Y = y + 0.5;
      const inRect = (X >= 1 && X <= 14 && Y >= 0 && Y <= 9) && !(
        (X < 2 && Y < 1) || (X > 13 && Y < 1) || (X < 2 && Y > 8) || (X > 13 && Y > 8));
      const tail = Y > 9 && Y <= 12 && X >= 3 && X <= 3 + (12 - Y) * 1.4 + 0.5;
      return inRect || tail;
    };
    const dots = [[4, 4], [5, 4], [4, 5], [5, 5], [7, 4], [8, 4], [7, 5], [8, 5], [10, 4], [11, 4], [10, 5], [11, 5]].slice(0, typed * 4);
    return bevel(15, 12, inside, {
      fill: C.cream, light: C.white, dark: C.creamDark, outline: C.ink,
      paint: (x, y) => (dots.some(([a, b]) => a === x && b === y) ? C.b3 : null),
    });
  };

  S.hammer = () => {
    const head = mask([
      '.##########.',
      '############',
      '############',
      '.##########.',
    ], { fill: '#9a96a8', light: '#cfccd9', dark: '#5f5b70', outline: C.ink });
    const handle = mask(['##', '##', '##', '##', '##', '##', '##', '##'],
      { fill: C.wood, light: C.woodLight, dark: C.woodDark, outline: C.ink });
    return compose(head.w, head.h + handle.h - 1, [[handle, 5, head.h - 1], [head, 0, 0]]);
  };

  /** An open recipe book. */
  S.book = () => sprite([
    '.oooooo...oooooo.',
    'oPPPPPPo.oPPPPPPo',
    'oPllllPPoPPllllPo',
    'oPPPPPPPoPPPPPPPo',
    'oPllllPPoPPlllPPo',
    'oPPPPPPPoPPPPPPPo',
    'oPlllPPPoPPllllPo',
    'oPPPPPPPoPPPPPPPo',
    'oPPPPPPPoPPPPPPPo',
    'oRRRRRRRoRRRRRRRo',
    'orrrrrrrrrrrrrrro',
    '.ooooooooooooooo.',
  ], { o: C.ink, P: C.cream, l: C.creamDark, R: C.tomatoLight, r: C.tomato });

  /** The loose page of the book, `t` (0..1) of the way from the right to the left. It goes over the book with 3 rows above it. */
  S.page = (t) => {
    const data = Array.from({ length: 13 }, () => Array(17).fill(null));
    const wide = 8 * Math.cos(Math.PI * t), lift = 2.4 * Math.sin(Math.PI * t);
    for (let k = 0; k <= 8; k++) {
      const x = 8 + Math.round(wide * k / 8), top = 3 - Math.round(lift * k / 8);
      for (let y = top; y <= top + 9; y++) data[y][x] = y === top || y === top + 9 || k === 8 ? C.ink : t > 0.5 ? C.white : C.creamDim;
    }
    return { w: 17, h: 13, data };
  };

  /** A small iron sword, for mob drops. */
  S.sword = () => sprite([
    '..........ooo',
    '.........owwo',
    '........owwlo',
    '.......owwlo.',
    '......owwlo..',
    '..oo.owwlo...',
    '..oWowwlo....',
    '...oWwlo.....',
    '...ohWo......',
    '..ohoooWo....',
    '.ohho..oo....',
    'ooho.........',
    'ooo..........',
  ], { o: C.ink, w: '#ecebf3', l: '#a9a6b9', W: C.caramel, h: C.woodLight });

  /** A leaf, for the about section. */
  S.leaf = () => mask([
    '.......####',
    '.....######',
    '...########',
    '..#########',
    '.#########.',
    '.########..',
    '#######....',
    '#.###......',
    '#..........',
  ], { fill: C.green, light: C.greenLight, dark: C.greenDark, outline: C.ink });

  // ------------------------------------------------------------- scenery
  /** Blocky heightmap: steps of random width, flat across `flats` ([x0, x1, y]). */
  function heights(w, seed, base, spread, step, flats = []) {
    const rand = rng(seed), h = [];
    let cur = base, run = 0;
    for (let x = 0; x < w; x++) {
      const flat = flats.find(([a, b]) => x >= a && x <= b);
      if (flat) { cur = flat[2]; run = 0; } else if (run-- <= 0) {
        cur = Math.max(base - spread, Math.min(base + spread, cur + Math.round((rand() - 0.5) * 2 * step)));
        run = 2 + Math.floor(rand() * 6);
      }
      h.push(cur);
    }
    return h;
  }

  /**
   * An orchard tree: a trunk under a lumpy crown made of three overlapping
   * blobs, lit from the top left. `fruit` dots the crown with apples. The top
   * of the crown bends `lean` pixels to the right. Returns how far each row bends.
   */
  function tree(ctx, x, ground, h, col, fruit, seed = 1, lean = 0) {
    const rand = rng(seed);
    const r = Math.max(3, Math.round(h * 0.6));
    const cy = ground - h - r + 2;
    const bend = (y) => Math.round(lean * Math.max(0, 0.65 - 0.5 * (y - cy) / r));
    for (let j = 0; j < h; j++) px(ctx, x, ground - j - 1, col.trunk);
    if (h > 5) for (let j = 0; j < h - 2; j++) px(ctx, x + 1, ground - j - 1, col.trunkDark || col.trunk);
    const blobs = [[0, -r * 0.25, r], [-r * 0.65, r * 0.25, r * 0.72], [r * 0.7, r * 0.2, r * 0.75]];
    const inCrown = (i, j) => blobs.some(([bx, by, br]) => Math.hypot(i + 0.5 - bx, j + 0.5 - by) <= br);
    const cells = [];
    for (let j = -r * 1.4; j <= r * 1.2; j++) {
      for (let i = -r * 1.6; i <= r * 1.6; i++) {
        const I = Math.round(i), J = Math.round(j);
        if (!inCrown(I, J)) continue;
        const edge = !inCrown(I, J - 1) || !inCrown(I - 1, J) || !inCrown(I + 1, J) || !inCrown(I, J + 1);
        if (edge && rand() < 0.25) continue;
        let c = col.leaf;
        if (col.leafLight && (!inCrown(I, J - 1) || !inCrown(I - 1, J)) && I < r * 0.5) c = col.leafLight;
        else if (col.leafDark && (!inCrown(I, J + 1) || !inCrown(I + 1, J) || J > r * 0.55)) c = col.leafDark;
        cells.push([I, J]);
        px(ctx, x + I + bend(cy + J), cy + J, c);
      }
    }
    if (fruit) {
      const n = Math.round(r * 1.3);
      for (let k = 0; k < n && cells.length; k++) {
        const [I, J] = cells[Math.floor(rand() * cells.length)];
        px(ctx, x + I + bend(cy + J), cy + J, fruit);
      }
    }
    return bend;
  }

  /**
   * An ant that carries a crumb along `path` ([x, y] of its feet) while `t` goes from 0 to 1.
   * Let it start and end behind something.
   */
  function ant(ctx, path, t, crumb = C.caramelLight) {
    if (t <= 0 || t >= 1) return;
    const far = path.slice(1).map(([x, y], i) => Math.hypot(x - path[i][0], y - path[i][1]));
    let left = t * far.reduce((a, b) => a + b), i = 0;
    while (left > far[i]) left -= far[i++];
    const [x, y] = path[i].map((v, k) => Math.round(v + (path[i + 1][k] - v) * left / far[i]));
    const back = path[i + 1][0] < path[i][0] ? 1 : -1; // where its tail is
    for (let k = 0; k < 4; k++) px(ctx, x + k * back, y - 1, C.ink);
    (x % 2 ? [0, 2] : [1, 3]).forEach((k) => px(ctx, x + k * back, y, C.ink));
    px(ctx, x + back, y - 2, crumb);
    px(ctx, x + 2 * back, y - 2, shade(crumb, 0.86));
  }

  /** Rounded-rectangle frame: clears the corners and draws a 1px outline. */
  function frame(ctx, w, h, r, outline, inner) {
    const inside = (x, y) => {
      if (x < 0 || y < 0 || x >= w || y >= h) return false;
      const cx = x < r ? r : x >= w - r ? w - r : x + 0.5;
      const cy = y < r ? r : y >= h - r ? h - r : y + 0.5;
      return Math.hypot(x + 0.5 - cx, y + 0.5 - cy) <= r;
    };
    for (let y = 0; y < h; y++) {
      for (let x = 0; x < w; x++) {
        if (!inside(x, y)) ctx.clearRect(x, y, 1, 1);
        else if (!inside(x - 1, y) || !inside(x + 1, y) || !inside(x, y - 1) || !inside(x, y + 1)) px(ctx, x, y, outline);
        else if (inner && (!inside(x, y - 2) || !inside(x - 2, y) || !inside(x + 2, y))) px(ctx, x, y, inner);
      }
    }
    return inside;
  }

  // ------------------------------------------------------------- movement
  /** Where the loop is: frame `at` of `frames`. `show` sets it and everything that moves reads it. A PNG is frame 0. */
  const clock = { at: 0, frames: 24 };

  /** A sine wave from -1 to 1 that fits `times` whole periods into 24 frames. It is 0 on the first frame. */
  function sway(times = 1) {
    return Math.sin(2 * Math.PI * clock.at * times / 24);
  }

  /** How far (0..1) something is on its way that starts over `times` times per loop. It is 0 on the first frame. */
  function loop(times = 1) {
    return (clock.at * times / clock.frames) % 1;
  }

  /** The same for things that start over every 24 frames, however long the loop is. */
  function beat() {
    return (clock.at / 24) % 1;
  }

  /** How high something is that hops up to `h` pixels while `t` goes from 0 to 1. */
  function hop(t, h = 2) {
    return t > 0 && t < 1 ? Math.round(h * 4 * t * (1 - t)) : 0;
  }

  /** Bends a sprite sideways: row `y` moves `by(y)` pixels to the right. It gets a fresh outline, and 2 pixels of room on both sides. */
  function bent(spr, by) {
    const body = spr.data.map((row, y) => Array.from({ length: spr.w + 4 }, (_, x) => { const c = row[x - 2 - by(y)]; return c && c !== C.ink ? c : null; }));
    const at = (x, y) => body[y] && body[y][x];
    return { w: spr.w + 4, h: spr.h, data: body.map((row, y) => row.map((c, x) => c || (at(x - 1, y) || at(x + 1, y) || at(x, y - 1) || at(x, y + 1) ? C.ink : null))) };
  }

  /** Gives the pixels at `spots` ([x, y]) another colour, but only where the sprite has the colour `from`. */
  function speckle(spr, from, to, spots) {
    spots.forEach(([x, y]) => { if (spr.data[y] && spr.data[y][x] === from) spr.data[y][x] = to; });
    return spr;
  }

  /** Draws a caramel apple whose caramel runs: every drip grows, lets go of a drop, and starts over. */
  function drippingApple(ctx, x, y, d, opts = {}) {
    const runs = [6, 0, 3].map((start) => (clock.at - start + 24) % 24);
    const apple = S.caramelApple(d, { ...opts, drip: runs.map((age) => (age === 0 || age > 9 ? 0 : Math.min(2, Math.floor((age + 2) / 3)))) });
    draw(ctx, apple, x, y);
    const h = Math.round(d * 0.92), top = apple.h - h - 1;
    DRIPS.forEach(([across, len], i) => {
      const X = x + 1 + Math.floor(across * d), Y = y + top + Math.round(h * 0.46) + Math.round(h * len) + 1 + runs[i] - 10;
      if (runs[i] >= 10 && Y < y + apple.h - 2) { px(ctx, X, Y, C.caramelLight); px(ctx, X, Y + 1, C.caramelDark); }
    });
  }

  /** Paints the art `scale` times as big into `into`, and lets the renderer ask for every other frame of the loop. */
  function show(w, h, scale, paint, frames = 1, into = document.getElementById('art')) {
    const big = canvas(w * scale, h * scale), out = big.getContext('2d');
    out.imageSmoothingEnabled = false;
    into.prepend(big);
    global.FRAMES = frames;
    global.renderFrame = (at) => {
      clock.at = at;
      clock.frames = frames;
      const art = canvas(w, h);
      paint(art.getContext('2d', { willReadFrequently: true }));
      out.clearRect(0, 0, big.width, big.height);
      out.drawImage(art, 0, 0, big.width, big.height);
    };
    global.renderFrame(0);
    ready();
  }

  // ----------------------------------------------------------------- icon
  /** A sparkle that shrinks to its core and grows back. It is full on the first frame. */
  function twinkle(ctx, spr, x, y, times = 1) {
    const reach = Math.round(1 + 1.4 * Math.cos(2 * Math.PI * clock.at * times / 24));
    const m = (spr.w - 1) / 2;
    for (let j = 0; j < spr.h; j++) for (let i = 0; i < spr.w; i++) {
      if (Math.hypot(i - m, j - m) <= reach) px(ctx, x + i, y + j, spr.data[j][i]);
    }
  }

  /** The 32×32 mod icon: a caramel apple on a gingham picnic cloth. */
  function icon() {
    const W = 32, H = 32;
    const sub = canvas(W, H);
    const c = sub.getContext('2d');

    // Gingham cloth.
    for (let y = 0; y < H; y++) {
      for (let x = 0; x < W; x++) {
        px(c, x, y, gingham(x + 2, y + 2, 4, { both: C.tomato, one: '#f39c86', none: C.cream }));
      }
    }
    frame(c, W, H, 3, C.ink, null);

    // A cream plate for the apple to sit on.
    const prx = 13, pry = 3.5;
    const plate = bevel(26, 7, (x, y) => Math.hypot((x + 0.5 - prx) / prx, (y + 0.5 - pry) / pry) <= 1, {
      fill: C.cream, light: C.white, dark: C.creamDark, outline: C.ink,
      paint: (x, y) => (Math.hypot((x + 0.5 - prx) / (prx - 3.5), (y + 0.5 - pry + 0.5) / (pry - 1.3)) <= 1 ? C.creamDim : null),
    });
    draw(c, plate, 2, 22);

    const up = clock.at > 1 && clock.at < 12 ? 1 : 0; // a little hop on the plate
    drippingApple(c, 7, 4 - up, 17, { stick: 5 });

    twinkle(c, S.sparkle(), 3, 5);
    twinkle(c, S.sparkle(C.cream, C.white, C.caramelLight), 24, 4, 2);

    frame(c, W, H, 3, C.ink, null);
    return sub;
  }

  /** Marks the page as finished once fonts are loaded (the renderer waits on this). */
  function ready() {
    document.fonts.ready.then(() => requestAnimationFrame(() => { document.body.dataset.ready = '1'; }));
  }

  function param(name, fallback) {
    const v = new URLSearchParams(location.search).get(name);
    return v === null ? fallback : v;
  }

  global.PX = {
    C, rng, canvas, px, rect, scaled, shade, dither, vGradient, glow, gingham,
    sprite, bevel, mask, draw, compose, spriteCanvas, S, heights, tree, ant, frame,
    clock, sway, loop, hop, bent, drippingApple, show, icon, ready, param,
  };
})(window);
