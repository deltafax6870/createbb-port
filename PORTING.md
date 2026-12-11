# Minecraft 26.1.2 compatibility port

Unofficial port of Create: Broken Bad by jetpacker06. Original source and license details are retained in UPSTREAM.md, LICENSE.md and licenses/.

## Build inputs

Use Java 25 and the bundled Gradle wrapper. Set JAVA21_HOME to an installed Java 21 runtime for the asset helper. Supply a matching Create Adapted JAR with `-PcreateAdaptedJar=<create-adapted.jar>` and its matching Registrate, Catnip, Flywheel and Ponder dependency JARs in the ignored `.local/dependencies` directory.

The target is Minecraft 26.1.2 with NeoForge 26.1.2.122. The build does not bundle Create or these dependencies. Development clients using the external-assets Create distribution also require its original Create resource input in `config/create-adapted/external-assets` within that isolated instance.

## Compatibility changes

- Current item, block, tooltip, consumption and crafting-remainder APIs.
- Modern inventory item definitions for all 37 supplied models.
- Current recipe ingredient formats, fluid quantities, result counts and processing durations.
- Data-driven villager trades assigned to the corresponding profession and level pools.
- Original advancement triggers and creator attribution retained.

## Verification

A disposable dedicated server reaches startup and reopens its saved world. Runtime registry checks confirm all 45 mod recipes and six loot tables load. Runtime checks also pass for processing quantities, catalyst return, heating requirements, processing duration and all three trade-pool assignments. The isolated client completes its resource reload without mod-specific missing-model, texture or subtitle warnings. Create Adapted still emits its own OnlyIn warnings, and the local system lacks the optional narrator library; neither prevented startup. Full multiplayer gameplay remains unverified. This is an experimental port; it is not deployed to a production server.

Run the isolated verification server with `./gradlew runServer -PportSmoke -PcreateAdaptedJar=<create-adapted.jar>`. The opt-in verification mod is a separate source set and is excluded from the distributed JAR.
