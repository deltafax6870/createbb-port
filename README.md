# Create: Broken Bad — 1.21.1 port workspace

[**Optimization report, benchmark data, and plots**](optimization.md) · [Reproduction and contribution guide](CONTRIBUTING.md)

Source rebuild and compatibility work on [Create: Broken Bad](https://github.com/CreateBrokenBadDev/Create-Broken-Bad) by jetpacker06 and contributors.
See [LICENSE.md](LICENSE.md) and [CREDITS.txt](CREDITS.txt) for original creator and asset attribution.

The supplied 4.1.0 jar already targets NeoForge/Minecraft 1.21.1. This repository starts from the matching upstream `1.21.1` source branch.
The supplied jar is decompiled locally for comparison only. Java 21 is required for the mod toolchain.

```sh
bash gradlew build
```

Validation: `bash gradlew build` passes for the 1.21.1 source, including the creator/license files in the jar. Built jars are written to `build/libs/`. In-game runtime testing is still required.
A later Minecraft-version port is deferred until explicitly requested and compatible dependencies are available.

---

## Original project README

<p align="center"><img src="https://github.com/jetpacker14/Create-Broken-Bad/blob/1.21.1/src/main/resources/logo/createbb.png?raw=true" alt="Logo" width="200"></p>
<h1 align="center">Create: Broken Bad<br>
	<a href="https://www.curseforge.com/minecraft/mc-mods/create-broken-bad"><img src="https://cf.way2muchnoise.eu/versions/635620.svg" alt="Supported Versions"></a>
	<a href="https://discord.gg/JzAQPX7kDR"><img src="https://img.shields.io/discord/871409050808643594?color=5865f2&label=Discord&style=flat" alt="Discord"></a>
	<a href="https://www.curseforge.com/minecraft/mc-mods/create-broken-bad"><img src="http://cf.way2muchnoise.eu/635620.svg" alt="CF"></a>
</h1>
<h3 align="center">by jetpacker06</h3>
<p align="center">
This mod is an addon to Create which enables the player to produce and sell new chemicals.<br>
Download on <a href="https://www.curseforge.com/minecraft/mc-mods/create-broken-bad">Curseforge.</a><br>
Start by buying Ephedra from a Farmer villager (lvl1 trade), then sell your product to villagers! (lvl2 or 3 trade)<br>
Started 4/12/22.<br>
</p>
