# Changelog

All notable changes to this project will be documented in this file.

## [1.1.50+26.3]

### Fixed
- **Reload Command Order (`BL-BB-013`)**: Fixed `/betterbats reload` in `BetterBatsCommand` so `BetterBatsConfig.load(...)` runs before `BetterBatsConfig.get()`, ensuring disk edits apply immediately on reload.
- **26.3 `hurtServer` API**: Updated `BatDiveBombGoal` to call `LivingEntity.hurtServer(ServerLevel, DamageSource, float)` instead of the deprecated `hurt(...)` method.

### Added
- **Config Reload & Threshold Tests**: Added `@TempDir` JUnit tests in `BetterBatsConfigTest` verifying `BetterBatsConfig.load()` singleton updates, `batGuanoThreshold` clamping to `1`, and `executeReload` source order.

## [1.1.49+26.3]

### Fixed
- **Knot Security & Startup Safety (`BL-BB-012`)**: Purged obsolete `ModVersionGuard` and its startup reflection check from `BetterBatsFabric` while keeping the `dasik-library` presence check intact.
- **Mixin RefMap Packaging**: Bundled static `better-bats-refmap.json` in `src/main/resources` for Fabric Loom `1.15-SNAPSHOT` compatibility.
- **Local Archive Routing**: Fixed `localArchiveDir` in `build.gradle` to copy release JARs into `Better Bats/Archive Jar of all versions/MC 26.3`.

### Added
- **Pillar 5 Sidedness Contract**: Added `BetterBatsSidednessContractTest` covering `@Environment(EnvType.CLIENT)` isolation, common source/bytecode safety, headerless sources, and Mixin RefMap presence.

## [1.1.48+26.3]

### Fixed
- **Mixin Descriptor Fix**: Corrected `NaturalSpawnerMixin` injection target descriptor for Minecraft 26.3's updated `NaturalSpawner.mobsAt` method signature, resolving startup world generation crashes.

## [1.1.47+26.3] (Broken)

### Added
- **Minecraft 26.3 Compatibility**: Scaffolding and calibration for Minecraft 26.3 (`26.3-snapshot-6` / `26.3-rc-2`), Fabric Loader `0.19.3`, and Fabric API `0.156.1+26.3`.
- **Dependency Alignment**: Compiled against DasikLibrary 1.8.39 with Java 25 toolchain.
