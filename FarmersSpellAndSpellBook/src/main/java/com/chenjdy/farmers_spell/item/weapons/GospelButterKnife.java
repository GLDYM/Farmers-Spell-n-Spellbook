package com.chenjdy.farmers_spell.item.weapons;

import io.redspace.ironsspellbooks.api.item.weapons.MagicSwordItem;
import io.redspace.ironsspellbooks.api.registry.SpellDataRegistryHolder;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.item.weapons.ExtendedWeaponTier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.crafting.Ingredient;

public class GospelButterKnife extends MagicSwordItem {
    public GospelButterKnife() {
        super(new ExtendedWeaponTier(1561, 3.5f, -2.0f, 14, () -> Ingredient.of(Items.IRON_INGOT)),
            new Item.Properties().durability(1561).rarity(Rarity.RARE),
            SpellDataRegistryHolder.of(new SpellDataRegistryHolder(SpellRegistry.WISP_SPELL, 8)));
    }
}