# Source implementation notes

## Target

- Website: `https://www.javhdporn.net/`
- Repository: `Jaavhd-aniyomi`
- Language: English (`en`)
- Adult-content source: NSFW classification is set in module metadata.

## Current code

- Kotlin source: `src/en/javhd/src/eu/kanade/tachiyomi/animeextension/en/javhd/Javhd.kt`
- Module metadata: `src/en/javhd/build.gradle`
- Build workflow: `.github/workflows/build-javhd.yml`

Implemented in source code:
- Suspend catalog, latest, and search entry points.
- WordPress search query route `/?s={query}`.
- Listing card parsing using user-supplied HTML selectors.
- Basic detail-page metadata and single-item episode mapping.

Not yet verified or complete:
- Search pagination route after page 1.
- Whether the site's `rel=next` link is consistently present on later pages.
- Detail title/description selectors against complete current HTML.
- Successful compilation against the pinned extensions-lib 17 build template.
- Runtime behavior in Aniyomi Preview r8135.
- A supported player URL or media source.

## Aniyomi compatibility target

User's installed app: **Aniyomi Preview r8135**, build `97414446b`, dated 2026-09-15. The source class uses the suspend source contract:
- `getPopularAnime`, `getLatestUpdates`, `getSearchAnime`
- `getAnimeEpisodeUpdate`
- `getHosterList` and `getVideoList(hoster)`

Official API references:
- https://github.com/aniyomiorg/aniyomi/blob/main/source-api/src/commonMain/kotlin/eu/kanade/tachiyomi/animesource/AnimeSource.kt
- https://github.com/aniyomiorg/aniyomi/blob/main/source-api/src/commonMain/kotlin/eu/kanade/tachiyomi/animesource/online/AnimeHttpSource.kt

## Build setup

The module metadata advertises extensions-lib 17. The GitHub Actions workflow uses a pinned public extensions-source build template that includes a `common.gradle` capable of setting the extension library metadata to version 17. The workflow narrows the template's module list to this extension, compiles it, and uploads the debug APK as an artifact if successful.

The first workflow run is queued. Do not treat the source as compiled until the run finishes successfully.

## Player findings

The supplied detail-page HTML contains:
- `.responsive-player` background thumbnail CSS.
- `.wps-iframe-loader` loading element.
- `.play-button` activation element.
- A sponsored `#tracking-url` button.
- A separate K2S download link.

The user reports that tapping play first opens an advertisement, and after closing it the actual video loads. The static HTML excerpt did not include a playable iframe or media URL. A historical third-party discussion describes an older JAVHD implementation that dynamically inserted an iframe named `playeriframe` and generated a `blob:` URL. This is historical evidence only, not confirmation of the current implementation.

The source deliberately returns no hosters/videos. Do not present the tracking button or file-host download link as playback. Do not bypass DRM or access controls.

## Build checklist

- [x] Homepage HTML and listing-card markup received.
- [x] Search target confirmed from WordPress SearchAction metadata.
- [x] Homepage first next-page URL confirmed as `/page/2/`.
- [x] Initial Kotlin catalog/search/detail implementation committed.
- [x] Module metadata and CI build workflow committed.
- [ ] First CI build succeeds.
- [ ] Verify pagination beyond the first page.
- [ ] Verify detail selectors with full current page HTML.
- [ ] Install and test in Aniyomi Preview r8135.
- [ ] Implement playback only if a normal supported media URL is exposed.

## Constraints

Do not bypass DRM, login requirements, paywalls, CAPTCHAs, anti-bot protections, or other access controls. Do not rehost or redistribute media files. Do not claim the extension or APK is functional until compilation and in-app testing succeed.
