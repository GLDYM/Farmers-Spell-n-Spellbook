package com.chenjdy.farmers_spell.event.effect;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.init.ModEffects;
import com.chenjdy.farmers_spell.item.curios.RingManaBonusHelper;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BoneMealItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = FARMERSSPELL.MODID)
public class DruidHealEvent {

    private static final String DRUID_HEAL_COOLDOWN = "druid_heal_cooldown";
    private static final String DRUID_HEAL_REGEN_FLAG = "druid_heal_regeneration_active";

    @SubscribeEvent
    public static void onMobEffectApplicable(MobEffectEvent.Applicable event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;

        MobEffectInstance effect = event.getEffectInstance();
        if (effect == null) return;

        if (effect.getEffect().equals(MobEffects.POISON) && entity.hasEffect(ModEffects.DRUID_HEAL.get())) {
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity livingEntity = event.getEntity();
        if (livingEntity.level().isClientSide) return;

        syncRingBonusEffect(livingEntity);

        MobEffectInstance druidHeal = livingEntity.getEffect(ModEffects.DRUID_HEAL.get());
        if (druidHeal != null) {
            handleDruidHeal(livingEntity);
        }
    }

    private static void syncRingBonusEffect(LivingEntity livingEntity) {
        if (!(livingEntity instanceof Player player)) return;

        MobEffectInstance druid = player.getEffect(ModEffects.DRUID_HEAL.get());
        boolean druidRingActive = druid != null && RingManaBonusHelper.isRingEquipped(player, ItemRegistry.POISONWARD_RING.get());

        boolean ours = player.getPersistentData().getBoolean(DRUID_HEAL_REGEN_FLAG);
        MobEffectInstance existing = player.getEffect(MobEffects.REGENERATION);

        if (druidRingActive && druid != null) {
            if (existing == null) {
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, druid.getDuration(), 0, druid.isAmbient(), true, true));
                player.getPersistentData().putBoolean(DRUID_HEAL_REGEN_FLAG, true);
            } else if (ours && Math.abs(existing.getDuration() - druid.getDuration()) > 2) {
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, druid.getDuration(), 0, druid.isAmbient(), true, true));
            }
        } else if (ours) {
            player.removeEffect(MobEffects.REGENERATION);
            player.getPersistentData().putBoolean(DRUID_HEAL_REGEN_FLAG, false);
        }
    }

    private static void handleDruidHeal(LivingEntity livingEntity) {
        int cooldown = livingEntity.getPersistentData().getInt(DRUID_HEAL_COOLDOWN);
        if (cooldown > 0) {
            livingEntity.getPersistentData().putInt(DRUID_HEAL_COOLDOWN, cooldown - 1);
            return;
        }

        if (!(livingEntity instanceof Player player)) return;
        if (player.getFoodData().getFoodLevel() < 2) return;

        List<MobEffectInstance> harmfulEffects = new ArrayList<>();
        for (MobEffectInstance effect : livingEntity.getActiveEffects()) {
            if (effect.getEffect().getCategory() == MobEffectCategory.HARMFUL) {
                harmfulEffects.add(effect);
            }
        }

        if (harmfulEffects.isEmpty()) return;

        MobEffectInstance lastHarmful = harmfulEffects.get(harmfulEffects.size() - 1);
        livingEntity.removeEffect(lastHarmful.getEffect());

        if (livingEntity.level() instanceof ServerLevel serverLevel) {
            BlockPos center = livingEntity.blockPosition();
            for (int x = -5; x <= 5; x++) {
                for (int y = -5; y <= 5; y++) {
                    for (int z = -5; z <= 5; z++) {
                        if (Math.abs(x) + Math.abs(y) + Math.abs(z) <= 5) {
                            BoneMealItem.applyBonemeal(
                                    new ItemStack(Items.BONE_MEAL),
                                    serverLevel,
                                    center.offset(x, y, z),
                                    player
                            );
                        }
                    }
                }
            }
        }

        player.getFoodData().eat(-2, 0);

        livingEntity.getPersistentData().putInt(DRUID_HEAL_COOLDOWN, 60);

        if (livingEntity.level() instanceof ServerLevel serverLevel) {
            double x = livingEntity.getX();
            double y = livingEntity.getY() + livingEntity.getBbHeight() / 2;
            double z = livingEntity.getZ();
            for (int i = 0; i < 10; i++) {
                double offsetX = (Math.random() - 0.5) * 0.5;
                double offsetY = Math.random() * 0.5;
                double offsetZ = (Math.random() - 0.5) * 0.5;
                serverLevel.sendParticles(
                        ParticleTypes.HAPPY_VILLAGER,
                        x + offsetX, y + offsetY, z + offsetZ,
                        1, 0, 0.05, 0, 0.01
                );
            }
        }
    }
}