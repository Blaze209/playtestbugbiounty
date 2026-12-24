# PlayStation PSX Android APK - Full Extraction & Decompilation

**Package**: `com.scee.psxandroid`
**APK**: `PlayStation/base.apk` (83.15 MB / 79.30 MB compressed)
**Source**: extracted from a physical Android device (OnePlus CPH2841) via `adb pull`

## Structure

- `PlayStation/base.apk` - the original, untouched APK file (binary)
- `PlayStation/sources/` - decompiled Java source code (jadx), 11,809 files
- `PlayStation/resources/` - decompiled Android resources (jadx): AndroidManifest.xml, res/, assets/, META-INF/

## How to re-install the APK

```bash
adb install PlayStation/base.apk
```

## How the sources were produced

```bash
jadx -d PlayStation_decompiled PlayStation/base.apk
```

Decompilation finished with 673 minor errors (normal for obfuscated code); 10,618/10,618 classes were processed.

## Notable packages in decompiled sources

- `com.playstation.android*` - PlayStation app core
- `com.sce.*` - Sony Computer Entertainment modules
- OkHttp / Okio / WebSocket (p-refactored) - networking stack
- Kotlin coroutines, AndroidX, and other standard libraries (obfuscated)

## Purpose

Personal backup and analysis of an app legitimately installed on my own device.
