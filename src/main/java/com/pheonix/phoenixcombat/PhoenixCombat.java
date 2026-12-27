package com.pheonix.phoenixcombat;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(PhoenixCombat.MOD_ID)
public class PhoenixCombat {
    public static final String MOD_ID = "phoenixcombat";

    public PhoenixCombat() {
        CombatNetwork.register();
    }
}
