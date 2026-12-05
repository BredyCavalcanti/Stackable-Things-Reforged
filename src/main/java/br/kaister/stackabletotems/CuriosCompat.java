package br.kaister.stackabletotems;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.items.ItemHandlerHelper;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.event.CurioEquipEvent;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

public final class CuriosCompat {

    private CuriosCompat() {
    }

    public static void register() {
        MinecraftForge.EVENT_BUS.register(CuriosCompat.class);
    }

    @SubscribeEvent
    public static void onCurioEquip(CurioEquipEvent event) {
        if (event.getStack().is(Items.TOTEM_OF_UNDYING)
                && event.getStack().getCount() > 1) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }

        Player player = event.player;

        if (player.level().isClientSide) {
            return;
        }

        CuriosApi.getCuriosInventory(player).ifPresent(handler ->
                handler.getStacksHandler("charm").ifPresent(stacksHandler -> {
                    IDynamicStackHandler stacks = stacksHandler.getStacks();

                    for (int slot = 0; slot < stacks.getSlots(); slot++) {
                        ItemStack stack = stacks.getStackInSlot(slot);

                        if (!stack.is(Items.TOTEM_OF_UNDYING)
                                || stack.getCount() <= 1) {
                            continue;
                        }

                        int excess = stack.getCount() - 1;

                        ItemStack singleTotem = stack.copy();
                        singleTotem.setCount(1);

                        ItemStack returnedTotems = stack.copy();
                        returnedTotems.setCount(excess);

                        stacks.setStackInSlot(slot, singleTotem);
                        ItemHandlerHelper.giveItemToPlayer(player, returnedTotems);
                    }
                })
        );
    }
}