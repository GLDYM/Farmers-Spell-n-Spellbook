package com.chenjdy.farmers_spell.init;

import com.chenjdy.farmers_spell.FARMERSSPELL;
import io.redspace.ironsspellbooks.effect.MagicMobEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEffects {

    public static final DeferredRegister<MobEffect> MOB_EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, FARMERSSPELL.MODID);

    // 德鲁医
    public static final RegistryObject<MobEffect> DRUID_HEAL = MOB_EFFECTS.register("druid_heal",
            () -> new MagicMobEffect(MobEffectCategory.BENEFICIAL, 0x00FF00));
    // 油封
    public static final RegistryObject<MobEffect> SEAL_OIL = MOB_EFFECTS.register("seal_oil",
            () -> new MagicMobEffect(MobEffectCategory.BENEFICIAL, 0xFFD700) {
                {
                    addAttributeModifier(Attributes.ATTACK_SPEED, "a1b2c3d4-e5f6-7890-abcd-ef1234567890", -0.50, AttributeModifier.Operation.MULTIPLY_BASE);
                }
            });
    // 澄净
    public static final RegistryObject<MobEffect> CLEANSE = MOB_EFFECTS.register("cleanse",
            () -> new MagicMobEffect(MobEffectCategory.BENEFICIAL, 0x87CEEB));
    // 霜衣
    public static final RegistryObject<MobEffect> FROST_SHIELD = MOB_EFFECTS.register("frost_shield",
            () -> new MagicMobEffect(MobEffectCategory.BENEFICIAL, 0xB0E0E6) {
                {
                    addAttributeModifier(Attributes.KNOCKBACK_RESISTANCE, "b3c4d5e6-f7a8-9012-3456-789012345678", 0.25, AttributeModifier.Operation.ADDITION);
                }
            });
    // 断螯
    public static final RegistryObject<MobEffect> CLAW_BREAK = MOB_EFFECTS.register("claw_break",
            () -> new MagicMobEffect(MobEffectCategory.HARMFUL, 0xFF6B6B) {
                {
                    addAttributeModifier(Attributes.ATTACK_DAMAGE, "1a2b3c4d-e5f6-7890-abcd-ef1234567890", -3.0D, AttributeModifier.Operation.ADDITION);
                }
            });
    // 金甲
    public static final RegistryObject<MobEffect> GOLDEN_ARMOR = MOB_EFFECTS.register("golden_armor",
            () -> new MagicMobEffect(MobEffectCategory.BENEFICIAL, 0xFFD700));
    // 魔法食材
    public static final RegistryObject<MobEffect> MAGICAL_INGREDIENT = MOB_EFFECTS.register("magical_ingredient",
            () -> new MagicMobEffect(MobEffectCategory.HARMFUL, 0x9966CC));
    // 圣灵护油
    public static final RegistryObject<MobEffect> HOLY_SPIRIT_OIL = MOB_EFFECTS.register("holy_spirit_oil",
            () -> new MagicMobEffect(MobEffectCategory.BENEFICIAL, 0xFFFACD));
}