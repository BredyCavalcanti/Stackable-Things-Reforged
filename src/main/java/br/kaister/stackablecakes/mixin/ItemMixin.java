package br.kaister.stackablecakes.mixin;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {

    /**
     * Makes only the vanilla Cake item stack to 64.
     *
     * Cake placement already uses BlockItem's normal one-item consumption path,
     * so no custom placement consumption logic is necessary.
     */
    @Inject(
            method = "getMaxStackSize",
            at = @At("HEAD"),
            cancellable = true
    )
    private void stackablecakesreforged$cakesStackTo64(
            CallbackInfoReturnable<Integer> cir
    ) {
        Item self = (Item) (Object) this;

        if (self == Items.CAKE) {
            cir.setReturnValue(64);
        }
    }
}
