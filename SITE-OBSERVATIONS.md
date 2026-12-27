# Site observations from user screenshots and supplied HTML

These observations come from mobile-browser screenshots and a partial homepage HTML document supplied on 2026-12-27. The HTML currently includes the document head and only the opening of the body; it does not yet include the video-card markup.

## Observed pages

- Site host: `www.javhdporn.net`
- Homepage canonical URL: `https://www.javhdporn.net/`
- Video detail URL pattern: `/video/{slug}/`
- The supplied homepage JSON-LD declares a WordPress SearchAction target:
  `https://www.javhdporn.net/?s={search_term_string}`
- A screenshot previously showed a search-results page for `SSIS-870`, but its route was not enough to establish the canonical search URL. Prefer the SearchAction query format unless live page evidence establishes otherwise.

## Homepage

Screenshots show:
- Header with menu, site logo, and search icon.
- A "JAVHD Porn Videos" section.
- Video cards display a thumbnail, title, view count, and duration.

The supplied HTML head confirms:
- WordPress site using the `kingtube` theme, version `1.10.1`.
- jQuery 3.7.1 is loaded.
- Homepage canonical URL is `https://www.javhdporn.net/`.
- The Yoast JSON-LD graph identifies the page as a `CollectionPage`.
- SearchAction target uses the `?s={search_term_string}` query parameter.
- The supplied excerpt ends immediately after the opening `<body>` and page wrapper; it contains no listing-card or pagination markup.

## Search results

A screenshot shows:
- Heading: "Search Results for: SSIS-870".
- Result cards display thumbnails, title text, view counts, duration, and labels such as subtitle or uncensored status.

The exact result-card markup and pagination links remain unverified.

## Video detail

- User supplied the detail URL: `https://www.javhdporn.net/video/ssis-870/`.
- Screenshots show title and metadata labels including date, time, performers, studio, and tags.
- A related-videos section appears below the detail content.
- The player screenshot shows a player interface and separate outbound links, but does not establish a playable stream URL, stream format, or whether the player source can be handed to Aniyomi.

## Candidate selectors (unverified)

A publicly available third-party userscript suggested:
- Listing card: `article.thumb-block`
- Card title: `header.entry-header`
- Duration: `.duration`
- Views: `.views`
- Listing container: `div:has(> article)`
- Pagination pattern: `/page/{number}/`

These are leads only. Test them against current page HTML before implementation.

## Not yet verified

- Current listing-card HTML and image attributes.
- Pagination links and behavior.
- Search form submission and exact results URL for current site.
- Detail-page metadata selectors.
- Player iframe/embed URL, source URL, and stream format.
- Whether the public player source can be obtained through ordinary page access.

Do not guess selectors or media URLs. Do not bypass login, CAPTCHA, DRM, or other access controls.

## Next evidence needed

Please send the remainder of the homepage HTML starting after the opening `<body>` tag, especially the section containing the video cards and pagination. For playback, the detail-page HTML around the player/embed element will be needed separately.
