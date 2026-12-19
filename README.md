# DynamicChunkie — Minecraft 1.21.10

**Minecraft 1.21.10**, Java 21, Fabric Loader 0.20.1+, Fabric API **0.138.4+1.21.10**.
Author: **AdmerPRO**. Version: **0.2.1**. License: **GPL-3.0-only**.
This artifact targets 1.21.10 specifically. [Branch matrix](PORTS.md).

## Install and build

Build: ./gradlew build (Windows: gradlew.bat build).
Install build/libs/dynamicchunkie-mc1.21.10-0.2.1.jar and Fabric API in mods.
Do not install the sources JAR.

Optional Sodium: **mc1.21.10-0.7.3-fabric**. Optional Mod Menu: **16.0.1**.
Neither is bundled. No Cloth Config dependency.
Development client: ./gradlew runClient, or add -PwithSodium.


## Settings

Open Mods → DynamicChunkie → Configure in Mod Menu. Pages cover general options,
cave/terrain profiles, timing and entity culling. Save validates and applies edits;
Cancel discards them; Defaults resets the draft until saved.

Without Mod Menu, edit config/dynamicchunkie.json offline.
[Example configuration](config/dynamicchunkie.example.json).
Commands: /dynamicchunkie toggle and /dynamicchunkie debug.

Defaults: min RD 2, max RD 32; tunnel 2, small cave 4, large cave 10,
covered open area 12, surface/mountain/high altitude 16. Analysis 750 ms,
target stability 1500 ms, dead zone 1 chunk, minimum transition interval 1000 ms.
The distance changes one chunk per step in either direction. Environment rays pass through leaves. Teleport recovery is opt-in.
Saved custom values remain unchanged; choose Defaults to adopt these defaults.
Internal restoration fields are not exposed in the settings screen.

Entity culling defaults on: 16 entities per tick and a 64-block check radius.
Budget validates to 1–64; distance to 8–96 blocks.

## Algorithm and renderer integration

26 eye-position rays sample horizontal, vertical and diagonal directions up to 32 blocks.
Openness combines mean ray distance (40%), horizontal clearance (30%), vertical clearance
(10%), clear-ray fraction (10%) and sky visibility (10%). Altitude/Elytra bonuses require
open geometry. Score smoothing, stability and hysteresis limit entrance oscillation.
Configurable profile interpolation and environment ceilings produce the bounded target.
Unknown chunks are conservative and never requested for analysis.

The mod changes the native Options.renderDistance option and sends normal client settings.
It preserves the original value before dynamic changes and restores it on disable,
disconnect/shutdown, including pending crash recovery when the mod remains installed.
Manual changes in video settings become the new restore point.

Focused vanilla renderer mixins reserve section capacity and intercept only the
distance-triggered full reset. Nearby section objects and mesh buffers remain alive.
Sodium has a separate version-specific path updating its existing manager and graph.
Normal block updates and genuine F3+A/resource reloads still rebuild.
Other Sodium versions suspend automatic RD rather than repeatedly resetting the renderer.

Entity culling is budgeted client-tick work. A center ray plus eight rays to an expanded
bounding box must all hit loaded opaque full blocks in two samples before rendering
is skipped. Glass, partial blocks, unknown chunks, motion and stale samples stay visible.
Players, named/glowing entities, mounted entities, large models and objects within
8 blocks are exempt. Only living entities and dropped items are targeted.
An installed EntityCulling mod disables this culler to avoid overlapping control.
Rendering only reads cached decisions. Simulation Distance, AI, entity ticks,
networking and server simulation are unchanged.

## Validation

20 unit tests cover scoring, bounds, draft isolation, target stability and voxel traversal.
Build/unit tests run on Linux and Windows in GitHub Actions.
Manual client workflow is also available. Local client check:
./gradlew runClientGameTest -PwithSodium

The client regression covers RD/mesh preservation, block updates, genuine reloads,
Mod Menu saves, abrupt RD changes, and stone/glass/glowing entity visibility.
See PORTS.md for completed local world runs.

Manual checks: compare tunnel/cave at the same Y, surface/high terrain and an enclosed
high room. Test Elytra in open/enclosed space. Watch a mob behind stone/glass and while
glowing. Break/place blocks, teleport and switch dimensions. Toggle the mod and verify
restoration. Confirm Simulation Distance is unchanged. Test other model/renderer mods.

## Limits

Local samples cannot measure entire horizons or all small apertures. Entity occlusion
is approximate; disable it for inaccurate modded bounds. Retained geometry costs memory.
New terrain/downloads/mesh builds may stutter. Genuine renderer reloads clear the cache.
The terrain filter uses the existing renderer. Apply configuration changes through Mod Menu or restart the client after editing the file. Shader compatibility depends on the renderer.

Copyright (C) 2026 AdmerPRO. See [LICENSE](LICENSE).

See [adaptive controls and transparent loading](docs/adaptive-controls.md).


## Adaptive visuals and diagnostics

Mod Menu contains pages for entity distances, grouped per-type limits, particles,
clouds, terrain sections and the work budget. The client samples loaded geometry and
uses directional sky openings and movement to distinguish tunnels, chambers and
summits. A shared deadline spreads ray tests across ticks. CPU timing and frame-time
percentiles regulate growth after sustained pressure.

The optional terrain filter tests section bounds against confirmed solid sections.
Hot sections contribute a one-section halo on every side, including diagonals.
Already-built cold sections can defer nonurgent mesh work. Visible and urgent
changes take priority. Sodium integration uses the version pinned above. Cold opaque
geometry retirement is opt-in and uses the renderer's allocation lifecycle.

Enable the profiler overlay to view frame-time history. Enable diagnostics and run
`/dynamicchunkie diagnostics export` to save a sampled snapshot under the game's
`tmp/dynamicchunkie/` directory.


## Reproducible benchmarks

Run `./gradlew runClientGameTest -Pbenchmark` for the hot/soft comparison.
Use `-Pbenchmark=workloads` for entity farms and particles or `-Pbenchmark=travel`
for travel scenes. Add `-PwithSodium` to exercise the pinned Sodium renderer.
Results appear under `build/benchmarks/`. Run GPU benchmarks one client at a time.

Run `./gradlew dependencyInventory secureLauncherMetadata` to generate the resolved dependency list and patched base launcher metadata in `tmp/`. The installed launcher manages its own libraries.
