# SpawnCraft

A small Fabric mod that adds the **Mob Maker** enchantment and everything around it: spawn egg drops, spawner crafting, spawner pickup and a librarian trade. It builds on vanilla spawners and spawn eggs, so it adds no custom blocks, items or textures.

## Features

- **Mob Maker enchantment** (max level 1) for swords, axes and pickaxes. It works together with Silk Touch.
- **Spawn egg drops:** mobs killed with a Mob Maker weapon can drop their own spawn egg. The chance depends on the mob, from common mobs up to 100% for the Warden. The Ender Dragon and the Wither never drop eggs.
- **Spawner recipe:** 4 iron ingots in the corners and 1 diamond block in the center craft an empty spawner. Set its mob with a spawn egg, as usual.
- **Spawner pickup:** a pickaxe with both Silk Touch and Mob Maker drops the spawner you mine as an empty spawner, plus the spawn egg of the mob that was inside.
- **Trading:** master-level librarians sell a Mob Maker book for 50 emeralds and 1 book.
- **Loot:** Mob Maker can also appear on enchanted books found in generated chests.

## Requirements

- Minecraft 26.3
- Fabric Loader 0.19.5 or newer
- Fabric API

## Installation

Put the mod jar and Fabric API into your `mods` folder.

## Configuration

Drop chances are defined in `MobEggDrops.java`. Edit the table and rebuild to change them.

## Building from source