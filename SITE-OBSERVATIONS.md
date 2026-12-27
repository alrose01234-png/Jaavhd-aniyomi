# Site observations from user-supplied HTML

Observations below are based on HTML pasted by the user on 2026-12-27 and the earlier page screenshots.

## Routes

- Homepage: `https://www.javhdporn.net/`
- Video detail pattern: `/video/{slug}/`
- WordPress SearchAction: `https://www.javhdporn.net/?s={search_term_string}`
- Homepage head contains `<link rel="next" href="https://www.javhdporn.net/page/2/" />`.
- The first next-page URL is confirmed. The pattern for later pages is plausible but not yet checked.

## Confirmed listing-card markup

The user supplied this complete beginning of a real card:

```html
<article id="post-930499" data-video-uid="1" data-post-id="930499" class="thumb-block full-width loop-video">
  <a class="archive-entry" href="https://www.javhdporn.net/video/mbraa-364/" title="MBRAA-364 Excessive Debut! / Natori Nene">
    ...
    <img class="video-img loaded" ... data-wpsrc="..." data-lazy-src="...">
    <span class="views">84</span>
    <span class="duration">01:10:00</span>
    <header class="entry-header"><span>MBRAA-364 Excessive Debut! / Natori Nene</span></header>
  </a>
</article>
```

Confirmed selectors:
- Card: `article.thumb-block`
- Exclude native ad cards: `:not(.thumb-block-native-ad)`
- Link: `a.archive-entry[href]`
- Title: `header.entry-header span` (fallback: link `title` attribute)
- Thumbnail: `img[data-lazy-src]`, with `data-wpsrc` fallback
- Views: `span.views`
- Duration: `span.duration`

An adjacent element `article#native-banner-ad-1.thumb-block-native-ad` was confirmed to be a native advertisement and must be excluded from catalog results.

## Detail page/player

Page inspected: `https://www.javhdporn.net/video/ssis-870/`

User-supplied HTML fragments confirm:
- `.responsive-player` CSS background contains a poster image.
- `.wps-iframe-loader` is a loading indicator.
- `.play-button` is the activation element.
- A sponsored `#tracking-url` button links away from the page.
- A separate download link points to K2S and is marked sponsored/nofollow.

User reports that pressing play opens an advertisement first; after closing it, the actual video loads. The original static HTML excerpt did not reveal the active player iframe or media URL.

## Remaining unknowns

- Search pagination beyond page 1.
- Exact detail-page title/metadata selectors.
- Current player iframe URL and whether it exposes a supported media URL.
- Whether the stream is protected or requires a provider-specific browser player.

Do not infer a direct stream URL from the poster image, tracking link, download link, or historical player code.
