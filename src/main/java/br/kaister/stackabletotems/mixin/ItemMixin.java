package br.kaister.stackabletotems.mixin;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {

    /**
     * Makes only the vanilla Totem of Undying stack to 64.
     */
    @Inject(
            method = "getMaxStackSize",
            at = @At("HEAD"),
            cancellable = true
    )
    private void stackabletotems$totemsStackTo64(
            CallbackInfoReturnable<Integer> cir
    ) {
        Item self = (Item) (Object) this;

        if (self == Items.TOTEM_OF_UNDYING) {
            cir.setReturnValue(64);
        }
    }
}
