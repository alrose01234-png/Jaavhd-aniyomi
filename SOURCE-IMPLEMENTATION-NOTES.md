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
