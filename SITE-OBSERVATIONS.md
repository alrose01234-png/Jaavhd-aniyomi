# Site observations from user screenshots

These observations come from three mobile-browser screenshots supplied on 2026-12-27. They are visual observations only; no HTML, DOM, network requests, or player source was available.

## Observed pages

- Homepage host: `javhdporn.net`
- Search page pattern: `/search/{query}`
- Video detail page pattern: `/video/{slug}`

The screenshots show a search for `SSIS-870`. The visible detail-page address is truncated in the screenshot, so the complete slug is not confirmed.

## Homepage

- Header with menu, site logo, and search icon.
- A "JAVHD Porn Videos" section.
- Video cards display a thumbnail, title, view count, and duration.

## Search results

- Heading: "Search Results for: SSIS-870".
- Result cards display thumbnails, title text, view counts, duration, and labels such as subtitle or uncensored status.

## Video detail

- Title and metadata are visible.
- Metadata labels include date, time, performers, studio, and tags.
- A related-videos section appears below the detail content.
- The screenshot does not establish the actual video player URL, stream format, or whether the visible media block is playable.

## Not yet verified

The screenshots do not reveal CSS selectors, pagination behavior, full detail slugs, the search form's exact submission method, or player/stream extraction. These must be inspected from page HTML and ordinary public requests before implementation. Do not guess them.

## Next evidence needed

Please copy and send the complete URL from the address bar while viewing the SSIS-870 detail page. If possible, also share the page source or a screenshot showing the actual player controls after scrolling to the player area.


## Additional public reference (unverified against current HTML)

A publicly available third-party userscript for JAVHD identifies these listing selectors:

- Listing card: `article.thumb-block`
- Card title: `header.entry-header`
- Duration: `.duration`
- Views: `.views`
- Listing container: `div:has(> article)`
- Pagination pattern: `/page/{number}/`

The userscript is useful as a lead, not authoritative site documentation. These selectors must be tested against current pages before being treated as stable. Search results also show the visible route pattern `/search/{query}`, and the user-confirmed detail route `/video/{slug}/`.
