# Source implementation notes

## Target

- Website: `https://www.javhdporn.net/`
- Project/repository: `Jaavhd-aniyomi`
- Intended source language: English (`en`)
- Intended source type: Aniyomi HTTP source
- Adult content: intended for adults; retain appropriate NSFW metadata and warnings.

## Verification required before coding

The target site could not be reliably inspected during initial setup. Do not invent selectors, routes, API endpoints, or media extraction rules. Verify the following against ordinary publicly accessible pages:

1. Homepage and catalog/listing URL patterns.
2. Search URL and query parameter behavior.
3. Pagination links and page numbering.
4. Detail page title, thumbnail, description, and video listing selectors.
5. Video page/player structure and any publicly exposed stream links.
6. Whether the site requires login or other access restrictions.

## Implementation checklist

- [ ] Confirm current site availability and page structure.
- [ ] Implement catalog and search requests.
- [ ] Parse listing cards and pagination.
- [ ] Parse detail pages and metadata.
- [ ] Parse video pages using only publicly accessible information.
- [ ] Add tests for representative pages.
- [ ] Build the extension APK.
- [ ] Install and test on Aniyomi.
- [ ] Add a release workflow and extension index only after successful testing.

## Constraints

Do not bypass DRM, login requirements, paywalls, CAPTCHAs, anti-bot protections, or other access controls. Do not rehost or redistribute the site's media files. If playback behavior cannot be verified through normal public access, document the limitation rather than attempting to circumvent it.


## Confirmed Aniyomi compatibility target

User's installed app is **Aniyomi Preview r8135**, build `97414446b`, dated 2026-09-15. The official Aniyomi release information for this build confirms support for **extensions-lib v17**.

Implementation must target the v17 source contract, not legacy RxJava-only APIs:

- Catalog/search use the suspend `getPopularAnime`, `getLatestUpdates`, and `getSearchAnime` methods.
- Details/episodes use the combined `getAnimeEpisodeUpdate` method.
- Playback uses `getHosterList` followed by `getVideoList(hoster)`; the legacy episode-based video method is deprecated.
- The source API defines `Hoster` and `Video` models for player handoff.

References:
- Aniyomi download/changelog: https://aniyomi.org/download/
- Aniyomi v17 source interface: https://github.com/aniyomiorg/aniyomi/blob/main/source-api/src/commonMain/kotlin/eu/kanade/tachiyomi/animesource/AnimeSource.kt
- Hoster model documentation: https://extension-docs.aniyomi.org/extensions-lib/eu.kanade.tachiyomi.animesource.model/-hoster/index.html

## Build status

- [x] User's Aniyomi target version identified.
- [x] extensions-lib v17 compatibility confirmed from official release information.
- [ ] Confirm current repository build template and dependency coordinates for v17.
- [ ] Verify JAVHD public HTML and selectors.
- [ ] Implement catalog, search, details, and hoster parsing.
- [ ] Verify whether a supported public video URL is exposed to the source.
- [ ] Compile and test on the user's Aniyomi Preview r8135.

The site/player inspection remains incomplete. The screenshots establish the visible page layout but do not establish the underlying HTML selectors or a direct playable stream URL. Do not mark playback as working until a real test succeeds.
