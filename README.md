# tML Pocket Renderer Plugins

Android packaging projects for the ARM64 ANGLE, DXVK Native, GL4ES, MobileGL and MobileGlues plugins used by tML Pocket Launcher. Each module contains its discovery service, descriptor, prebuilt native libraries and upstream notices under `src/main/assets/`.

## Renderer source repositories

Each fork opens on the `tml-android` branch. The revision links pin the source associated with the published ARM64 plugins.

| Renderer | Source fork | Pinned revision | Origin of the packaged libraries |
| --- | --- | --- | --- |
| DXVK Native 3.2.1 | [dxvk-android](https://github.com/FireworkSky/dxvk-android) | [`de07793`](https://github.com/FireworkSky/dxvk-android/tree/de07793bb67f9a4573ebcffae060c7a124748f1d) | Locally built D3D11 and DXGI libraries (DXVK 3.2.1: `dxbc-spirv` shader compiler lockup fix + Turnip preraster pipeline workaround) with Android SDL2 and Vulkan presentation changes. The bundled vkd3d 1.18 libraries came from [RotatingArtLauncher](https://github.com/RotatingArtDev/RotatingartLauncher/tree/20c467f67b6119130c42d8de7fa46d1c978484ae/app/src/main). |
| GL4ES 1.1.7 | [gl4es](https://github.com/FireworkSky/gl4es) | [`5f2f76d`](https://github.com/FireworkSky/gl4es/tree/5f2f76d79f74ea0173e4b4fd7749b59fcf7a64a2) | Locally built GL and EGL libraries with framebuffer scaling, cached ES3 blit detection, and valid `glMapBufferRange` bitflag fixes. |
| ANGLE 2.1.1 | [angle](https://github.com/FireworkSky/angle) | [`2f91cb5`](https://github.com/FireworkSky/angle/tree/2f91cb5f753e9cc3f8716041cc32f55d86bd23eb) | Prebuilt EGL and GLES libraries for the Android 9+ plugin, taken from [ZalithLauncher2](https://github.com/ZalithLauncher/ZalithLauncher2/tree/8f9afd894c118376177bb262527a55a68c01a32a/ZalithLauncher/src/main/jniLibs/arm64-v8a). |
| MobileGL 26.11-alpha.2 | [MobileGL](https://github.com/FireworkSky/MobileGL) | [`a54c7b4`](https://github.com/FireworkSky/MobileGL/tree/a54c7b49c9d89d7fe19ab6eaab1e5f0ef26c0ee1) | Prebuilt DirectGLES library from the [upstream plugin APK](https://github.com/MobileGL-Dev/MobileGL/releases/tag/v26.11-alpha.2). |
| MobileGlues 2.0.1.1 | [MobileGlues](https://github.com/FireworkSky/MobileGlues) | [`99c5dbf`](https://github.com/FireworkSky/MobileGlues/tree/99c5dbf69077621124bcd8ba97204aa295f7c955) | Prebuilt library from the [upstream release](https://github.com/MobileGL-Dev/MobileGlues-release/releases/tag/V2.0.1.1). Its [Android build project](https://github.com/MobileGL-Dev/MobileGlues-plugin/tree/60bf5134cb853db98d5c0071a803616892166232) pins this renderer commit. |

DXVK and GL4ES were built for `arm64-v8a` and API 28 with Android NDK r30. The archived DXVK Meson cross file (`android-arm64.ini`) records the original machine's paths. To build on another machine, update the NDK path and `sdl2_include` property in the cross file to point to the [launcher’s SDL2 headers](https://github.com/RotatingArtDev/SDL/tree/a11d64ff44fdeb22af604d7bc1c77e941bfd0d67/include).

## Build the plugin APKs

With JDK 17 or newer and Android SDK Platform 37 installed, run `./gradlew assembleDebug` to build all five plugins. On Windows use `gradlew.bat assembleDebug`. Each APK is written to its module’s `build/outputs/apk/debug/` directory. To build a single release variant, use e.g. `./gradlew :dxvk:assembleRelease`. Release signing uses the maintainer’s local signing configuration when present.

[Download published ARM64 plugins](https://github.com/FireworkSky/tML-Pocket-Renderers/releases) · [Launcher plugin protocol](https://github.com/FireworkSky/tML-Pocket-Launcher/blob/main/docs/renderer-plugin.md)
