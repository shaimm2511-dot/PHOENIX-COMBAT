package com.pheonix.phoenixcombat;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.network.NetworkRegistry;
import net.minecraftforge.fml.network.simple.SimpleChannel;

public final class CombatNetwork {
    private static final String PROTOCOL = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(PhoenixCombat.MOD_ID, "main"),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals
    );

    private static boolean registered = false;

    private CombatNetwork() {}

    public static void register() {
        if (registered) return;
        CHANNEL.registerMessage(0, CombatC2SPacket.class,
                CombatC2SPacket::encode,
                CombatC2SPacket::decode,
                CombatC2SPacket::handle);
        registered = true;
    }
}
