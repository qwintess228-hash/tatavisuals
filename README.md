# Tata Visuals 1.21.4

A client-side Fabric visual mod for Minecraft 1.21.4.

## Build

Requirements: JDK 21. The project uses the Gradle wrapper-free GitHub Actions workflow with `gradle/actions/setup-gradle@v4`.

```bash
gradle build
```

The output JAR is placed in `build/libs/`.

## Controls

- `Right Shift` — open ClickGUI
- `ESC` — close ClickGUI
- `Left Alt` — FreeLook
- `C` — Zoom
- Right click a module card — expand settings

## Features

- Visuals: FullBright, JumpCircles, TargetESP, HitBubble, KillEffect, Trails, CustomHand, HitColor
- World: CustomSky with HSV color picker, TimeChanger
- HUD: Watermark, ArmorHUD, Keystrokes
- Utilities: FreeLook, Zoom, ShulkerPreview

## GitHub Actions

Push the contents of the archive to a GitHub repository. The workflow at `.github/workflows/build.yml` builds with JDK 21 and uploads the remapped JAR as the `TataVisuals-1.21.4` artifact.
