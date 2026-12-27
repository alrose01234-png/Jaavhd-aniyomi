# Player observations

Page: `https://www.javhdporn.net/video/ssis-870/`

## Confirmed from supplied HTML and user testing

- Player poster is styled through `.responsive-player`.
- Loading indicator: `.wps-iframe-loader`.
- Activation element: `.play-button`.
- Sponsored outbound button: `a#tracking-url`.
- Separate sponsored download link: K2S.
- User reports: tapping play opens an advertisement; after closing it, the actual video loads inside the JAVHD page.

## Important distinction

The HTML captured before activating the player does not contain the actual loaded player iframe or a playable media URL. A historical third-party discussion about an older JAVHD player describes inserting an iframe with ID `playeriframe` and a generated `blob:` URL after a click. That discussion is not proof that the current JAVHD page behaves the same way.

The tracking button and K2S download link are not treated as stream URLs. The source implementation currently returns an empty hoster/video list rather than handing an invalid URL to Aniyomi's player.

## Playback status

**Not implemented / not verified.**

Playback can be added only after identifying a normal, publicly accessible media URL or supported embed that does not require DRM circumvention, authentication bypass, CAPTCHA bypass, or other access-control evasion.
