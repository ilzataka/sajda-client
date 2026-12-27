# Sajda Client — Fabric 1.21.11

A client-side visual/HUD starter project with a Modern Dark ClickGUI.

## Included in this starter

- Right Shift opens the ClickGUI.
- Modern dark panel with purple accent.
- HUD overlay: FPS, XYZ coordinates, armor value, crosshair target name.
- Toggles for HUD modules and a custom crosshair.
- Fabric client-only entrypoint; no server-side installation required.

## Deliberate scope

This is a fair-play visual/QoL client starter. It does not include KillAura, automatic bridging, through-wall player/bed ESP, packet manipulation, or breaking blocks/ beds through obstructions. `Visible Entity Tags` and `Hit Particles` are reserved UI toggles in this starter and are not yet wired to rendering effects.

## Requirements

- Minecraft Java 1.21.11
- JDK 21
- Fabric Loader 0.18.1 or newer in the 0.18.x line
- Fabric API 0.141.4+1.21.11
- Gradle (the project uses Fabric Loom 1.14-SNAPSHOT)

## Build on Windows

1. Install JDK 21 and make sure `java -version` reports 21.
2. Install Gradle, or generate a wrapper in this folder with `gradle wrapper`.
3. Open PowerShell in this folder and run:

   ```powershell
   gradle build
   ```

4. The remapped mod JAR will be in `build\libs\`.
5. Put the JAR in `.minecraft\mods` alongside Fabric API, then launch the Fabric 1.21.11 profile.

## Build on Linux/macOS

```bash
gradle build
```

The output is in `build/libs/`.

## Controls

- `Right Shift`: open/close Sajda ClickGUI

## Notes

This source project is a starter implementation and has not been compiled in this environment. If Gradle reports a plugin/dependency version mismatch, check the official Fabric 1.21.11 setup guide and update the versions in `gradle.properties`.

Official setup: https://docs.fabricmc.net/versions/1.21.11/develop/getting-started/setting-up
