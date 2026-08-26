# Fix App Crash (ClassNotFoundException)

The app crashes immediately upon launch because it cannot find the `MainActivity` class. This is due to a mismatch between the `namespace` defined in `build.gradle.kts` (`com.cucikela`) and the actual package declaration in the source code (`com.example`).

The `AndroidManifest.xml` currently uses a relative name `.MainActivity`, which resolves to `com.cucikela.MainActivity`, but the class is actually `com.example.MainActivity`.

## Proposed Changes

### [app](file:///D:/CUCIKELAH/laundrypro/app)

#### [MODIFY] [AndroidManifest.xml](file:///D:/CUCIKELAH/laundrypro/app/src/main/AndroidManifest.xml)
- Change the activity name from `.MainActivity` to the fully qualified name `com.example.MainActivity`.

## Verification Plan

### Automated Tests
- Build the app to ensure manifest merging works correctly.
- Run the app on the device and monitor logcat for any further crashes.

### Manual Verification
- Verify that the app launches and stays open on the device.
