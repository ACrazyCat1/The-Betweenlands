# Repository Guidelines

## Workspace Boundaries

- Treat `./The-Betweenlands/` (Minecraft 1.12.2 Forge) as read-only. Inspect it with targeted searches and file reads. Keep builds, generated files, formatting, and Git changes out of this tree.
- Put all Minecraft 1.21.1 code, resources, tools, tests, and build output in `./The-Betweenlands-modern/`. Run project commands there using its own wrapper. Keep this guide, [ROADMAP.md](ROADMAP.md), [PLAN.md](PLAN.md), and [BLOCKS_TODO.md](BLOCKS_TODO.md) at the workspace root.

## Local Git Workflow

Make small, focused local commits often. Commit each coherent change after its relevant checks and use a descriptive message. Keep the port's repository and history local. Do not add a remote, push to GitHub or another host, or publish the repository.

## Modern Build

Open `The-Betweenlands-modern/` as a Gradle project in IntelliJ IDEA. Select **Play Betweenlands (Forge)**, **Play Betweenlands (NeoForge)**, or **Play Betweenlands (Fabric)** in the Run dropdown and press ▶.

Fabric requires the matching Fabric API version from `gradle.properties`. Forge development runs load the mod classes and processed resources from the same output directory so Forge can discover them together.

Use JDK 21 and run these commands from `The-Betweenlands-modern/`.

- `./gradlew --version` checks the wrapper and JVM.
- `./gradlew build` builds all three loader JARs. Each module writes its JAR to `build/libs/`.
- Select **Build Betweenlands Release** and press ▶ in IntelliJ, or run `./gradlew :releaseBuild`. The task refreshes `build/release/` with the Fabric, Forge and NeoForge distribution JARs. Keep other files outside this directory.
- `./gradlew :forge:runClient`, `./gradlew :neoforge:runClient`, and `./gradlew :fabric:runClient` launch the development clients.
- `./gradlew :forge:runServer`, `./gradlew :neoforge:runServer`, and `./gradlew :fabric:runServer` launch the development dedicated servers.

See the current handoff in [PLAN.md](PLAN.md) for build and launch verification status.

To inspect the registered Betweenlands blockstates, cycle **World Type** on the **World** tab of **Create New World** and select **Betweenlands Debug**. The display starts at (1, 70, 1). On a dedicated server, set `level-type=thebetweenlands:debug` in `server.properties` before creating the world.

## Shared Sources

Put shared Java code in `The-Betweenlands-modern/common/src/main/java/` and shared assets and data in `The-Betweenlands-modern/common/src/main/resources/`. Each loader compiles and packages these directories with its own sources. Keep loader entry points and metadata under the corresponding `forge/`, `neoforge/`, or `fabric/` module.

Preview the legacy language conversion from `The-Betweenlands-modern/`. The converter still maps only one block translation key. Compare the preview with the shared language JSON before applying any changes so modern identifiers survive.

```sh
python3 tools/convert_lang.py ../The-Betweenlands/src/main/resources/assets/thebetweenlands/lang build/converted-lang
```

Convert legacy block and item model JSON from `The-Betweenlands-modern/`. The command below writes to a preview directory. Use the shared resource models directory as the destination to apply the conversions. Append `--check` to report pending changes without writing files.

```sh
python3 tools/convert_models.py ../The-Betweenlands/src/main/resources/assets/thebetweenlands/models build/converted-models
```

The converter reports legacy loader assets that need a manual port and item models that require a registered renderer. For in-place block model path updates, use `python3 tools/convert_block_models.py common/src/main/resources/assets/thebetweenlands/models`.

Preview legacy blockstate conversions from `The-Betweenlands-modern/` with:

```sh
python3 tools/convert_blockstates.py ../The-Betweenlands/src/main/resources/assets/thebetweenlands/blockstates build/converted-blockstates
```

The destination is the namespace root for both `blockstates/` and generated `models/`. Append `--check` to report pending writes. Review manual-port messages and inventory variants separately when integrating the preview.

## Parity Rules

Preserve original gameplay, code and structure wherever practical. Keep values, timing, randomness, progression, interactions, AI priorities, targeting, phase transitions, attacks, structure placement rules and layouts. Reuse the supplied assets exactly. Adapt resource formats and paths only as required by the target version.

Use modern vanilla mechanics when they replace a legacy workaround while preserving its behavior. For example, use waterlogging for dry and submerged forms of the same block. Preserve the contained fluid and any distinct underwater behavior. Keep IDs by default, document intentional mappings to block states and protect existing saves. A legacy ID represented by a modern state needs no duplicate registration solely for parity.

Terrain generation may adapt to modern worldgen while retaining the original atmosphere, scale, biome character, and cave profiles. This exception excludes structure placement. Record unresolved discrepancies in the plan and seek direction before accepting other gameplay changes.

## One Feature per Session

1. At the start of every session, read [ROADMAP.md](ROADMAP.md) for feature parity and remaining work, then read the current handoff and relevant milestone in `PLAN.md`. For block work, also read [BLOCKS_TODO.md](BLOCKS_TODO.md) for registration status, port progress, and remaining parity checks. Follow the user's requested scope. Use `rg` to trace only the relevant legacy registrations, implementations, callers, and resources.
2. Keep changes focused and readable. Mirror familiar package names where practical, isolate client code, and follow local formatting. Use descriptive Java names and lowercase snake case for resource paths. Avoid unrelated refactors.
3. Verify the feature against the original. Start with source and diff review. Run tests, builds, or game launches only when the user asks or when they answer a specific correctness question that review cannot resolve. Choose the smallest check that answers it, and rerun it only after a relevant change or an inconclusive result. Report any unverified behavior.
4. Whenever a feature is ported or verified, add or update its row in [ROADMAP.md](ROADMAP.md). Record implementation status, remaining gaps and checks, and link verification evidence in [PLAN.md](PLAN.md). Mark a feature verified only when its listed checks pass on all applicable loaders and play modes.
5. Replace the handoff in [PLAN.md](PLAN.md) with the result, evidence, gaps, and next small task. Update milestone status as appropriate. Keep durable decisions and verified commands in this guide. Keep logs, source dumps, and session history out of these files.
