# 🦇 Better Bats — MC 1.21.11 Changelog

## [1.0.4+1.21.11] - 2026-12-11
### Fixed
- **Server-Side Pest Strike Safety (`BL-BB-013`)**: Replaced deprecated `LivingEntity.hurt(...)` call in `BatDiveBombGoal` with `ServerLevel`-guarded `LivingEntity.hurtServer(...)`.

### Added
- **Config Reload & Validation Tests (`BL-BB-013`)**: Added `@TempDir` reload tests (`BetterBatsConfig.load(tempDir)` singleton update and `batGuanoThreshold` clamping to `1`) plus static source-order verification for `BetterBatsCommand.executeReload`.

## [1.0.3+1.21.11] - 2026-12-11
### Fixed
- **Knot Security & Startup Safety (`BL-BB-012`)**: Purged obsolete dead `ModVersionGuard` reflection utility (`Class.forName`) to harden Knot runtime classloading hygiene.
- **Mixin RefMap Packaging**: Bundled static `better-bats-refmap.json` in `src/main/resources` for Fabric Loom `1.15-SNAPSHOT` compatibility.

### Added
- **Pillar 5 Sidedness Contract**: Added `BetterBatsSidednessContractTest` enforcing `@Environment(EnvType.CLIENT)` isolation, common source/bytecode safety, headerless sources, and Mixin RefMap presence.

## [1.0.2+1.21.11] - 2026-11-21
### Fixed
- **Server Startup Lifecycle Safety ([BL-BB-010])**: Migrated transient debug mode reset from `SERVER_STARTING` to `SERVER_STARTED` with an explicit `server.overworld()` null-check, resolving a `NullPointerException` during server tick initialization and world loading.

## [1.0.1+1.21.11] - 2026-10-12
### Fixed
- **Knot ClassLoader Runtime Safety**: Purged string-based class reflection check during mod initialization to prevent runtime classloading failures in production environments.

## [1.0.0+1.21.11] — 2026-10-01
### Added
- **MC 1.21.11 Multi-Era Port**: First release of Better Bats for Minecraft 1.21.11.
- **Bat Murmuration & BOIDs Flocking**: Bats coordinate flight dynamics using flocking vectors (Alignment, Cohesion, Separation).
- **Cave Guano & Natural Crop Fertilization**: Resting bats drop guano and fertilize farmland crops over time.
- **Phototaxis AI**: Bats seek light sources at night and return to dark cave roosts during daylight.
- **Pest Control Behavior**: Bats actively hunt silverfish and endermites in subterranean caves.
- **Dynamic GameRules & Brigadier Command Suite**: Full control via `/betterbats` and `/bb` command suite.
- **Genetics & Trait Variation**: Variable wingspan scale, flight velocity, and attack attributes powered by DasikLibrary.
