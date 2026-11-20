package com.chenjdy.farmers_spell.event.effect;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.init.ModEffects;
import com.chenjdy.farmers_spell.item.curios.RingManaBonusHelper;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = FARMERSSPELL.MODID)
public class GoldenArmorEvent {

    private static final String GOLDEN_ARMOR_RES_FLAG = "golden_armor_resistance_active";
    private static final UUID GOLDEN_ARMOR_ARMOR_UUID = UUID.fromString("7C2F9A1B-4D6E-4B03-9E5A-1F2D8C6B0A77");
    private static final UUID GOLDEN_ARMOR_TOUGHNESS_UUID = UUID.fromString("8d3a0b2c-5e7f-4c14-aaf6-b2e7d9c40f18");

    @SubscribeEvent
    public static void onMobEffectAdded(MobEffectEvent.Added event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;

        MobEffectInstance effect = event.getEffectInstance();
        if (effect == null) return;

        if (effect.getEffect().equals(ModEffects.GOLDEN_ARMOR.get())) {
            if (entity.isOnFire()) {
                entity.clearFire();
                entity.setSecondsOnFire(0);
            }
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity livingEntity = event.getEntity();
        if (livingEntity.level().isClientSide) return;

        if (livingEntity.hasEffect(ModEffects.GOLDEN_ARMOR.get()) && livingEntity.isOnFire()) {
            livingEntity.clearFire();
        }

        syncGoldenArmor(livingEntity);
        syncRingBonusEffect(livingEntity);
    }

    private static void syncGoldenArmor(LivingEntity livingEntity) {
        MobEffectInstance golden = livingEntity.getEffect(ModEffects.GOLDEN_ARMOR.get());
        if (golden == null) {
            applyDesiredModifier(livingEntity, Attributes.ARMOR, GOLDEN_ARMOR_ARMOR_UUID, "Golden Armor Armor", 0.0D);
            applyDesiredModifier(livingEntity, Attributes.ARMOR_TOUGHNESS, GOLDEN_ARMOR_TOUGHNESS_UUID, "Golden Armor Toughness", 0.0D);
            return;
        }
        int level = golden.getAmplifier() + 1;
        applyDesiredModifier(livingEntity, Attributes.ARMOR, GOLDEN_ARMOR_ARMOR_UUID, "Golden Armor Armor", 3.0D * level);
        applyDesiredModifier(livingEntity, Attributes.ARMOR_TOUGHNESS, GOLDEN_ARMOR_TOUGHNESS_UUID, "Golden Armor Toughness", 1.0D * level);
    }

    private static void syncRingBonusEffect(LivingEntity livingEntity) {
        if (!(livingEntity instanceof Player player)) return;

        MobEffectInstance golden = player.getEffect(ModEffects.GOLDEN_ARMOR.get());
        boolean goldenRingActive = golden != null && RingManaBonusHelper.isRingEquipped(player, ItemRegistry.FIREWARD_RING.get());

        boolean ours = player.getPersistentData().getBoolean(GOLDEN_ARMOR_RES_FLAG);
        MobEffectInstance existing = player.getEffect(MobEffects.DAMAGE_RESISTANCE);

        if (goldenRingActive && golden != null) {
            if (existing == null) {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, golden.getDuration(), 0, golden.isAmbient(), true, true));
                player.getPersistentData().putBoolean(GOLDEN_ARMOR_RES_FLAG, true);
            } else if (ours && Math.abs(existing.getDuration() - golden.getDuration()) > 2) {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, golden.getDuration(), 0, golden.isAmbient(), true, true));
            }
        } else if (ours) {
            player.removeEffect(MobEffects.DAMAGE_RESISTANCE);
            player.getPersistentData().putBoolean(GOLDEN_ARMOR_RES_FLAG, false);
        }
    }

    private static void applyDesiredModifier(LivingEntity livingEntity, Attribute attribute, UUID uuid, String name, double desired) {
        RingManaBonusHelper.applyModifier(livingEntity, attribute, uuid, name, desired, AttributeModifier.Operation.ADDITION, desired != 0.0D);
    }
}