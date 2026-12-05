Stackable Cakes Reforged 1.0.0

Minecraft 1.20.1
Forge 47+
Author: Kaister

WHAT IT DOES
Makes the vanilla Cake item stack up to 64.

POST-TRAUMA CHECKS
- Cake placement already consumes exactly one item through vanilla BlockItem logic.
- Cake has no crafting remainder of its own, so there is no container-return stack-loss case.
- Crafting output remains a normal Cake ItemStack and can merge into existing Cake stacks.
- No broad stack-size changes: only minecraft:cake is affected.

This intentionally does not include unrelated fixes for other mods or other
stackable container items.
