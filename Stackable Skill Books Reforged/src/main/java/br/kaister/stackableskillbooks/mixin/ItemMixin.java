package br.kaister.stackableskillbooks.mixin;

import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import yesman.epicfight.world.item.SkillBookItem;

@Mixin(Item.class)
public abstract class ItemMixin {

    @Inject(
            method = "getMaxStackSize",
            at = @At("HEAD"),
            cancellable = true
    )
    private void stackableskillbooks$setSkillBookMaxStackSize(
            CallbackInfoReturnable<Integer> cir
    ) {
        Item self = (Item) (Object) this;

        if (self instanceof SkillBookItem) {
            cir.setReturnValue(64);
        }
    }
}