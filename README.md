# Chalk (Fabric, TechMonkey's version)

A fork of [DaFuqs/Chalk](https://github.com/DaFuqs/Chalk), the Fabric port of the Minecraft mod [Chalk](https://github.com/mortuusars/Chalk) by mortuusars, for Minecraft 26.4.

![Chalk](./images/chalk_sculk.png "Chalk")

**Adds chalk to mark your way while mining and caving.**

## What's different from the original

- **All 16 colors are built in.** No Colorful Addon needed.
- **Chalk lasts 4 times longer.** Every stick, normal and glow, gets 256 marks instead of 64. (This was the Chalk Tweaks add-on, now merged in.)
- **Hand-drawn arrows.** Marks are drawn as chalk strokes that read as real arrows. They come as a built-in resource pack called "Hand-drawn Chalk Arrows", on by default. Turn it off in Options > Resource Packs for the original look.
- **No Cloth Config or Mod Menu needed.** The one setting lives in `config/chalk.properties`.
- Same mod ID and item names as the original, so chalk and marks in existing worlds carry over.

Install it on both the server and the clients. Remove Chalk Tweaks and the Colorful Addon; the game won't start with them alongside this.

## Requires

- Minecraft 26.4
- Fabric Loader 0.19.5 or newer
- Fabric API

## Adds

- White Chalk: shapeless, 1 Calcite and 1 Bone Meal (2 Calcite make a Calcite Pillar in Minecraft 26.4).
- Colored Chalk: shapeless, 2 Calcite and a dye.
- Glow Chalk: shapeless, 2 Calcite and a Glow Ink Sac. Add a dye for a color.

Mark the surface of any full block. Hitting a corner of a block draws an arrow pointing that way, hitting the center draws an X.
Glow Chalk marks can be seen in total darkness.

## Settings

`config/chalk.properties` is created on first start:

- `emitParticles` (default `true`): a puff of dust when drawing or wiping a mark.

## Credits and license

Original Forge mod by mortuusars. Fabric port by DaFuqs and contributors. MIT license, see [LICENSE](LICENSE).
