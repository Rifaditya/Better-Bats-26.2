# 🦇 Better Bats — MC 1.20.1 Changelog

## [1.0.2+1.20.1] - 2026-12-11
### Fixed
- **Config Reload Disk Sync (`BL-BB-013`)**: `/betterbats reload` now reloads `better-bats.json` from disk via `BetterBatsConfig.load(...)` before applying values to world GameRules.

## [1.0.1+1.20.1] - 2026-10-12
### Fixed
- **Knot ClassLoader Reflection Safety**: Purged unremapped runtime reflection call (`Class.forName`) in `BetterBatsFabric.onInitialize()`, eliminating potential `ClassNotFoundException` under production Fabric Knot ClassLoader environments.
- **Runtime Stability**: Standardized initialization lifecycle and multi-era dependency gating for MC 1.20.1.

## [1.0.0+1.20.1] — 2026-10-01
### Added
- **MC 1.20.1 Multi-Era Port**: First release of Better Bats for Minecraft 1.20.1.
- **Bat Murmuration & BOIDs Flocking**: Bats coordinate flight dynamics using flocking vectors (Alignment, Cohesion, Separation).
- **Cave Guano & Natural Crop Fertilization**: Resting bats drop guano and fertilize farmland crops over time.
- **Phototaxis AI**: Bats seek light sources at night and return to dark cave roosts during daylight.
- **Pest Control Behavior**: Bats actively hunt silverfish and endermites in subterranean caves.
- **Dynamic GameRules & Brigadier Command Suite**: Full control via `/betterbats` and `/bb` command suite.
- **Genetics & Trait Variation**: Variable wingspan scale, flight velocity, and attack attributes powered by DasikLibrary.
