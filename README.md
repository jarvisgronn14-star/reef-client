# Reef Client (Fabric, Minecraft 1.21.11)

An ocean-themed client mod with Lunar-style modules.

## Modules
| Module | What it does |
|---|---|
| FPS | Frames per second |
| CPS | Left / right clicks per second |
| Depth / Coordinates | XYZ, with Y shown as "Depth" |
| Biome | Current biome (handy for ocean hunting) |
| Ping | Latency to the server |
| Tide Clock | Real-world time |
| Catch Counter | Fish reeled in while holding a rod |
| Keystrokes | WASD / mouse / space overlay |
| Armor Status | Armor with durability bars |
| Auto Sprint | Sprints while you move forward |
| Zoom | Hold C to zoom |

Press **Right Shift** to open the menu. Click a module to toggle it, drag the
HUD panels to move them. Settings save to `config/reefclient.json`.
Both keys can be rebound in Options > Controls > Key Binds > Reef Client.

## Building
1. Install JDK 21.
2. Easiest: generate a fresh Fabric template at https://fabricmc.net/develop
   (Minecraft 1.21.11, Yarn mappings), then copy this project's `src/` folder
   over the template's `src/`. That also gives you the Gradle wrapper.
   Or in this folder run `gradle wrapper` (needs Gradle installed) first.
3. `./gradlew build` -> jar appears in `build/libs/reefclient-1.0.0.jar`.
4. Drop the jar plus Fabric API into your `.minecraft/mods` folder
   (Fabric Loader 0.18+).

If the versions in `gradle.properties` are rejected, copy the current ones
from the fabricmc.net/develop page.

## Building in the cloud (no install needed)
Upload this whole folder (including the hidden `.github` folder) to a GitHub
repository. Open the **Actions** tab, pick **Build Reef Client**, and download
the `reef-client-mod` artifact. It contains the mod jar and Fabric API.
