# Source implementation notes

## Target

- Website: `https://www.javhdporn.net/`
- Repository: `Jaavhd-aniyomi`
- Language: English (`en`)
- Adult-content source: NSFW classification is required in extension metadata.

## Current code

Initial Kotlin source committed at `src/en/javhd/Javhd.kt`.

Implemented in source code:
- Suspend catalog, latest, and search entry points.
- WordPress search query route `/?s={query}`.
- Listing card parsing using the user-supplied HTML selectors.
- Basic detail-page metadata and single-item episode mapping.

Not yet verified or complete:
- Search pagination route after page 1.
- Whether the site's `rel=next` link is consistently present on later pages.
- Detail title/description selectors against the complete current HTML.
- Gradle module setup and dependency coordinates compatible with extensions-lib v17.
- Compilation and runtime behavior in Aniyomi Preview r8135.
- A supported player URL or media source.

## Confirmed Aniyomi target

User's installed app: **Aniyomi Preview r8135**, build `97414446b`, dated 2026-09-15. The project targets the extensions-lib v17 suspend source API:
- `getPopularAnime`, `getLatestUpdates`, `getSearchAnime`
- `getAnimeEpisodeUpdate`
- `getHosterList` and `getVideoList(hoster)`

Official API reference:
- https://github.com/aniyomiorg/aniyomi/blob/main/source-api/src/commonMain/kotlin/eu/kanade/tachiyomi/animesource/AnimeSource.kt
- https://github.com/aniyomiorg/aniyomi/blob/main/source-api/src/commonMain/kotlin/eu/kanade/tachiyomi/animesource/online/AnimeHttpSource.kt

## Player findings

The supplied detail-page HTML contains:
- `.responsive-player` background thumbnail CSS.
- `.wps-iframe-loader` loading element.
- `.play-button` activation element.
- A sponsored `#tracking-url` button.
- A separate K2S download link.

The user reports that tapping play first opens an advertisement, and after closing it the actual video loads. The static HTML excerpt did not include a playable iframe or media URL. A historical third-party discussion describes an older JAVHD implementation that dynamically inserted an iframe named `playeriframe` and generated a `blob:` URL. This is historical evidence only and is not confirmation of the current implementation.

The current source deliberately returns no hosters/videos. Do not present the tracking button or file-host download link as playback. Do not attempt DRM or access-control circumvention.

## Build checklist

- [x] Homepage HTML and listing-card markup received.
- [x] Search target confirmed from WordPress SearchAction metadata.
- [x] Homepage first next-page URL confirmed as `/page/2/`.
- [x] Initial Kotlin catalog/search/detail implementation committed.
- [ ] Verify pagination beyond the first page.
- [ ] Verify detail selectors with full current page HTML.
- [ ] Establish a reproducible Gradle project targeting extensions-lib v17.
- [ ] Compile the extension.
- [ ] Install and test in Aniyomi Preview r8135.
- [ ] Implement playback only if a normal supported media URL is exposed.
- [ ] Add CI build and release artifacts after the project builds successfully.

## Constraints

Do not bypass DRM, login requirements, paywalls, CAPTCHAs, anti-bot protections, or other access controls. Do not rehost or redistribute media files. Do not claim the extension or APK is functional until compilation and in-app testing succeed.
