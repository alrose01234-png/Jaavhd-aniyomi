# Jaavhd-aniyomi

An Aniyomi source implementation for the public JAVHD website.

> **Status: initial Kotlin source and CI build workflow committed; build is pending.** Catalog, search, and basic detail parsing have been implemented from the HTML supplied during development. The build workflow has been added and its first run is queued. No installable APK is available until that run succeeds. Player extraction is not implemented because the current player has not been verified to expose a supported, publicly accessible media URL.

## Current implementation

- `src/en/javhd/src/eu/kanade/tachiyomi/animeextension/en/javhd/Javhd.kt` — source class targeting extensions-lib v17.
- `src/en/javhd/build.gradle` — module metadata, including NSFW flag and lib version 17.
- Catalog card parsing excludes native-ad cards.
- Search uses WordPress query format `/?s={query}`.
- Homepage first next-page URL is `/page/2/`; later pagination still needs live verification.
- Basic detail metadata parsing and one-episode mapping are present.

## Build

- `.github/workflows/build-javhd.yml` checks out a pinned extensions source build template, inserts this module, and runs `:src:en:javhd:assembleDebug`.
- Successful APKs are uploaded as a GitHub Actions artifact.
- The first build has been triggered; check the [Actions page](https://github.com/alrose01234-png/Jaavhd-aniyomi/actions) for its result.

## Not implemented yet

- Verified player/hoster extraction.
- Successful compilation and runtime testing.
- An installable APK until CI produces one.

## Safety and scope

The extension must not rehost media or bypass DRM, authentication, paywalls, CAPTCHAs, anti-bot protections, or other access controls. The sponsored tracking button and separate file-host download link are not treated as playable streams. Playback remains unsupported until a normal, supported media URL is verified and tested.
