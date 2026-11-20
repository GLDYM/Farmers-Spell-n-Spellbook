package com.chenjdy.farmers_spell.event.effect;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import com.chenjdy.farmers_spell.init.ModEffects;
import io.redspace.ironsspellbooks.api.magic.MagicData;
import io.redspace.ironsspellbooks.api.registry.AttributeRegistry;
import io.redspace.ironsspellbooks.network.SyncManaPacket;
import io.redspace.ironsspellbooks.setup.PacketDistributor;
import io.redspace.ironsspellbooks.registries.MobEffectRegistry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.MobEffectEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = FARMERSSPELL.MODID)
public class CleanseEvent {

    private static final String CLEANSE_MANA_COOLDOWN = "cleanse_mana_cooldown";
    private static final int CLEANSE_INTERCEPT_PENALTY_TICKS = 30 * 20;

    private static final List<MobEffect> CLEANSE_IMMUNE_VANILLA_EFFECTS = List.of(
            MobEffects.MOVEMENT_SLOWDOWN,
            MobEffects.HUNGER,
            MobEffects.WEAKNESS,
            MobEffects.DIG_SLOWDOWN,
            MobEffects.DARKNESS,
            MobEffects.BLINDNESS
    );

    @SubscribeEvent
    public static void onMobEffectApplicable(MobEffectEvent.Applicable event) {
        LivingEntity entity = event.getEntity();
        if (entity.level().isClientSide) return;

        MobEffectInstance effect = event.getEffectInstance();
        if (effect == null) return;

        if (!entity.hasEffect(ModEffects.CLEANSE.get())) return;

        if (effect.getEffect().equals(MobEffects.POISON) && entity.hasEffect(ModEffects.DRUID_HEAL.get())) {
            return;
        }

        boolean immune = CLEANSE_IMMUNE_VANILLA_EFFECTS.contains(effect.getEffect());
        MobEffect ironSlowed = getIronSlowedEffect();
        if (!immune && ironSlowed != null && effect.getEffect().equals(ironSlowed)) {
            immune = true;
        }
        if (immune) {
            shortenEffect(entity, ModEffects.CLEANSE.get(), CLEANSE_INTERCEPT_PENALTY_TICKS);
            event.setResult(Event.Result.DENY);
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity livingEntity = event.getEntity();
        if (livingEntity.level().isClientSide) return;

        if (livingEntity.hasEffect(ModEffects.CLEANSE.get())) {
            handleCleanse(livingEntity);
        }
    }

    private static MobEffect getIronSlowedEffect() {
        try {
            return MobEffectRegistry.SLOWED.get();
        } catch (Exception e) {
            return null;
        }
    }

    private static void shortenEffect(LivingEntity entity, MobEffect effectType, int ticks) {
        MobEffectInstance current = entity.getEffect(effectType);
        if (current == null) return;
        int newDuration = current.getDuration() - ticks;
        if (newDuration <= 0) {
            entity.removeEffect(effectType);
        } else {
            entity.addEffect(new MobEffectInstance(effectType, newDuration, current.getAmplifier(), current.isAmbient(), current.isVisible(), current.showIcon()));
        }
    }

    private static void handleCleanse(LivingEntity livingEntity) {
        if (livingEntity instanceof Player player) {
            int manaCooldown = player.getPersistentData().getInt(CLEANSE_MANA_COOLDOWN);
            if (manaCooldown > 0) {
                player.getPersistentData().putInt(CLEANSE_MANA_COOLDOWN, manaCooldown - 1);
            } else {
                MagicData magicData = MagicData.getPlayerMagicData(player);
                float currentMana = magicData.getMana();
                float maxMana = (float) player.getAttributeValue(AttributeRegistry.MAX_MANA.get());
                float manaRegenAmount = maxMana * 0.15f;
                float newMana = Math.min(currentMana + manaRegenAmount, maxMana);
                magicData.setMana(newMana);
                if (player instanceof ServerPlayer serverPlayer) {
                    PacketDistributor.sendToPlayer(serverPlayer, new SyncManaPacket(magicData));
                }

                player.getPersistentData().putInt(CLEANSE_MANA_COOLDOWN, 300);

                if (livingEntity.level() instanceof ServerLevel serverLevel) {
                    double x = livingEntity.getX();
                    double y = livingEntity.getY() + livingEntity.getBbHeight() / 2;
                    double z = livingEntity.getZ();
                    for (int i = 0; i < 8; i++) {
                        double offsetX = (Math.random() - 0.5) * 0.5;
                        double offsetY = Math.random() * 0.3;
                        double offsetZ = (Math.random() - 0.5) * 0.5;
                        serverLevel.sendParticles(
                                ParticleTypes.EFFECT,
                                x + offsetX, y + offsetY, z + offsetZ,
                                1, 0, 0.02, 0, 0.01
                        );
                    }
                }
            }
        }
    }
}