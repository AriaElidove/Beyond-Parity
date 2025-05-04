package com.aetherteam.beyondparity.blockentity;

import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SkyrootChestBlockEntity extends ChestBlockEntity {
    public SkyrootChestBlockEntity() {
        this(BeyondParityBlockEntityTypes.SKYROOT_CHEST.get(), BlockPos.ZERO, BeyondParityBlocks.SKYROOT_CHEST.get().defaultBlockState());
    }

    public SkyrootChestBlockEntity(BlockPos pos, BlockState state) {
        this(BeyondParityBlockEntityTypes.SKYROOT_CHEST.get(), pos, state);
    }

    protected SkyrootChestBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }
}
