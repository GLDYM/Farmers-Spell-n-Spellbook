package com.chenjdy.farmers_spell.item.weapons;

import io.redspace.ironsspellbooks.api.item.weapons.MagicSwordItem;
import io.redspace.ironsspellbooks.api.registry.SpellDataRegistryHolder;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.item.weapons.ExtendedWeaponTier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.crafting.Ingredient;

public class TwilightBlade extends MagicSwordItem {
    public TwilightBlade() {
        super(new ExtendedWeaponTier(1561, 7.0f, -2.0f, 14, () -> Ingredient.of(Items.IRON_INGOT)),
            new Item.Properties().durability(1561).rarity(Rarity.RARE),
            SpellDataRegistryHolder.of());
    }
    
    @Override
    public void initializeSpellContainer(ItemStack itemStack) {
        if (itemStack == null) {
            return;
        }

        if (!ISpellContainer.isSpellContainer(itemStack)) {
            ISpellContainer.set(itemStack, ISpellContainer.create(1, true, false));
        }
    }
}