# HANDOFF — Ryzentronz Tester

Resume point for the next agent (Antigravity). Read this + `LEDGER.md` first, then `git pull`.

## What this is
Ryzentronz = class timetable app + home-screen widget for II-BHMS (KKC Homoeopathic Medical College & Hospital), timetable w.e.f. 15/12/2026.

Two sibling repos (do not confuse them):
- **Public app:** github.com/aecym-builds/Ryzentronz — Android APK (`com.example.classtimetable`) + widget + PWA on GitHub Pages (https://aecym-builds.github.io/Ryzentronz/). **Unchanged by tester work.**
- **This repo (Tester):** github.com/aecym-builds/Ryzentronz-Tester — separate package `com.example.classtimetable.tester`, label "Ryzentronz Tester", installs alongside public. App-only (no widget receiver). Tester features land here first; only maker-approved bits move to public.
- **Heimdall:** github.com/aecym-builds/heimdall — verifier/installer bus. Orders live in `HANDOFF.md` there (see Order 7/8/9/10), results in its `LEDGER.md`. Pull it before building; apply only the newest app order.

Local paths: `~/projects/RyzentronzTester` (this), `~/projects/Ryzentronz` (public), `~/heimdall`, SDK at `~/android-sdk` (build-tools 36.0.0, platform android-36).

## Done (tester, verified in latest build)
- First-run login, no password: name input ("Enter your name") with suggestions from the maker's **92-name roster** (numbers stripped; `Naga Lakshmi K` is #92), batch pills **A/B/C/D below it** (required). Any name accepted; roster match uses canonical spelling. Saved in `localStorage` (`ryz_tester_user`); ⇄ button next to egg logs out / switches user.
- Header when logged in: **"<greeting>, Dr. <name>"** (Subodayam / Subha Madhyanam / Subha Sayantram / Subha Rathri by time; no "Ryzentronz" word), small `Batch X` tag under the date.
- Tester override bar: calendar **date picker** (2026-12-17→2027-12-31) + **time slider** + ↺ Today reset + festival jump chips. Everything (greeting, leisure, status, day state) computes from the override; real clock untouched. Bar is collapsible (▾).
- Festival themes (app surface): **black background always** (maker direction — no colour washes), festival **pixel scenes/particles only on festival days** (warden canvas `#pixFx`), dark festival banner (emoji + greeting + date). Brainwash header video **fixed top-right, 64px circle**, same place/size in every theme.
- Entry: black splash, native CSS star-R animation (spins in left → shine → spins out right, 2s, tap skips), then elements reveal one-by-one (staggered rise gated on entry finish). No video player for entry (no `entry.mp4` — deleted; maker video was tried in Order 9 final, superseded by Order 10 correction).
- ★R star button in header **is the app logo itself** (chrome star R image): opens reminders panel (add text+date+time, Done/Delete, localStorage). Native alarms via JS bridge `AndroidReminders` → AlarmManager exact-with-inexact-fallback → notification even when closed; SharedPreferences mirror + BootReceiver re-arms after reboot; POST_NOTIFICATIONS requested on first schedule. **Bridge must run on UI thread** (see Blockers).
- Tutorial on first open after login (star=reminders, day=classes, egg=surprise, Got-it skip persisted); long-press ★R reopens it.
- Egg button moved beside the Unity footer (strikethrough preserved) + "issues/ideas unte text me 😉" line under it. In-app big clock removed (`#clock{display:none}`; tester time label is the override control, not the clock).
- Layout: single-column week (stacked full-width day cards, no cut), teacher names single-line nowrap ellipsis with **Sir** (male) / **Madam** (female) suffixes (e.g. Dr. Naik Sir, Dr. Sahithi Madam).
- Splash/login sequencing: splash always plays first; login reveals only after splash finishes (pending flag); splash failsafe hides itself after 2.4s and `window.onerror` dismisses it — no permanent black screen.

## Schedule data (single source: Schedule.java + index.html DAYS)
Mon–Sat classes 9:30 AM–4:30 PM core hours (see `Schedule.java`); break 11:30–11:45, lunch 12:45–1:30. Sunday no classes.
Widget-only custom slots (from earlier public build): పాణి పీలో 11:30–11:44 AM Mon–Sat incl. Monday (during Camp), dieting aa?? 12:45–1:28 PM.
Widget leisure cycle (public widget; tester app status mirrors it): Paduko bro 11PM–4AM, Topper lecharu 4–6AM, nidra chaal ley 6–7AM, Proxy veyaru 7–9:30AM, Rest tisko 4:30–7PM, Chadukondi 1stuu 7–10PM, Padukunta annav 10–11PM. Sunday daytime specials: Em undhi le inka (10AM–12:30PM), sooper tasteuu (1–2PM), ipudu ayina worklu rayi!! (4–7PM), repu veldhama? (8–10PM), then regular leisure cycle after 10PM.
Festival set for themes (2027 + Christmas 2026): 23 themes — national 9 (New Year, Republic, Holi, Eid al-Fitr, Bakrid, Independence, Rakhi, Dussehra, Diwali, Christmas — Gandhi Jayanti removed by maker) + Telugu 10 (Bhogi, Sankranti, Kanuma, Shivaratri, Ugadi, Rama Navami, Hanuman Jayanti, Bonalu, Varalakshmi, Janmashtami, Vinayaka, Bathukamma — Karthika Deepam removed). Dates verified against timeanddate/Drik Panchang; movable dates hard-coded per year in the FEST array.

## Next (exact steps, in order)
0. ~~**Heimdall Order 11 STRICT FINAL:**~~ **Done** (2026-12-17).
0b. ~~**Heimdall Order 12:**~~ **Done** (2026-12-17).
0c. ~~**Heimdall Order 14 COMPLETE FINAL:**~~ **Done** (2026-12-17).
0d. ~~**Heimdall Order 15 COMPLETE:**~~ **Done** (2026-12-17).
0e. ~~**Heimdall Order 16 COMPLETE:**~~ **Done** (2026-12-17).
0f. ~~**Heimdall Order 17 COMPLETE:**~~ **Done** (2026-12-17): pulled `d69576c` (no tap highlight rectangles), added `INTERNET` permission in `AndroidManifest.xml`, added `requestNotificationPermission()` on app open (`onCreate`) + reminder set in `MainActivity.java`, added GitHub release update check on app open (`checkForUpdate()` -> `AlertDialog` prompt + `updates` notification, tap opens APK download URL, never silent), rebuilt + verified (`sha256: 2c509f5d…2367`), proof `heimdall/order17-proof.png`, refreshed `v1.0-test` release.
1. Maker tests the current tester build (entry → login → tutorial → festival picker → reminders alarm). Collect fixes; do not port anything to the public app until maker approves the tester.
2. Pending maker plans not yet built: (a) remote timetable JSON (monthly updates without APK rebuilds — fetch on open, bundled fallback; widget reads saved copy at boundary refreshes); (b) open-counter analytics (IST-bucketed opens; GitHub only gives cumulative APK downloads, currently 25 on public release); (c) native iOS app + WidgetKit (needs Apple Developer account + Mac/CI signing; PWA already live for iPhone).
3. After tester approval: port approved features (login/batch, festival themes, greeting) to the public repo in one build round, refresh its release + Pages, log in heimdall LEDGER.

## How to run / build / test
```bash
bash build.sh   # offline SDK build → RyzentronzTester.apk (verified in CI-less local env)
$HOME/android-sdk/build-tools/36.0.0/apksigner verify RyzentronzTester.apk
```
Signing: `debug.jks` in repo root (gitignored, generated once, reused — never commit it; APKs also gitignored). Releases: `gh release upload v1.0-test RyzentronzTester.apk --repo aecym-builds/Ryzentronz-Tester --clobber`; copy APK to `/sdcard/Download/` too.
Headless proof trick: serve the folder (`python3 -m http.server`), drive `$PREFIX/opt/chromium-beta/chrome --headless=new --remote-debugging-port=…`, hide `#entry` via Runtime.evaluate, capture screenshot. DOM brand check: brand text should read e.g. "Subha Rathri, Dr. Aseem Ahmad".
Heimdall loop: pull heimdall → read newest Order in its HANDOFF.md → pull this repo → build → release → append its LEDGER.md → push both repos.

## Blockers / known traps
- **Warden index rewrites keep dropping installer patches** (login, black-bg, single-column, greeting-name have each been lost at least once when the warden based a commit on an older index). After every pull, grep-verify: `loginOverlay`, `remPanel`, `pixFx`, `currentUser?(greet+', Dr. '`, `document.body.style.background=''`, `.week{grid-template-columns:1fr`. Re-apply from git history (`git log --all --oneline -- index.html`) if missing.
- **JS bridge threads:** WebView `@JavascriptInterface` methods run on a background thread; calling `requestPermissions()` or UI work there crashes real phones (total black-screen crash, Dec 17). Always wrap bridge bodies in `runOnUiThread` + try/catch.
- Exact alarms (API 31+) need `canScheduleExactAlarms()`; code falls back to inexact while-idle so reminders may drift minutes under Doze — acceptable, never crash.
- Notification permission (API 33+) is requested on first reminder schedule; without it notifications are silently dropped.
- No emulator/device here: native crash verification is via code inspection + headless Chromium for the web layer only. Maker's on-device test is the real gate.
- `debug.jks` must never be committed (gitignored). If lost, a new keystore forces uninstall/reinstall for existing installs.

## Key decisions (and why)
- Tester is a **separate package/app** so experiments never break the public app the class uses.
- **Black background + effects only** (maker): festival gradients washed out readability; scenes/particles over black tested better.
- **Login has no password, name+batch only** (maker): batch is self-selected, stored locally; roster only powers suggestions/canonical spelling.
- **Greeting + Dr. name replaces "Ryzentronz" in header** (maker): personalised header; Batch tag keeps cohort visible.
- **Leisure/festival colours slot-wise varied** (warden correction, supersedes an earlier all-sunset-orange build).
- **Widget untouched in tester** (app-only preview): avoids duplicate-widget confusion; widget logic lives in the public repo's Schedule.java.
