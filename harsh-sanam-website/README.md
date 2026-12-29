# Harsh Sanam — Official Website

Standalone React + Vite static website establishing the official digital identity of **Harsh Sanam** (Cybersecurity & Digital Intelligence Creator — Quetta, Balochistan, Pakistan).

Zero Firebase. Zero backend. Zero paid dependencies. Ready for **GitHub + Cloudflare Pages (Free Plan)**.

## Included Original Photos & SEO Assets

- `public/images/harsh-sanam-cybersecurity.jpg` — Primary original portrait (converted from uploaded HEIC without altering face or identity)
- `public/images/harsh-sanam-portrait.jpg` — Secondary original portrait (converted from uploaded PNG)
- `public/favicon.svg` — Geometric HS octagonal shield icon
- `public/sitemap.xml` — Image-enabled XML sitemap referencing both portraits
- `public/robots.txt` — Crawl rules for `Googlebot` and `Googlebot-Image`
- `public/_headers` — Security and cache headers for Cloudflare Pages
- `index.html` — Title, meta description, canonical URL, Open Graph, Twitter/X Card, valid Schema.org `Person` JSON-LD with exact `sameAs` URLs, and crawlable `<noscript>` fallback

## Important: Update Your Domain Before Publishing

Once Cloudflare Pages gives you your live URL (for example `https://harsh-sanam.pages.dev` or your custom domain like `https://harshsanam.com`), replace `https://YOUR-DOMAIN.com` in these 3 files:

1. `index.html`
2. `public/sitemap.xml`
3. `public/robots.txt`

## Simple Deployment Guide (Android Phone Friendly)

1. **Create a GitHub account & repository**
   - Open `github.com` in Chrome on your Android phone.
   - Tap **+** → **New repository**, name it `harsh-sanam-website`, and create it.

2. **Upload this folder to GitHub**
   - Unzip `harsh-sanam-website.zip` on your phone (using Google Files / ZArchiver).
   - Inside your GitHub repository, tap **Add file** → **Upload files** and upload the contents (`index.html`, `package.json`, `vite.config.js`, `src/`, `public/`).
   - Tap **Commit changes**. *(Do NOT upload `node_modules`.)*

3. **Deploy free on Cloudflare Pages**
   - Open `dash.cloudflare.com` and sign in.
   - Go to **Workers & Pages** → **Create** → **Pages** → **Connect to Git**.
   - Select your `harsh-sanam-website` repository.
   - Use these exact build settings:
     - **Framework preset**: `Vite`
     - **Build command**: `npm run build`
     - **Build output directory**: `dist`
   - Tap **Save and Deploy**.

4. **Submit to Google Search Console**
   - Open `search.google.com/search-console`.
   - Add your live URL, verify ownership, and submit `https://YOUR-DOMAIN.com/sitemap.xml`.
   - Add your live website URL to your Instagram, LinkedIn, and YouTube bios so all profiles cross-reference one consistent identity.

## Local Build Verification

```bash
npm install
npm run build
```

Production static output is generated in `dist/`.

## Notes on Search Visibility

No website can guarantee Google indexing, a Knowledge Panel, AI Overview placement, or Google Images ranking. This project provides a technically valid, fast, mobile-first foundation using your real portraits and verified public links.
