# Recovered source build

Run commands from the recovery workspace root, which contains `scripts/` and `project/`. The full build is `./project/gradlew -p project build` after SDK preparation; Windows uses `project\gradlew.bat -p project build`. It performs a fresh guarded source compile, the three documented ABI metadata repairs, strict original-member coverage, and deterministic packaging. `assemble` uses the same validation path. For compilation alone, use `python3 scripts/build_recovered.py --compile`.

Compilation invokes Java 8 `javac` directly with `-proc:none`, `-source 8`, and `-target 8`, using the prepared 64-entry Forge/Minecraft SRG classpath plus the separately retained vendor-only JAR and `annotations-13.0.jar`.

The input business JAR and original extracted business classes are never compiler inputs. Generated output defaults to `build-state/`: classes are in `build-state/source-build/classes`, reports in `build-state/analysis`, and the verified JAR in `build-state/artifacts/DreamMore-v2.4.jar`. `DREAMMORE_BUILD_DIR` can select another generated-output directory inside the workspace. The build does not launch the client or load application classes. ForgeGradle's default MCP Java/JAR, reobfuscation, and annotation-cache tasks are disabled because the guarded pipeline compiles runtime SRG names directly; successful validation and packaging remain required dependencies of both standard build tasks.

## Prepare the SDK

Install a Java 8 JDK, set `JAVA_HOME` to its installation, and use Python 3.10 or newer. The validated toolchain is Temurin 8u514. Then run:

```sh
python3 scripts/build_recovered.py --prepare-sdk
```

This uses the checked-in Gradle 4.9 wrapper, the pinned timestamped ForgeGradle artifact `2.3-20210802.170449-48` from the official Forge Maven, Forge `1.12.2-14.23.5.2768`, and MCP `snapshot_20171003`. The Gradle task runs `setupCiWorkspace`, `deobfMcSRG`, remaps the ForgeGradle MCP Forge JAR with the official `mcp-srg.srg` map, then writes both MCP and SRG classpaths. All 59 original runtime access-transformer rules are applied to the final full-SRG SDK. Two approved library JARs are added separately rather than counted twice in ForgeGradle's exported classpath. SDK preparation provenance is recorded under `build-state/sdk/` and `build-state/analysis/`.

Gradle/JDK distributions and caches are not bundled. The wrapper distribution URL remains the official Gradle distribution; version and artifact checksums are fixed in `build-support/sdk-lock.json`. Recovered sources use the SRG namespace. The original runtime resources are checked against `build-support/resource-manifest.json`; stale original FML caches and the original invalid main-class manifest entry are excluded by explicit package metadata.

The harness refuses an empty source tree, recognized failed-decompiler/pseudocode comments, explicit decompiler stub throws, an unexpected classpath, a non-Java-8 compiler, or a successful compiler run that emits no classes. Compiler output is captured in `build-state/source-build/javac.log`. Structural coverage is checked separately from compilation. The one genuine original `Backend.BACKEND_UNSUPPORTED` throw contract remains hash-pinned; a replacement error stub cannot satisfy that contract.
