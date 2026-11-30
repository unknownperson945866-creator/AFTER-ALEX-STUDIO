# Contributing

Thanks for helping improve AFTER ALEX STUDIO.

## Development rules
- Keep changes focused and explain the reason in each pull request.
- Do not commit API keys, signing keys, passwords, personal data, or local machine configuration.
- Preserve non-destructive editing: source media must not be modified by editing operations.
- Keep UI usable on phones, tablets, touchscreens, keyboards, and mice.
- Clearly label unfinished features; do not present placeholders as working tools.

## Pull requests
1. Work on a feature branch based on `develop`.
2. Describe the user-facing change and testing performed.
3. Confirm the Android Debug Build workflow passes.
4. Request review before merging into `develop`.

## Build
The GitHub Actions workflow builds a debug APK with JDK 21 and Android SDK 35.
