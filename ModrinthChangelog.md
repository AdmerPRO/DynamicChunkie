## Minecraft 26.4 port

- Updated the master build to Minecraft 26.4, Fabric API 0.169.4+26.4, Sodium 0.9.4 and Mod Menu 22.0.0-rc.1.
- Adapted screen, HUD and loading-screen extraction to the 26.4 API.
- Kept the mod version at 0.2.0; the previous Minecraft target remains on branch `26.3`.

# Changelog

## DynamicChunkie v0.2.0

- Updated the mod version to 0.2.0 across all 16 Fabric builds. Choose the file for your exact Minecraft version: 1.21.1–1.21.11, 26.1, 26.1.1, 26.1.2, 26.2 or 26.3.
- Existing 0.1.0 configurations carry over. Gameplay features and defaults are unchanged in this release.

## DynamicChunkie v0.1.0 — First release

The first release of DynamicChunkie introduces the client-side dynamic Render Distance system and its initial supported Minecraft ports.

### Features

- Analyzes nearby space with multi-directional raycasts, including horizontal, vertical and diagonal directions.
- Uses chunk-grid DDA to check only loaded chunks crossed by each ray; unloaded chunks are not loaded by the analysis.
- Estimates openness from ray distances, clear rays, horizontal and vertical visibility, view direction, sky access and altitude.
- Uses optional velocity and look-direction prediction during fast Elytra flight.
- Provides configurable environment targets, minimum/maximum distance, score smoothing, hysteresis and a dead zone.
- Limits normal increases to up to 2 chunks per second. After teleporting or changing dimensions, starts at the minimum and increases by 1 chunk per second; recent combat bypasses gradual recovery.
- Adapts analysis frequency to stationary, walking and Elytra movement, with a bounded cache invalidated by world changes.
- Adapts its distance ceiling to sustained frame-time and render-thread CPU pressure, and uses GPU timing when available.
- Reuses nearby vanilla or supported Sodium render geometry across distance changes.
- Adds optional entity occlusion culling with safeguards for players, glowing entities and transparent blocks.
- Adds a translucent loading progress bar and allows movement and block interaction during resource reloads when the world is ready.
- Adds an optional Mod Menu configuration screen and debug HUD.
- Preserves the original Render Distance and restores it when the mod is disabled.
- Keeps Simulation Distance and server simulation unchanged.

### Supported Minecraft versions

26.3, 26.2, 26.1.2, 26.1.1, 26.1, and 1.21.1 through 1.21.11. Use the build for the exact Minecraft version.
### Adaptive visuals on all supported Minecraft versions

- Conservative 16×16×16 Terrain Section Culling for vanilla and the supported Sodium build,
  with bounded work, block/chunk invalidation and command-cache restoration.
- Separate adaptive mob, player, item, armor stand and block-entity distance controls.
- Per-type nearest-first entity limits and category navigation, with optional name/glow protection.
- Per-type cosmetic particle budgets, importance controls and adaptive cloud quality.
- A profiler with frame-time history, CPU/GPU timing, render-input counts and cache accounting.
- Directional room/passage/drop/summit classification, verified cave-exit prediction,
  and faster downward RD response when flying toward a known obstacle.

Version 0.1.0 includes these controls on 1.21.1–1.21.11, 26.1, 26.1.1, 26.1.2, 26.2 and 26.3.

- Experimental hot/soft section working set: 26-neighbour diagonal warm buffer,
  conservative camera filtering and bounded cold rebuild deferral. Native meshes
  stay cached; this feature does not evict geometry or promise RAM/VRAM savings.
- Automated hot/soft OFF/ON benchmarks on 1.21.5–1.21.11 and 26.x for vanilla and supported Sodium, with
  frame-time JSON/CSV reports, repeat ordering and a Python comparison script.
