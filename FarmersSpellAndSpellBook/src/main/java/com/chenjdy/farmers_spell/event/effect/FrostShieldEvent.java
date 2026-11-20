package com.chenjdy.farmers_spell.event.effect;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.init.ModEffects;
import io.redspace.ironsspellbooks.api.util.Utils;
import io.redspace.ironsspellbooks.entity.spells.icicle.IcicleProjectile;
import io.redspace.ironsspellbooks.util.ParticleHelper;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FARMERSSPELL.MODID)
public class FrostShieldEvent {

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;

        MobEffectInstance frostShield = entity.getEffect(ModEffects.FROST_SHIELD.get());
        if (frostShield == null) return;

        if (event.getSource().is(DamageTypes.FREEZE)) {
            event.setAmount(0.0f);
            return;
        }

        int amp = frostShield.getAmplifier();
        int level = amp + 1;

        float originalDamage = event.getAmount();
        float reducedDamage = originalDamage - (0.5f * level);
        reducedDamage = Math.max(0.0f, reducedDamage);

        event.setAmount(reducedDamage);

        ServerLevel serverLevel = (ServerLevel) entity.level();
        double x = entity.getX();
        double y = entity.getY() + entity.getBbHeight() / 2;
        double z = entity.getZ();
        for (int i = 0; i < 15; i++) {
            double offsetX = (Math.random() - 0.5) * 0.5;
            double offsetY = Math.random() * 0.5;
            double offsetZ = (Math.random() - 0.5) * 0.5;
            serverLevel.sendParticles(
                    ParticleHelper.SNOWFLAKE,
                    x + offsetX, y + offsetY, z + offsetZ,
                    1, 0, 0.05, 0, 0.01
            );
            serverLevel.sendParticles(
                    ParticleTypes.SNOWFLAKE,
                    x + offsetX, y + offsetY, z + offsetZ,
                    1, 0, 0.05, 0, 0.01
            );
        }

        if (reducedDamage > 6.0f) {
            spawnIcicles(entity, reducedDamage);
        }
    }

    private static void spawnIcicles(LivingEntity entity, float damage) {
        ServerLevel serverLevel = (ServerLevel) entity.level();
        Vec3 origin = entity.position().add(0, entity.getBbHeight() / 2, 0);

        int count = 8;
        int offset = 360 / count;
        for (int i = 0; i < count; i++) {
            Vec3 motion = new Vec3(0, 0, 0.55);
            motion = motion.yRot(offset * i * Mth.DEG_TO_RAD);

            IcicleProjectile icicle = new IcicleProjectile(serverLevel, entity);
            icicle.setDeltaMovement(motion);

            Vec3 spawn = origin.add(motion.multiply(1, 0, 1).normalize().scale(0.5f));
            var angle = Utils.rotationFromDirection(motion);

            icicle.moveTo(spawn.x, spawn.y - icicle.getBoundingBox().getYsize() / 2, spawn.z, angle.y, angle.x);
            serverLevel.addFreshEntity(icicle);
        }
    }
}