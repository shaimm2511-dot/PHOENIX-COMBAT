package com.pheonix.phoenixcombat;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = PhoenixCombat.MOD_ID)
public class CombatEvents {
    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        if (!(event.getEntityLiving() instanceof PlayerEntity)) return;

        PlayerEntity defender = (PlayerEntity) event.getEntityLiving();
        if (!defender.getPersistentData().getBoolean("PhoenixGuarding")) return;

        if (event.getSource().getTrueSource() == null) return;
        Vector3d attackerDirection = event.getSource().getTrueSource().getPositionVec()
                .subtract(defender.getPositionVec()).normalize();
        if (defender.getLookVec().normalize().dotProduct(attackerDirection) > 0.15D) {
            event.setCanceled(true);
        }
    }
}
