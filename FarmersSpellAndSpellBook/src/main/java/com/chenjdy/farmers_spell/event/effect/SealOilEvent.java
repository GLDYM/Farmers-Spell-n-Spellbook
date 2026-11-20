package com.chenjdy.farmers_spell.event.effect;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.init.ModEffects;
import com.chenjdy.farmers_spell.item.curios.RingManaBonusHelper;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = FARMERSSPELL.MODID)
public class SealOilEvent {

    private static final UUID SEAL_OIL_COOLDOWN_UUID = UUID.fromString("9C0D1E2F-3A4B-4C0D-D5E6-F7A8B9C0D1E2");

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity livingEntity = event.getEntity();
        if (livingEntity.level().isClientSide) return;

        double desired = livingEntity.hasEffect(ModEffects.SEAL_OIL.get()) ? -0.25D : 0.0D;
        applyDesiredModifier(livingEntity, AttributeRegistry.COOLDOWN_REDUCTION.get(), SEAL_OIL_COOLDOWN_UUID, "Seal Oil Cooldown Penalty", desired);
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;

        MobEffectInstance sealOil = entity.getEffect(ModEffects.SEAL_OIL.get());
        if (sealOil == null) return;

        if (entity.hasEffect(ModEffects.FROST_SHIELD.get()) && event.getSource().is(DamageTypes.FREEZE)) {
            return;
        }

        int level = sealOil.getAmplifier() + 1;
        float healAmount = entity.getMaxHealth() * (0.02f * level) + 4.0f;
        entity.heal(healAmount);
    }

    private static void applyDesiredModifier(LivingEntity livingEntity, Attribute attribute, UUID uuid, String name, double desired) {
        RingManaBonusHelper.applyModifier(livingEntity, attribute, uuid, name, desired, AttributeModifier.Operation.ADDITION, desired != 0.0D);
    }
}