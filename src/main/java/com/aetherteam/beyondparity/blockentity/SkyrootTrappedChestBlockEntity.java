package com.aetherteam.beyondparity.blockentity;

import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SkyrootTrappedChestBlockEntity extends ChestBlockEntity {
    public SkyrootTrappedChestBlockEntity() {
        this(BeyondParityBlockEntityTypes.SKYROOT_TRAPPED_CHEST.get(), BlockPos.ZERO, BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get().defaultBlockState());
    }

    public SkyrootTrappedChestBlockEntity(BlockPos pos, BlockState state) {
        this(BeyondParityBlockEntityTypes.SKYROOT_TRAPPED_CHEST.get(), pos, state);
    }

    protected SkyrootTrappedChestBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    protected void signalOpenCount(Level level, BlockPos pos, BlockState state, int i, int j) {
        super.signalOpenCount(level, pos, state, i, j);
        if (i != j) {
            Block block = state.getBlock();
            level.updateNeighborsAt(pos, block);
            level.updateNeighborsAt(pos.below(), block);
        }
    }
}
