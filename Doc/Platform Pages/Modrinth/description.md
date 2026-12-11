<p align="center">
  <a href="https://discord.gg/EV99bgAFqb"><img src="https://img.shields.io/badge/Discord-Join_Community-5865F2?style=for-the-badge&logo=discord&logoColor=white" alt="Join Discord"></a>
  <a href="https://modrinth.com/mod/fabric-api"><img src="https://img.shields.io/badge/Requires-Fabric_API-blue?style=for-the-badge&logo=fabric" alt="Requires Fabric API"></a>
  <a href="https://modrinth.com/mod/dasik-library"><img src="https://img.shields.io/badge/Requires-Dasik_Library-purple?style=for-the-badge" alt="Requires Dasik Library"></a>
  <img src="https://img.shields.io/badge/Language-Java_17_to_25-orange?style=for-the-badge&logo=java" alt="Java 17 to 25">
  <a href="https://rifaditya.github.io/DSRL/license.html"><img src="https://img.shields.io/badge/License-DSRL_v1.0-green?style=for-the-badge" alt="License DSRL v1.0"></a>
  <img src="https://img.shields.io/badge/Minecraft-1.20.1_to_26.3-brightgreen?style=for-the-badge" alt="Minecraft 1.20.1 to 26.3">
</p>

# Better Bats

> **"Transform passive cave bats into organized flocking fauna with roosting, guano crop growth, and cavern pest defense."**

In vanilla Minecraft, bats are purely ambient cave entities with chaotic random flight, no roost variety, and zero gameplay interaction.

**Better Bats** expands bat AI into an ecosystem mechanic. Bats organize into 3D Boids murmuration flocks, funnel together at dawn and dusk, perch upside down on dripstone, chains, and lanterns, enrich crops below with guano (or drop Bone Meal), dive-bomb silverfish and endermites, emit echolocation clicks in deep darkness, circle night lighting, and scatter from loud noises or feline predators.

Part of the **Vanilla Outsider Collection** — mods that refine vanilla gameplay mechanics.

> [!NOTE]
> **1 Jar 1 Version Policy & Dependencies:**
> - **1 Jar 1 Version Policy:** I build **1 dedicated JAR for each Minecraft version** (`1.20.1`, `1.21.1`, `1.21.11`, `26.1.2`, `26.2`, `26.3`). Download the exact build matching your Minecraft installation.
> - **Required Dependencies:** Requires **[Fabric API](https://modrinth.com/mod/fabric-api)** and **[Dasik Library](https://modrinth.com/mod/dasik-library)** (`>=1.1.0` on `1.20.1`/`1.21.x`, `>=1.8.2` on `26.2`/`26.3` live releases, `>=1.9.0` on newer builds).
> - **Server-Side Compatible:** Runs fully server-side (`vanilla` clients can connect without installing Better Bats).

---

## Features

### Boids Aerial Flocking & Twilight Funneling
- **3D Boids Steering:** Bats apply Alignment, Cohesion, and Separation forces (`BatFlightHelper`) weighted via GameRules (`bat_alignment`, `bat_cohesion`, `bat_separation`). Note that `bat_swarm_size` (default `5`) governs **spawn group cluster size** (`getMaxSpawnClusterSize()`), not a runtime flock cap.
- **Twilight Funneling:** At dusk (`12,000–14,000` ticks) and dawn (`22,000–24,000` ticks), alignment and cohesion scale up (`2.5x`) while separation tightens (`0.4x`), drawing groups into tighter streams around cave openings.
- **Altitude & Nocturnal Range:** Maintains comfortable flight zones at night (`5–20` blocks above ground, `30`-block altitude cap) and seeks shelter during daylight.

### Guano Crop Fertilization & Renewable Bone Meal
- **Roosting Accumulation:** Resting bats accumulate guano up to `bat_guano_threshold` (`12,000` ticks default).
- **Crop Enrichment (`1–19` Blocks Down):** On discharge, a roosting bat scans up to `19` blocks directly downward (`1 <= distance < 20`). When crops are detected below, it triggers a growth boost with green Happy Villager and falling mycelium particle cues.
- **Bone Meal Drop Option:** Enabling `better-bats:bat_drop_guano_item` drops physical **Bone Meal** item entities when resting bats trigger over non-farmland or mature crops.

### Pest Control: Silverfish & Endermite Defense
- **Dive-Bomb Interception (`8`-Block Scan):** When `bat_pest_control` is `true`, bats scan within an **8-block** radius (`inflate(8.0)`) for **Silverfish** and **Endermites** and dive-bomb them.
- **Genetics-Scaled Strike Damage (`10.0` to `40.0`):** `BatDiveBombGoal` multiplies the bat's `attack_damage` genetic trait (`1.0–4.0`) by `10.0f`, delivering `10.0`–`40.0` strike damage against underground pests.

### Cavern Echolocation & Night Phototaxis
- **Dark-Cavern Sonar:** In pitch darkness (`Sky Light 0`, `Block Light < 4`), flying bats emit periodic echolocation clicks alongside `SCULK_SOUL` particles.
- **Night Lantern Circling:** At night, bats investigate light sources brighter than block light `8`, banking in circular arcs for `10–30` seconds before resuming normal flight.

### Acoustic Panic & Predator Avoidance
- **Sound Disturbance (`16` Blocks):** Explosions, mining block destruction, and nearby sprinting steps within `16` blocks wake roosting bats into panic flight and reset guano timers.
- **Predator Fleeing (`10` Blocks):** Resting and flying bats avoid **Cats**, **Ocelots**, and **Phantoms** within `10` blocks.

### Roosting Anchors & Genetic Variation
- **Surface Perches (`BatRoostHelper`):** Roosts upside down on pointed dripstone, iron chains, hanging lanterns, fences, stone walls, leaves, slabs, and solid underside blocks.
- **Dasik Library Genetics:** Bats roll wingspan scale (`0.75x–1.30x`), flight speed (`-4%` to `+8%`), and attack damage traits (`1.0–4.0` before the `10x` pest multiplier).
- **Optional GUI:** Supports **ModMenu + YACL v3** in singleplayer (`8` main settings; `debug_mode` is controlled via `/bb debug` or `/gamerule`).

---

## Quick Reference Matrix

| Gameplay Aspect | Vanilla Minecraft | Better Bats |
| :--- | :--- | :--- |
| **Flight Steering** | Random solo drift | 3D Boids alignment/cohesion/separation + dawn/dusk funneling |
| **Spawn Group Size** | Fixed vanilla cap | Configurable via `bat_swarm_size` (`5` default) |
| **Roosting Surfaces** | Solid ceiling blocks | Dripstone, chains, lanterns, walls, fences, leaves, slabs |
| **Guano Crop Care** | None | Fertilizes crops `1–19` blocks below every `12,000` ticks |
| **Bone Meal Drops** | None | Optional `bat_drop_guano_item` drops over non-farmland/mature crops |
| **Pest Defense** | Ignores pests | Dive-bombs Silverfish & Endermites within `8` blocks (`10.0–40.0` dmg) |
| **Darkness & Lights** | Silent / ignores lamps | Echolocation clicks + `SCULK_SOUL`; circles night light `>8` |
| **Noise & Predators** | Direct bump only | `16`-block acoustic wake & `10`-block Cat/Ocelot/Phantom flee |

---

## In-Game Commands (`/betterbats`, `/bb`)

| Command | Permission | Description |
| :--- | :---: | :--- |
| `/betterbats help` | All Players | Displays command syntax and subcommands. |
| `/betterbats status` | All Players | Summarizes active Better Bats configuration and GameRules. |
| `/betterbats get <rule>` | All Players | Reads the live value of a Better Bats GameRule. |
| `/betterbats set <rule> <val>` | OP (Level 2) | Updates a GameRule live and syncs config defaults. |
| `/betterbats reset` | OP (Level 2) | Restores all Better Bats GameRules to defaults. |
| `/betterbats reload` | OP (Level 2) | Reloads `config/better-bats.json` into active rules. |
| `/betterbats debug on` / `off` | OP (Level 2) | Enables or disables AI debug diagnostic logging. |
| `/betterbats debug inspect` | OP (Level 2) | Inspects genetic scale, traits, and guano timer of the nearest bat. |
| `/betterbats debug spawn_swarm [count]` | OP (Level 2) | Spawns a test flock (`1–30`, default `5`). |

---

## Native GameRules & Configuration

> [!IMPORTANT]
> **Config vs. In-Game GameRules:** `config/better-bats.json` sets defaults for newly created worlds (and optional YACL ranges). In existing worlds, edit values live via **Edit Game Rules**, `/bb set`, or `/gamerule`.

| GameRule Name | Type | Default | Native Bounds (YACL Range) | Description |
| :--- | :---: | :---: | :--- | :--- |
| `better-bats:bat_swarm_size` | `Integer` | `5` | Unbounded (`0–50` YACL) | Maximum bat spawn cluster size. |
| `better-bats:bat_guano_threshold` | `Integer` | `12000` | `>= 1` (`100–72000` YACL) | Resting ticks before guano discharge (`12000` = `10` min). |
| `better-bats:bat_pest_control` | `Boolean` | `true` | `true` / `false` | Toggles dive-bomb hunting of Silverfish and Endermites. |
| `better-bats:bat_alignment` | `Integer` | `5` | `0–100` | Alignment steering weight with nearby bats. |
| `better-bats:bat_cohesion` | `Integer` | `5` | `0–100` | Cohesion pull toward nearby flockmates. |
| `better-bats:bat_separation` | `Integer` | `10` | `0–100` | Separation push preventing close crowding. |
| `better-bats:bat_spawn_weight` | `Integer` | `30` | `0–100` | Bat spawn weight in dark caves and night surfaces. |
| `better-bats:bat_drop_guano_item` | `Boolean` | `false` | `true` / `false` | Drops physical Bone Meal when no fertilizable crop sits below. |
| `better-bats:debug_mode` | `Boolean` | `false` | `true` / `false` | Enables AI diagnostic logging (resets `false` on restart). |

---

## Operational Playbook

1. **Greenhouse Fertilization:** Hang pointed dripstone, iron chains, or lanterns `1–19` blocks above crop rows in sheltered farms so roosting bats fertilize crops every ~`10` minutes.
2. **Renewable Bone Meal:** Enable `/bb set bat_drop_guano_item true` in a dark roost chamber above hoppers (`1–19` blocks below) to collect Bone Meal peacefully.
3. **Stronghold Pest Defense:** Leave `bat_pest_control` enabled underground so nearby bats intercept emerging Silverfish (`8`-block scan).
4. **Deter Roosts:** Place a **Cat** or **Ocelot** within `10` blocks of storage rooms to keep bats away.

---

## Recommended Sister Mods

- [**Agrarian Reform**](https://modrinth.com/mod/vanilla-outsider-agrarian-reform): Quick crop harvesting, extended hydration, and offline catch-up growth.
- [**True Sleep**](https://modrinth.com/mod/vanilla-outsider-true-sleep): Smooth time-warp sleep acceleration advancing crops and smelting overnight.
- [**Better Dogs**](https://modrinth.com/mod/vanilla-outsider-better-dogs): Canine personalities, guard patrols, genetics, and vehicle riding.

---

## Support & Credits

<p align="center">
  <a href="https://ko-fi.com/dasikigaijin/tip"><img src="https://img.shields.io/badge/Ko--fi-Support%20Me-FF5E5B?style=for-the-badge&logo=ko-fi&logoColor=white" alt="Ko-fi"></a>
  <a href="https://sociabuzz.com/dasikigaijin/tribe"><img src="https://img.shields.io/badge/SocioBuzz-Local_Support-7BB32E?style=for-the-badge" alt="SocioBuzz"></a>
  <a href="https://saweria.co/DasikIgaijinn"><img src="https://img.shields.io/badge/Saweria-Local_Support-FFA500?style=for-the-badge" alt="Saweria"></a>
</p>

> [!NOTE]
> **Indonesian Users:** SocioBuzz and Saweria support local payment methods (Gopay, OVO, Dana, etc.) if you want to support me without using PayPal or Ko-fi.

| Property | Information |
| :--- | :--- |
| **Creator / Author** | **Dasik** (Rifaditya) |
| **Community** | [Official Discord](https://discord.gg/EV99bgAFqb) |
| **Collection** | Vanilla Outsider Collection |
| **License** | [Dasik Source-on-Request License (DSRL v1.0)](https://rifaditya.github.io/DSRL/license.html) |
| **Documentation** | [Official Studio Docs](https://dasik-mc-studio.pages.dev/vo-better-bats/) |

> [!IMPORTANT]
> **Modpack Permissions & Distribution:**<br>
> You are welcome to include this mod in any modpack on active official platforms. However, the mod file must be downloaded directly through official distribution channels (**Modrinth** or **CurseForge**). Re-uploading, mirroring, or redistributing the original mod JAR to third-party mirror sites, scraper portals, or unauthorized launchers is prohibited.
> <br><br>
> **License & Fork Guidelines (DSRL v1.0):**<br>
> This project is licensed under [**DSRL v1.0**](https://rifaditya.github.io/DSRL/license.html). Substantial forks or community ports must credit Dasik (Rifaditya), remain under **DSRL v1.0**, and use a distinct name, ID, and icon.<br>
> **Zero-change 1:1 re-uploads or clone forks without meaningful functional changes are not permitted.**

---

<p align="center">
  <strong>Made for the Minecraft community</strong><br>
  <em>Part of the Vanilla Outsider Collection</em><br>
  <em>Last updated: December 9, 2026</em><br>
  <em>Description last updated: December 9, 2026</em>
</p>
