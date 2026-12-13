# Second Shift

Second Shift is a Kotlin/PICO Spatial SDK starter for a game about working with your past self aboard a stalled space station. There are two interactive puzzle modes. They share a three-panel volumetric layout: Port, Starboard, and a lower control console. The starter does not yet include a modeled room, walking, or a ghost avatar. An 'ECHO' label shows which clock your past self pressed.

## Try the puzzles

1. **Link the clocks:** Press Port, then Rewind, then press Starboard on beat 1. You should see `ECHO` at Port, `LIVE` at Starboard, and `CLOCKS LINKED` on the console.
2. **Hit the marked beat:** Choose Change puzzle. Step twice, press Port, and rewind. Step twice and press Starboard to link on beat 3. For a failure test, Step three times on replay, then use Retry tape and solve it without recording again.

Nothing advances while you wait. `Step +1` explicitly moves the timeline forward without pressing either clock. This is the stationary prototype of move-to-advance-time. No physical walking is needed.

## Build and run

Set up a supported machine with a compatible PICO OS 6 emulator and Android SDK platform 35. See the [PICO development setup](https://developer.picoxr.com/document/spatial-sdk/set-up-development-environment/) and [competition Kotlin setup](https://picospaceprogram.com/setup/native-kotlin.md). Use JDK 17 for Gradle. The app targets arm64 and is intended for the official PICO emulator, not a stock Android phone emulator.

Open this directory in Android Studio and choose the PICO OS 6 emulator. From a terminal:

```sh
sh ./gradlew :app:testDebugUnitTest :app:assembleDebug
adb devices
adb -s <pico-emulator-serial> install -r app/build/outputs/apk/debug/app-debug.apk
adb -s <pico-emulator-serial> shell am start -n com.soundguy.picospace/.LaunchActivity
```

On Windows use `gradlew.bat`. Use the emulator's spatial pointer for the three panels. No account or network is needed inside the app.

The seven Kotlin/JVM rules tests passed independently of Android. Android build and official PICO emulator rendering/input are not yet verified. See [emulator checks](docs/TESTING.md) and [design](docs/DESIGN.md).

The Gradle/manifest setup and SpatialView attachment pattern reference PICO's [Physics sample](https://github.com/Pico-Developer/PICO-Spatial-SDK-Sample-Physics) at `47fa85661a0bd7ff6fa5c1874f2ce4f555489a4e`. See [third-party notices](docs/THIRD_PARTY.md).

This starter uses **Second Shift** as a working title; the project brief is **Space and time**.
