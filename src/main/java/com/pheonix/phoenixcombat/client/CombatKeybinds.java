package com.pheonix.phoenixcombat.client;

import com.pheonix.phoenixcombat.CombatNetwork;
import com.pheonix.phoenixcombat.CombatC2SPacket;
import com.pheonix.phoenixcombat.PhoenixCombat;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraft.client.util.InputMappings;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = PhoenixCombat.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.MOD)
class ClientSetup {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        ClientRegistry.registerKeyBinding(CombatKeybinds.LIGHT);
        ClientRegistry.registerKeyBinding(CombatKeybinds.HEAVY);
        ClientRegistry.registerKeyBinding(CombatKeybinds.DODGE);
        ClientRegistry.registerKeyBinding(CombatKeybinds.GUARD);
    }
}

@Mod.EventBusSubscriber(modid = PhoenixCombat.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class CombatKeybinds {
    public static final KeyBinding LIGHT = new KeyBinding("key.phoenixcombat.light",
            InputMappings.Type.KEYSYM, GLFW.GLFW_KEY_J, "key.categories.phoenixcombat");
    public static final KeyBinding HEAVY = new KeyBinding("key.phoenixcombat.heavy",
            InputMappings.Type.KEYSYM, GLFW.GLFW_KEY_K, "key.categories.phoenixcombat");
    public static final KeyBinding DODGE = new KeyBinding("key.phoenixcombat.dodge",
            InputMappings.Type.KEYSYM, GLFW.GLFW_KEY_L, "key.categories.phoenixcombat");
    public static final KeyBinding GUARD = new KeyBinding("key.phoenixcombat.guard",
            InputMappings.Type.KEYSYM, GLFW.GLFW_KEY_B, "key.categories.phoenixcombat");

    @SubscribeEvent(priority = EventPriority.NORMAL)
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        while (LIGHT.isPressed()) CombatNetwork.CHANNEL.sendToServer(new CombatC2SPacket(0));
        while (HEAVY.isPressed()) CombatNetwork.CHANNEL.sendToServer(new CombatC2SPacket(1));
        while (DODGE.isPressed()) CombatNetwork.CHANNEL.sendToServer(new CombatC2SPacket(2));
        while (GUARD.isPressed()) CombatNetwork.CHANNEL.sendToServer(new CombatC2SPacket(3));
    }
}
