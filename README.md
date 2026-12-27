# Jaavhd-aniyomi

An Aniyomi extension project for the public JAVHD website.

> **Status: starter scaffold only.** This repository does not yet contain a working Aniyomi source or installable APK. The site's page structure, search and listing routes, pagination, and playback flow still need to be inspected and tested before implementation can be considered functional.

## Planned implementation

- Implement an Aniyomi `AnimeHttpSource` in Kotlin.
- Verify the site's catalog, detail pages, search, pagination, and video extraction using ordinary publicly accessible pages.
- Add source metadata and appropriate language/category settings.
- Build and test the extension with the Aniyomi extension tooling.
- Publish tested build artifacts and an extension index through GitHub Actions.

## Repository layout

- `SOURCE-IMPLEMENTATION-NOTES.md` — verification checklist and implementation notes.
- `.github/workflows/README.md` — notes for the future build/release workflow.

## Safety and scope

The extension should link to content hosted by the source website and should not rehost media. It must not bypass DRM, authentication, paywalls, or anti-bot/access controls. Do not claim playback support until it has been verified on a test build.
