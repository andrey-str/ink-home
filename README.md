# Ink Home Plus — BOOX Go 10.3

Unofficial personal modification of [YadaCoder/ink-home](https://github.com/YadaCoder/ink-home) 1.0.0 (MIT, © 2026 Yad Hersh). Original Java sources, fonts and font licenses were retrieved from upstream main and checked against GitHub blob SHA-1s. The fork preserves upstream documentation and screenshots.

## Changes in 1.2.0-plus

- Pinned shortcuts remain on Home even if a package is frozen, disabled or not returned by Android. Labels are cached locally and unavailable shortcuts stay reorderable/removable.
- **All apps** opens a separate alphabetical catalog, including pinned apps and disabled launch activities returned by Android. Hidden apps stay excluded.
- Home shows pins only by default. **Manage → Show other apps on home** enables the optional unpinned list.
- Unavailable shortcuts offer App info / BOOX home and instructions to unfreeze; this app cannot automatically unfreeze packages.

- Hold any app → **Pin to home**. Pinned apps appear first, in their own grid.
- Hold a pinned app → **Move earlier / Move later** (left/right across rows), or unpin it.
- Hold an app → **Hide from home**. This only hides the icon in Ink Home Plus; it never disables, uninstalls or freezes the app.
- **Manage apps → Restore hidden apps** restores one app or all. Restored apps return to the alphabetic list.
- Hold **Library** → choose **BOOX Library** or **KOReader**. The same choice is under Manage apps. If KOReader is missing/frozen, the native library is the fallback.
- All choices are saved locally. The native Notes, Quick note, Files, Settings, Boox home and status personalization remain intact.
- No root, new permissions, internet access or background service.

## Install and switch Home

Package: `dev.inkhome.plus` (separate from the original `dev.inkhome`), min Android 8, target Android 14. Original Java namespace is intentionally unchanged. The original package can remain installed; it will not appear in the app grid.

1. Install the signed APK from Releases or build it from this source. If Android rejects an update because the previous CI signing key differs, uninstall only the older Plus edition first (local preferences will reset).
2. In BOOX Apps → App Management → App Freeze, unfreeze Ink Home Plus.
3. If original Ink Home already handles Home, clear its default preferences in system App Info → Open by default. Do not remove its data.
4. Press Home, choose **Ink Home Plus**, then Always. Exact BOOX settings labels depend on firmware.
5. To revert, clear Ink Home Plus defaults and choose original Ink Home or BOOX; or uninstall Plus. Use the **Boox home** tile at any time.

The original HomeRouter Java implementation is unchanged; the manifest adapts activity names and router task affinity to the separate app ID. It handles the original Onyx implicit intent and forwards stock tab requests. This mechanism was documented upstream for Go 10.3 Gen II Lumi firmware 4.2; your original Go 10.3 firmware must be tested on the physical device.

## Linux / macOS build

Install a complete JDK (17 or 21), Android SDK with command-line tools, and zip.
With SDK command-line tools already available, for example on Linux:

```sh
export ANDROID_HOME="$HOME/Android/Sdk"
sdkmanager "platforms;android-35" "build-tools;35.0.0"
./test.sh
./build.sh
```

On macOS the default SDK path is `$HOME/Library/Android/sdk`.
The output is `build/ink-home-1.2.0-plus.apk`.

Verify:
```sh
"$ANDROID_HOME/build-tools/35.0.0/apksigner" verify --verbose --print-certs build/ink-home-1.2.0-plus.apk
"$ANDROID_HOME/build-tools/35.0.0/aapt2" dump badging build/ink-home-1.2.0-plus.apk
```

Optional direct USB install:
```sh
adb install -r build/ink-home-1.2.0-plus.apk
```

For future upgrades retain the generated `debug.keystore` privately, or configure your own key in `local.env` as described in docs/building.md. Never commit a signing key. GitHub Actions builds and verifies an APK and uploads it as a workflow artifact. On the fork main branch, it also publishes the first verified APK as a prerelease, without overwriting an existing release. Clean CI builds generate a new debug signing key, so future APKs cannot update one another in-place unless a consistent private signing key is configured. The initial release is intended for device testing.

## Verification

See TESTING.md for automated tests, build limitations and a physical-device checklist.

## Licenses

MIT upstream code: LICENSE. Bundled Literata / JetBrains Mono fonts: licenses/.
Original README is retained as UPSTREAM-README.md. See docs/how-it-works.md for the original routing mechanism.
