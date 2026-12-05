Stackable Totems 1.0.0
Minecraft 1.20.1 / Forge

Goal:
- Vanilla Totem of Undying stacks to 64 in normal inventories.
- Curios refuses to equip a Totem stack with count > 1.
- Therefore Charm of Undying still uses only one Totem in its charm slot.
- A single Totem can still be equipped normally.

Build:
1. Add/copy a normal Forge 1.20.1 Gradle wrapper if needed.
2. Run:
   gradlew clean build
3. The JAR will be in build/libs/

Designed around:
- Forge 47.4.10
- Curios 5.14.1+1.20.1
- Charm of Undying 6.5.0+1.20.1

Note:
A stack larger than 1 is intentionally denied by Curios. Split off one Totem
before equipping it into the charm slot.
