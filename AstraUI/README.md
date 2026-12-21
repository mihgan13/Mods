# AstraUI

Client-side Fabric mod for Minecraft 26.2. Package: `com.astra.ui`.

## Requirements

- Minecraft 26.2
- Java Development Kit 25
- Fabric Loader 0.19.5 or newer
- Fabric API 0.161.2+26.2
- Gradle 9.5.1

## Build

From this directory, run:

```bash
gradle build
```

The mod JAR will be in `build/libs/`.

> The repository includes a GitHub Actions workflow. Push to `main`/`master`, open a pull request, or run it manually from the Actions tab to build with Java 25 and Gradle 9.5.1. The JAR is uploaded as a workflow artifact. For a local build, install Gradle 9.5.1 and run the command above.

## In game

Press **Right Shift** to open the AstraUI panel.

Configuration is stored at `.minecraft/config/astraui/config.json`.

## Current implementation

- Fabric client entrypoint and menu keybind
- Dark AstraUI settings panel with section navigation
- Persisted UI scale and opacity settings
- HUD element visibility toggles
- JSON configuration foundation

The HUD canvas, draggable widgets, crosshair renderer, chat styling, inventory/container rendering and profile import/export are planned next milestones.
