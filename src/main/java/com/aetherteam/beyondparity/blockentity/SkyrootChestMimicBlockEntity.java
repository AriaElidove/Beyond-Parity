package com.aetherteam.beyondparity.blockentity;

import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class SkyrootChestMimicBlockEntity extends BlockEntity {
	public SkyrootChestMimicBlockEntity() {
		super(BeyondParityBlockEntityTypes.SKYROOT_CHEST_MIMIC.get(), BlockPos.ZERO, BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get().defaultBlockState());
	}

	public SkyrootChestMimicBlockEntity(BlockPos pos, BlockState state) {
		super(BeyondParityBlockEntityTypes.SKYROOT_CHEST_MIMIC.get(), pos, state);
	}
}