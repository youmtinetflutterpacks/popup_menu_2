# Changelog

All notable changes to this package are documented in this file.

## [0.1.13] - 2026-12-17
- Updated version number to `0.1.13`.
- APK release workflow also builds and publishes the universal APK (`popup-menu-2-release-universal.apk`) alongside the split-per-ABI APKs.

## [0.1.12] - 2026-12-17
- Updated version number to `0.1.12`.
- APK release workflow now builds split-per-ABI APKs and publishes the renamed `popup-menu-2-release-<arch>.apk` files.
- Release workflow uploads the APKs as a build artifact and only creates a GitHub release on tag pushes.
- Bump GitHub Actions to `checkout@v4`, `setup-java@v4`, `upload-artifact@v4` and `action-gh-release@v2`.

## [0.1.11] - 2026-12-17
- Updated version number to `0.1.11`.
- Upgrade to Flutter SDK 3.50.3 and update dependencies.
- Migrate the example Android project to Gradle 9.5.0, AGP 9.3.1 and Kotlin 2.4.20 (new AGP DSL, built-in Kotlin, `compilerOptions`).
- Replace the removed `outputFileName` APK renaming with a copy task producing `popup-menu-2-<variant>-<arch>.apk`.
- Fix a `const Row` compile error in the example with Flutter 3.50.
- Bump the Flutter version used by the release workflow to 3.50.3.


## [0.1.7] - 2026-02-27
- Updated version number to `0.1.7` for the next release cycle.
- Update README: added demo links and updated the header image, and screenshots to better showcase the package features and design.
- Modernize the example code with beautiful design and a more comprehensive showcase of the package features. See the updated README for details.
- Add live web demo release and APK download links to the README.
- Migrate the example android to the latest Kotlin and Gradle versions for better compatibility and performance.
- Downgrade the min dart SDK to 2.18.0 for better compatibility with older Flutter versions.
- Add documentation to the codebase for better developer experience and maintainability.


## [0.1.6]
- Updated version number to `0.1.6` for the next release cycle.
- Update README.

`2026-02-22`

## 0.1.5

### Direction
- Promote the beta line to a stable release and improve production readiness.

### Changes
- Stable release following the `0.1.4` validation cycle.
- General reliability and release-readiness improvements.

## 0.1.4

### Direction
- Stabilize the beta before the next non-beta release.

### Changes
- Pre-release quality pass.
- Fixed issues found during beta usage.

## 0.1.3

### Direction
- Add small quality improvements to the package behavior and developer experience.

### Changes
- Minor improvements and polish updates.

## 0.1.2+1

### Direction
- Improve compatibility with modern Flutter targets.

### Changes
- Upgraded Flutter compatibility.
- Added WebAssembly (Wasm) support.
- Contribution credit: thanks to @MandaGate.

## 0.1.1

### Direction
- Expand customization and controller APIs.

### Changes
- Added `CustomPopupMenu`.
- Added `CustomPopupMenuController`.

## 0.1.0

### Direction
- Deliver a major internal evolution toward a more robust base.

### Changes
- Large architectural and behavioral updates.

## 0.0.8

### Direction
- Increase stability.

### Changes
- Bug fixes.

## 0.0.7

### Direction
- Improve interaction handling and user feedback.

### Changes
- Added dismiss-on-click-away behavior.
- Added waiting-state alternative when an item is clicked during processing.
- Internal code quality improvements.

## 0.0.6

### Direction
- Refine layout behavior and internal quality.

### Changes
- Fixed `maxColumns` behavior.
- Internal code quality improvements.

## 0.0.5

### Direction
- Address critical runtime stability issue.

### Changes
- Fixed issue where two widgets could use the same global key.

## 0.0.4

### Direction
- First public package release.

### Changes
- Initial release.
