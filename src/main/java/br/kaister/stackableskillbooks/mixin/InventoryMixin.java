package br.kaister.stackableskillbooks.mixin;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.world.item.SkillBookItem;

@Mixin(Inventory.class)
public abstract class InventoryMixin {

    @Inject(
            method = "removeItem(Lnet/minecraft/world/item/ItemStack;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void stackableskillbooks$consumeOnlyOneSkillBook(
            ItemStack stack,
            CallbackInfo ci
    ) {
        if (stack.getItem() instanceof SkillBookItem
                && stack.getCount() > 1) {

            stack.shrink(1);
            ci.cancel();
        }
    }
}