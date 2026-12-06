# tML Pocket Renderer Plugins

Android packaging projects for the ARM64 ANGLE, DXVK Native, GL4ES, MobileGL and MobileGlues plugins used by tML Pocket Launcher. Each module contains its discovery service, descriptor, prebuilt native libraries and upstream notices under `src/main/assets/`.

With JDK 17 or newer and Android SDK Platform 37 installed, run `./gradlew assembleDebug` to build all five plugins. On Windows use `gradlew.bat assembleDebug`. Each APK is written to its module’s `build/outputs/apk/debug/` directory. To build a single release variant, use e.g. `./gradlew :dxvk:assembleRelease`. Release signing uses the maintainer’s local signing configuration when present.

[Download published ARM64 plugins](https://github.com/FireworkSky/tML-Pocket-Renderers/releases) · [Launcher plugin protocol](https://github.com/FireworkSky/tML-Pocket-Launcher/blob/main/docs/renderer-plugin.md)
