package br.kaister.stackabletotems;

import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;

@Mod(StackableTotems.MOD_ID)
public class StackableTotems {

    public static final String MOD_ID = "stackabletotems";

    public StackableTotems() {
        if (ModList.get().isLoaded("curios")) {
            CuriosCompat.register();
        }
    }
}