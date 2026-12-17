# Ryzentronz Tester

Tester build of Ryzentronz (separate package `com.example.classtimetable.tester`) for previewing features before they land in the public app. Installs alongside the public app.

## Tester-only controls
- **Date picker** (2026-12-17 → 2027-12-31) and **time slider** — override the simulated date/time; greeting, leisure status and festival themes all follow the override. "↺ Today" resets to the real clock.
- **Festival jump picker** — tap any festival to preview its whole-app theme on its 2026/2027 date (national + Telugu set, 24 entries incl. Christmas 2026).
- Brainwash header video stays fixed top-right in every theme.

## Build
Offline, same pipeline as the public app (aapt2, javac, d8, zipalign, apksigner):

```bash
bash build.sh   # produces RyzentronzTester.apk
```

minSdk 21, targetSdk 30. Signing key `debug.jks` is generated once and reused (gitignored).
