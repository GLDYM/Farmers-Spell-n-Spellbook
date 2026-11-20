package com.chenjdy.farmers_spell.block;

import com.chenjdy.farmers_spell.block.entity.CinderousStoveBlockEntity;
import com.chenjdy.farmers_spell.init.ModBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import vectorwing.farmersdelight.common.block.StoveBlock;
import javax.annotation.Nullable;

public class CinderousStoveBlock extends StoveBlock {
    public CinderousStoveBlock() {
        super(Properties.copy(Blocks.BRICKS)
                .lightLevel(state -> state.getValue(LIT) ? 13 : 0));
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(LIT, Boolean.TRUE));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CinderousStoveBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (level.isClientSide && state.getValue(LIT)) {
            return createTickerHelper(blockEntityType, ModBlockEntities.CINDEROUS_STOVE.get(), CinderousStoveBlockEntity::particleTick);
        }
        return createTickerHelper(blockEntityType, ModBlockEntities.CINDEROUS_STOVE.get(), CinderousStoveBlockEntity::serverTick);
    }
}