package com.chenjdy.farmers_spell.event.effect;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.init.ModEffects;
import io.redspace.ironsspellbooks.datagen.DamageTypeTagGenerator;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FARMERSSPELL.MODID)
public class HolySpiritOilEvent {

    @SubscribeEvent
    public static void onLivingAttack(LivingAttackEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;

        MobEffectInstance oil = entity.getEffect(ModEffects.HOLY_SPIRIT_OIL.get());
        if (oil == null) return;

        DamageSource source = event.getSource();
        if (source.is(DamageTypeTags.IS_FALL)
                || source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)
                || source.is(DamageTypeTagGenerator.BYPASS_EVASION)) {
            return;
        }

        event.setCanceled(true);

        int amplifier = oil.getAmplifier();
        int remainingDuration = oil.getDuration();
        entity.removeEffect(ModEffects.HOLY_SPIRIT_OIL.get());
        if (amplifier > 0) {
            entity.addEffect(new MobEffectInstance(ModEffects.HOLY_SPIRIT_OIL.get(), remainingDuration, amplifier - 1, oil.isAmbient(), oil.isVisible(), oil.showIcon()));
        }

        if (entity.level() instanceof ServerLevel serverLevel) {
            double x = entity.getX();
            double y = entity.getY() + entity.getBbHeight() / 2.0;
            double z = entity.getZ();
            org.joml.Vector3f goldColor = new org.joml.Vector3f(1.0F, 0.84F, 0.0F);
            DustParticleOptions goldDust = new DustParticleOptions(goldColor, 1.5F);
            for (int i = 0; i < 16; i++) {
                double ox = (entity.getRandom().nextDouble() - 0.5) * 0.8;
                double oy = (entity.getRandom().nextDouble() - 0.5) * 0.8;
                double oz = (entity.getRandom().nextDouble() - 0.5) * 0.8;
                serverLevel.sendParticles(goldDust, x + ox, y + oy, z + oz, 1, 0, 0, 0, 0.0);
            }
            entity.playSound(SoundEvents.AMETHYST_BLOCK_CHIME, 1.0F, 1.5F);
        }
    }
}