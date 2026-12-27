package com.pheonix.phoenixcombat;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.particles.ParticleTypes;
import net.minecraft.potion.EffectInstance;
import net.minecraft.potion.Effects;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.vector.Vector3d;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.fml.network.NetworkEvent;

import java.util.List;
import java.util.function.Supplier;

public class CombatC2SPacket {
    // 0 = light strike, 1 = heavy strike, 2 = dodge, 3 = toggle guard
    private final int action;

    public CombatC2SPacket(int action) {
        this.action = action;
    }

    public static void encode(CombatC2SPacket msg, net.minecraft.network.PacketBuffer buf) {
        buf.writeVarInt(msg.action);
    }

    public static CombatC2SPacket decode(net.minecraft.network.PacketBuffer buf) {
        return new CombatC2SPacket(buf.readVarInt());
    }

    public static void handle(CombatC2SPacket msg, Supplier<NetworkEvent.Context> context) {
        NetworkEvent.Context ctx = context.get();
        ctx.enqueueWork(() -> {
            ServerPlayerEntity player = ctx.getSender();
            if (player != null && msg.action >= 0 && msg.action <= 3) {
                performAction(player, msg.action);
            }
        });
        ctx.setPacketHandled(true);
    }

    private static void performAction(ServerPlayerEntity player, int action) {
        if (action == 2) {
            // A short game-style evasive movement boost; not a real-world technique.
            player.addPotionEffect(new EffectInstance(Effects.MOVEMENT_SPEED, 16, 1, false, false));
            player.addPotionEffect(new EffectInstance(Effects.RESISTANCE, 6, 0, false, false));
            return;
        }

        if (action == 3) {
            boolean guarding = player.getPersistentData().getBoolean("PhoenixGuarding");
            player.getPersistentData().putBoolean("PhoenixGuarding", !guarding);
            return;
        }

        long now = player.world.getGameTime();
        String cooldownKey = action == 0 ? "PhoenixLightTime" : "PhoenixHeavyTime";
        long previous = player.getPersistentData().getLong(cooldownKey);
        int cooldown = action == 0 ? 6 : 14;
        if (now - previous < cooldown) return;
        player.getPersistentData().putLong(cooldownKey, now);

        int combo = player.getPersistentData().getInt("PhoenixCombo");
        if (action == 0) {
            combo = (combo % 4) + 1;
            player.getPersistentData().putInt("PhoenixCombo", combo);
        } else {
            combo = 0;
            player.getPersistentData().putInt("PhoenixCombo", 0);
        }

        double range = action == 0 ? 2.8D : 3.1D;
        AxisAlignedBB area = player.getBoundingBox().grow(range, 1.25D, range);
        List<LivingEntity> targets = player.world.getEntitiesWithinAABB(
                LivingEntity.class, area, target -> target != player && target.isAlive()
        );

        Vector3d look = player.getLookVec().normalize();
        for (LivingEntity target : targets) {
            Vector3d towardTarget = target.getPositionVec()
                    .subtract(player.getPositionVec()).normalize();
            if (look.dotProduct(towardTarget) < 0.15D) continue;

            float damage = action == 0 ? 3.0F + (combo * 0.35F) : 6.0F;
            target.attackEntityFrom(DamageSource.causePlayerDamage(player), damage);

            if (player.world instanceof ServerWorld) {
                ServerWorld serverWorld = (ServerWorld) player.world;
                serverWorld.spawnParticle(ParticleTypes.CRIT,
                        target.getPosX(), target.getPosY() + target.getHeight() * 0.55D, target.getPosZ(),
                        action == 0 ? 5 : 10, 0.18D, 0.18D, 0.18D, 0.08D);
            }
        }
    }
}
