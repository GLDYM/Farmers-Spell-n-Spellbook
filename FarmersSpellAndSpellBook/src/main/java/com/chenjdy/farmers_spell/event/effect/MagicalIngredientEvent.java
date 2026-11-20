package com.chenjdy.farmers_spell.event.effect;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.init.ModEffects;
import com.chenjdy.farmers_spell.init.ModSchools;
import io.redspace.ironsspellbooks.damage.SpellDamageSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FARMERSSPELL.MODID)
public class MagicalIngredientEvent {

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity livingEntity = event.getEntity();
        if (livingEntity.level().isClientSide) return;

        MobEffectInstance magicalIngredient = livingEntity.getEffect(ModEffects.MAGICAL_INGREDIENT.get());
        if (magicalIngredient != null && livingEntity.hasEffect(ModEffects.CLAW_BREAK.get())) {
            int linkedDuration = magicalIngredient.getDuration();
            livingEntity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, linkedDuration, 1));
            livingEntity.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, linkedDuration, 1));
        }
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;

        MobEffectInstance magicalIngredient = entity.getEffect(ModEffects.MAGICAL_INGREDIENT.get());
        if (magicalIngredient != null && isGluttonySpellDamage(event.getSource())) {
            int level = magicalIngredient.getAmplifier() + 1;
            event.setAmount(event.getAmount() * (1.0F + 0.050F * level));
        }
    }

    private static boolean isGluttonySpellDamage(DamageSource source) {
        if (source.is(ModSchools.GLUTTONY_MAGIC)) {
            return true;
        }
        if (!(source instanceof SpellDamageSource spellDamageSource)) {
            return false;
        }
        var school = spellDamageSource.spell().getSchoolType();
        return school != null && ModSchools.GLUTTONY_MAGIC.equals(school.getDamageType());
    }
}