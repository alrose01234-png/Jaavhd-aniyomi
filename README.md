# Jaavhd-aniyomi

An Aniyomi source implementation for the public JAVHD website.

> **Status: initial Kotlin source committed; not yet built or installable.** The catalog, search, and detail-page parsing code has been started from the HTML supplied during development. A complete Gradle extension build scaffold, compilation, and in-app testing are still outstanding. Player extraction is not implemented because the current player source has not been verified as a supported, publicly accessible media URL.

## Current implementation

- `src/en/javhd/Javhd.kt` — initial extensions-lib v17-style source class.
- Catalog cards: `article.thumb-block:not(.thumb-block-native-ad)`.
- Card link: `a.archive-entry[href]`.
- Card title: `header.entry-header span`, with link-title fallback.
- Thumbnail: `img[data-lazy-src]`, then `data-wpsrc`, then `src`.
- Views and duration: `span.views` and `span.duration`.
- Search: WordPress query format `/?s={query}`.
- Pagination: homepage advertises `/page/2/`; later page behavior still needs live verification.
- Details: basic metadata parsing is present but selectors need validation against a complete detail-page HTML sample.

## Not implemented yet

- Gradle project/module setup and dependency pinning for the user's Aniyomi Preview r8135.
- Verified player/hoster extraction.
- APK build, install, and runtime testing.
- GitHub Actions build and release workflow.

## Safety and scope

The extension must not rehost media or bypass DRM, authentication, paywalls, CAPTCHAs, anti-bot protections, or other access controls. The sponsored tracking button and separate file-host download link are not treated as playable streams. Playback must remain marked unsupported until a normal, supported media URL is verified and tested.
