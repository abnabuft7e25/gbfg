# Black Hole Remote — Fabric 26.3 starter project

This is a **starter source project**, not a finished playable mod and not a compiled JAR.
It is configured for Minecraft 26.3, Fabric Loader 0.19.5, Fabric API 0.161.0+26.3,
Fabric Loom 1.17.21, Gradle 9.6.0, and Java 25.

## Intended gameplay

- Singleplayer / client-only cosmetic effect.
- A handheld remote selects a point in the world.
- A stylized 3D black-hole effect appears overhead, with a glowing accretion ring,
  particle distortion, smoke, a flash, and camera shake.
- No block destruction and no damage to entities.

## Build

1. Install a JDK 25 distribution and Gradle 9.6.0.
2. Open this folder in IntelliJ IDEA or run `gradle build` from this folder.
3. The resulting mod JAR will be under `build/libs/` if the project compiles.
4. Put the JAR in the `mods` folder of a Minecraft 26.3 Fabric instance.

The current source only registers the client entry point and prints a load message. The
remote item, targeting, shader pipeline, particles, and camera effects still need to be
implemented and tested against the 26.3 client API. This package is provided as a clean,
version-pinned starting point rather than pretending those effects are already finished.
