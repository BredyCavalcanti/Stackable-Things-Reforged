# Stackable Totems Reforged

A Forge mod for **Minecraft 1.20.1** that allows vanilla Totems of Undying to stack up to 64 while preserving Curios equipment behavior.

## Behavior

- Totems of Undying stack up to 64 in normal inventories.
- Curios refuses to equip a Totem stack with a count greater than one.
- A single Totem can still be equipped normally.
- This preserves the intended behavior of Charm of Undying: its Curios slot cannot consume a whole stack.

Split off one Totem before equipping it in a Curios slot.

## Requirements

- Minecraft 1.20.1
- Minecraft Forge 47.4.10
- Java 17
- Curios 5.14.1+1.20.1 (optional integration; required only for Curios-specific behavior)

## Building

On Windows:

```bat
gradlew.bat clean build
```

On Linux/macOS:

```sh
./gradlew clean build
```

The compiled mod is written to `build/libs/`.

## Project layout

- `src/main/java/` — mod, Curios compatibility, and mixin source
- `src/main/resources/` — mod metadata, mixin config, and icon
- `gradlew`, `gradlew.bat` — Gradle bootstrap launchers

Gradle caches and generated build output are excluded from version control.
