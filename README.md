# Stackable Cakes Reforged

A Forge mod for **Minecraft 1.20.1** that allows the vanilla Cake item to stack up to 64.

## Behavior

- Only the vanilla cake item is changed.
- Placing a cake consumes exactly one item, following vanilla placement behavior.
- Crafting still produces ordinary cake item stacks.
- No unrelated item stack sizes are changed.

## Requirements

- Minecraft 1.20.1
- Minecraft Forge 47+
- Java 17

## Building

On Windows:

```bat
gradlew.bat build
```

The compiled mod is written to `build/libs/`.

## Project layout

- `src/main/java/` — mod and mixin source
- `src/main/resources/` — mod metadata, mixin config, and icon
- `gradle/wrapper/` — Gradle wrapper files

Generated Gradle and build output is intentionally excluded from version control.
