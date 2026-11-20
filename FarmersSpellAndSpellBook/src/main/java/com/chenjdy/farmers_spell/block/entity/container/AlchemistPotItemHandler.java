package com.chenjdy.farmers_spell.block.entity.container;

import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class AlchemistPotItemHandler implements IItemHandler
{
    private static final int SLOTS_INPUT = 6;
    private static final int SLOT_MEAL_DISPLAY = 6;
    private static final int SLOT_CONTAINER = 7;
    private static final int SLOT_OUTPUT = 8;
    private static final int SLOT_SCROLL = 9;

    private final ItemStackHandler inventory;
    private final ItemStackHandler scrollHandler;
    private final Direction side;

    public AlchemistPotItemHandler(ItemStackHandler inventory, ItemStackHandler scrollHandler, @Nullable Direction side) {
        this.inventory = inventory;
        this.scrollHandler = scrollHandler;
        this.side = side;
    }

    @Override
    public int getSlots() {
        return SLOT_SCROLL + 1;
    }

    @Override
    @Nonnull
    public ItemStack getStackInSlot(int slot) {
        if (slot == SLOT_SCROLL) {
            return scrollHandler.getStackInSlot(0);
        }
        return inventory.getStackInSlot(slot);
    }

    @Override
    @Nonnull
    public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
        if (slot == SLOT_MEAL_DISPLAY || slot == SLOT_SCROLL) {
            return stack;
        }

        if (side == null || side.equals(Direction.UP)) {
            if (slot < SLOTS_INPUT) {
                return inventory.insertItem(slot, stack, simulate);
            }
            return stack;
        } else {
            if (slot == SLOT_CONTAINER) {
                return inventory.insertItem(slot, stack, simulate);
            }
            return stack;
        }
    }

    @Override
    @Nonnull
    public ItemStack extractItem(int slot, int amount, boolean simulate) {
        if (slot == SLOT_MEAL_DISPLAY || slot == SLOT_SCROLL) {
            return ItemStack.EMPTY;
        }

        if (side == null || side.equals(Direction.UP)) {
            if (slot < SLOTS_INPUT) {
                return inventory.extractItem(slot, amount, simulate);
            }
            return ItemStack.EMPTY;
        } else {
            if (slot == SLOT_OUTPUT) {
                return inventory.extractItem(slot, amount, simulate);
            }
            return ItemStack.EMPTY;
        }
    }

    @Override
    public int getSlotLimit(int slot) {
        if (slot == SLOT_SCROLL) {
            return scrollHandler.getSlotLimit(0);
        }
        return inventory.getSlotLimit(slot);
    }

    @Override
    public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
        if (slot == SLOT_MEAL_DISPLAY || slot == SLOT_SCROLL) {
            return false;
        }
        return inventory.isItemValid(slot, stack);
    }
}