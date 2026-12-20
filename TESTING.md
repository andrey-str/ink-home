# Verification report — 1.1.0-plus

## Executed in the authoring environment

- Verified all 29 retrieved upstream files against the SHA-1 blob IDs returned by GitHub (including the five font files).
- `./test.sh`: PASS, 22 assertions for default state, pinning, duplicate elimination, reordering boundaries, hidden/unpinned behavior, persistence round trip, missing apps, restore and overlap handling. The environment's Java 21 compiler module was used with source/target 11 because the full JDK ct.sym is missing; the normal script uses javac --release 11.
- `java tests/ParseJava.java`: PASS, parsed all ten application Java source files with Java 11 syntax settings. This is a syntax check, not Android API type checking.
- XML parsed successfully; manifest app ID, target SDK, activity classes, router task affinity, original Onyx action and explicit KOReader query checked.
- Confirmed manifest declares only the original ACCESS_NETWORK_STATE permission, five font files have valid TrueType headers, and HomeRouter.java matches the upstream blob exactly.
- Shell syntax checks for build.sh and test.sh: PASS.
- `git diff --check`: PASS.

## Build status

APK build attempted, but this execution environment has no android.jar, Android SDK Build Tools (aapt2, d8, zipalign, apksigner) or sdkmanager. Network policy does not permit downloading the Android SDK from its public distribution host. The build exits with a clear missing-platform message. No APK was produced, no Android API linking or on-device tests were executed, and the GitHub Actions workflow has not been run.

The included workflow can be used on GitHub Actions or build locally with the SDK (see README). Keep signing keys private.

## Physical-device acceptance checklist (not executed)

1. Install alongside upstream Ink Home. Unfreeze Plus; clear original app's Home default and select Plus.
2. Verify Home from NeoReader, KOReader and native Notes; verify native tab intents still reach BOOX.
3. Hold an app, pin it, pin two more, move first/middle/last positions, unpin.
4. Hide an app, confirm it remains available in BOOX Apps and that hiding a pinned app removes its shortcut. Restore individually and all via Manage apps.
5. Re-open Plus and reboot; verify order, visibility and library preference persist.
6. Hold Library, select KOReader. Tap it; switch back to BOOX Library and test native library. Freeze/uninstall KOReader and check fallback.
7. Verify Quick note opens a blank note and the remaining five original shortcut actions work. Test BOOX home escape route.
8. Check 3-column layout, text legibility, dialog contrast and scrolling in portrait. Verify landscape does not block Manage apps (upstream layout is designed for portrait).
9. Clear Plus defaults and restore original or stock Home.

No new external communications or privileged actions.
