# Stackable Skill Books Reforged

A Forge mod for **Minecraft 1.20.1** that allows Epic Fight skill books to stack up to 64.

## Behavior

- Epic Fight skill books can stack when their item data/NBT matches.
- Books for different skills remain separate because their data differs.
- This mod does not change unrelated item stack sizes.

## Requirements

- Minecraft 1.20.1
- Minecraft Forge 47.4.10
- Epic Fight 20.14.17
- Java 17

The Epic Fight JAR in `libs/` is a local compile-time dependency used by this project. It is not bundled into the output mod.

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

- `src/main/java/` — mod and mixin source
- `src/main/resources/` — mod metadata, mixin config, and icon
- `libs/` — local Epic Fight compile dependency
- `gradlew`, `gradlew.bat` — Gradle bootstrap launchers

Gradle caches and generated build output are excluded from version control.
