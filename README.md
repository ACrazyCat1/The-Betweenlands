<p align="center">
  <a href="https://github.com/Angry-Pixel/The-Betweenlands"><img src="https://i.imgur.com/Q3JTGqu.png" alt="The Betweenlands"></a>
</p>

# The Betweenlands for Minecraft 1.21.1

This unofficial port brings [Angry Pixel’s The Betweenlands](https://github.com/Angry-Pixel/The-Betweenlands) to **Fabric, Forge and NeoForge**. The original mod takes players into a dark, swampy dimension where flooded ruins, unfamiliar creatures and strange weather shape the struggle to survive.

**The port is a work in progress.** The first survival milestone is to find a Druid Circle, collect four fragments, assemble the talisman and travel through a portal that still works after a restart. The [roadmap](ROADMAP.md) tracks each feature and its remaining checks. See the [development plan](PLAN.md) for the latest progress.

| Branch | Minecraft | Loaders |
| --- | --- | --- |
| [1.21.1-port](https://github.com/ACrazyCat1/The-Betweenlands/tree/1.21.1-port) | 1.21.1 | Fabric, Forge, NeoForge |
| [1.12-fixes](https://github.com/ACrazyCat1/The-Betweenlands/tree/1.12-fixes) | 1.12.2 | Forge |

## Build and play

Use JDK 21 and run the Gradle wrapper from the root of the port checkout. On Windows, use `gradlew.bat` in place of `./gradlew`.

```sh
./gradlew build
```

To launch a development client, choose the command for your loader.

| Loader | Client | Dedicated server |
| --- | --- | --- |
| Fabric | `./gradlew :fabric:runClient` | `./gradlew :fabric:runServer` |
| Forge | `./gradlew :forge:runClient` | `./gradlew :forge:runServer` |
| NeoForge | `./gradlew :neoforge:runClient` | `./gradlew :neoforge:runServer` |

For local installation, `./gradlew :releaseBuild` collects all three JARs in `build/release/`. Install only the JAR for your loader. Fabric also requires the Fabric API version listed in [gradle.properties](gradle.properties). Use a fresh test world while the port is under development.

## Report a problem or contribute

Report one problem at a time. Include the loader, version, steps to reproduce and any relevant logs with private information removed. Direct port reports to this fork.

Please target the `1.21.1-port` branch of this fork when opening a pull request.

## Credits and terms

The original mod and its assets are the work of the Angry Pixel modding group. The following terms are reproduced from the [original README](https://github.com/ACrazyCat1/The-Betweenlands/blob/1.12-fixes/README.md).

<p align="center"><b>TERMS AND CONDITIONS</b></p>

> 0. USED TERMS
> MOD - modification, plugin, a piece of software that interfaces with the Minecraft client to extend, add, change or remove original capabilities.
> MOJANG - Mojang AB
> OWNER - , Original author(s) of the MOD. Under the copyright terms accepted when purchasing Minecraft (http://www.minecraft.net/copyright.jsp) the OWNER has full rights over their MOD despite use of MOJANG code.
> USER - End user of the mod, person installing the mod.

> 1. LIABILITY
> THIS MOD IS PROVIDED 'AS IS' WITH NO WARRANTIES, IMPLIED OR OTHERWISE. THE OWNER OF THIS MOD TAKES NO RESPONSIBILITY FOR ANY DAMAGES INCURRED FROM THE USE OF THIS MOD. THIS MOD ALTERS FUNDAMENTAL PARTS OF THE MINECRAFT GAME, PARTS OF MINECRAFT MAY NOT WORK WITH THIS MOD INSTALLED. ALL DAMAGES CAUSED FROM THE USE OR MISUSE OF THIS MOD FALL ON THE USER.

> 2. USE
> Use of this MOD to be installed, manually or automatically, is given to the USER without restriction.

> 3. REDISTRIBUTION
> This MOD may only be distributed where uploaded, mirrored, or otherwise linked to by the OWNER solely with the exception of CurseForge modpacks. All other mirrors of this mod must have advance written permission from the OWNER under the joint agreement of the Angry Pixel modding group. ANY attempts to make money off of this MOD (selling, selling modified versions, adfly, sharecash, etc.) are STRICTLY FORBIDDEN, and the OWNER may claim damages or take other action to rectify the situation. In any cases, full credit to the Angry Pixel modding group must be given.

> 4. DERIVATIVE WORKS/MODIFICATION
> This mod is provided freely and may be decompiled and modified for private use, either with a decompiler or a bytecode editor. Public distribution of modified versions of this MOD require advance written permission of the OWNER and may be subject to certain terms. Use of small sections of code is allowed as long as the result is transformation. The code may also be viewed and learned from for educational purposes.
