#!/usr/bin/env node
/*
 * Renders every branding image from the HTML sources in ./src.
 *
 *   node render.js            render everything
 *   node render.js header     render only outputs whose path contains "header"
 *
 * Needs Playwright with Chromium: npm install && npx playwright install chromium
 */
const path = require('path');
const fs = require('fs');
const { chromium } = require('playwright');

const ROOT = __dirname;
const REPO = path.resolve(ROOT, '..');

const headers = [
  ['about', 'About', 'leaf'],
  ['features', 'Features', 'star'],
  ['the-menu', 'The menu', 'bowl'],
  ['ingredients', 'Finding ingredients', 'sword'],
  ['recipes', 'Recipes', 'book'],
  ['installation', 'Installation', 'arrow'],
  ['compatibility', 'Compatibility', 'puzzle'],
  ['faq', 'FAQ', 'question'],
  ['building', 'Building from source', 'hammer'],
  ['support', 'Support', 'bubble'],
];

const badges = [
  ['curseforge', 'platform', { platform: 'curseforge' }],
  ['modrinth', 'platform', { platform: 'modrinth' }],
  ['github', 'platform', { platform: 'github' }],
  ['fabric', 'loader', { loader: 'fabric' }],
  ['forge', 'loader', { loader: 'forge' }],
  ['neoforge', 'loader', { loader: 'neoforge' }],
  ['requires-balm', 'requires', { name: 'Balm' }],
  ['requires-fabric-api', 'requires', { name: 'Fabric API' }],
  ['minecraft', 'minecraft', { versions: '1.20.1 · 1.21.1 · 26.1–26.4' }],
];

// Every item gets a 64 px icon for the tables on the mod pages. Items whose model shows another
// texture (variants, shared textures) are mapped here.
const TEXTURES = path.join(REPO, 'shared/resources/assets/food_enhancements/textures/item');
const MODELS = path.join(REPO, 'shared/resources/assets/food_enhancements/models/item');
const items = fs.readdirSync(MODELS).filter((f) => f.endsWith('.json')).map((f) => {
  const model = JSON.parse(fs.readFileSync(path.join(MODELS, f), 'utf8'));
  const layer = (model.textures && model.textures.layer0) || '';
  return [f.slice(0, -5), layer.replace(/^food_enhancements:item\//, '')];
}).filter(([, texture]) => texture && fs.existsSync(path.join(TEXTURES, texture + '.png')));
// Jelly and ice cream come in a colour per flavour: one icon each for the recipe section.
for (const dish of ['jelly', 'ice_cream']) {
  for (const f of fs.readdirSync(path.join(TEXTURES, dish))) {
    if (f.endsWith('.png')) items.push([f.slice(0, -4), `${dish}/${f.slice(0, -4)}`]);
  }
}

const jobs = [
  { page: 'icon.html', query: { scale: 16 }, out: 'icon.png' },
  { page: 'icon.html', query: { scale: 8 }, out: '../shared/resources/food_enhancements.png' },
  { page: 'logo.html', out: 'logo.png' },
  { page: 'banner.html', out: 'banner.png' },
  { page: 'menu.html', out: 'menu.png' },
  { page: 'footer.html', out: 'footer.png' },
  ...headers.map(([file, title, icon]) => ({ page: 'header.html', query: { title, icon }, out: `headers/${file}.png` })),
  ...badges.map(([file, kind, q]) => ({ page: 'badge.html', query: { kind, ...q }, out: `badges/${file}.png` })),
  ...items.map(([item, texture]) => ({ page: 'item.html', query: { texture }, out: `items/${item}.png` })),
];

(async () => {
  const filter = process.argv[2];
  const todo = filter === 'sprites'
    ? [{ page: 'sprites.html', out: 'build/sprites.png' }]
    : jobs.filter((j) => !filter || j.out.includes(filter));
  const browser = await chromium.launch({ args: ['--allow-file-access-from-files'] });
  const page = await browser.newPage({ viewport: { width: 2000, height: 1200 }, deviceScaleFactor: 1 });
  page.on('pageerror', (e) => console.error('page error:', e.message));
  page.on('console', (m) => m.type() === 'error' && console.error('console:', m.text()));
  for (const job of todo) {
    const url = new URL('file://' + path.join(ROOT, 'src', job.page));
    for (const [k, v] of Object.entries(job.query || {})) url.searchParams.set(k, v);
    await page.goto(url.href);
    await page.waitForSelector('body[data-ready="1"]', { timeout: 15000 });
    const out = path.resolve(ROOT, job.out);
    fs.mkdirSync(path.dirname(out), { recursive: true });
    await page.locator('#art').screenshot({ path: out, omitBackground: true });
    console.log('rendered', path.relative(REPO, out));
  }
  await browser.close();
})().catch((e) => {
  console.error(e);
  process.exit(1);
});
