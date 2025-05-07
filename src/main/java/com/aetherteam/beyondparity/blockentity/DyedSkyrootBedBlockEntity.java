package com.aetherteam.beyondparity.blockentity;

import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DyedSkyrootBedBlockEntity extends BlockEntity {
    private DyeColor color = DyeColor.WHITE;

    public DyedSkyrootBedBlockEntity() {
        super(BeyondParityBlockEntityTypes.DYED_SKYROOT_BED.get(), BlockPos.ZERO, BeyondParityBlocks.WHITE_SKYROOT_BED.get().defaultBlockState());
    }

    public DyedSkyrootBedBlockEntity(DyeColor color) {
        super(BeyondParityBlockEntityTypes.DYED_SKYROOT_BED.get(), BlockPos.ZERO, BeyondParityBlocks.WHITE_SKYROOT_BED.get().defaultBlockState());
        this.color = color;
    }

    public DyedSkyrootBedBlockEntity(BlockPos pos, BlockState state) {
        super(BeyondParityBlockEntityTypes.DYED_SKYROOT_BED.get(), pos, state);
        this.color = ((BedBlock) state.getBlock()).getColor();
    }

    public DyedSkyrootBedBlockEntity(BlockPos pos, BlockState state, DyeColor color) {
        super(BeyondParityBlockEntityTypes.DYED_SKYROOT_BED.get(), pos, state);
        this.color = color;
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    public DyeColor getColor() {
        return this.color;
    }

    public void setColor(DyeColor color) {
        this.color = color;
    }
}
