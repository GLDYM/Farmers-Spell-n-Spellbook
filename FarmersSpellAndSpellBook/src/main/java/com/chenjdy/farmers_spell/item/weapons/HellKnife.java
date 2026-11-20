package com.chenjdy.farmers_spell.item.weapons;

import com.chenjdy.farmers_spell.init.ModSpells;
import io.redspace.ironsspellbooks.api.item.weapons.MagicSwordItem;
import io.redspace.ironsspellbooks.api.registry.SpellDataRegistryHolder;
import io.redspace.ironsspellbooks.item.weapons.ExtendedWeaponTier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.crafting.Ingredient;

public class HellKnife extends MagicSwordItem {
    public HellKnife() {
        super(new ExtendedWeaponTier(2031, 7.0f, -2.0f, 15, () -> Ingredient.of(Items.NETHERITE_INGOT)),
            new Item.Properties().rarity(Rarity.EPIC),
            SpellDataRegistryHolder.of(new SpellDataRegistryHolder(ModSpells.CHAOS_SLASH_SPELL, 5)));
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return false;
    }
}