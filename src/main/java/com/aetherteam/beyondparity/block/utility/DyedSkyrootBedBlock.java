package com.aetherteam.beyondparity.block.utility;

import com.aetherteam.beyondparity.blockentity.DyedSkyrootBedBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;

public class DyedSkyrootBedBlock extends BedBlock {
    public DyedSkyrootBedBlock(DyeColor color, Properties properties) {
        super(color, properties);
        this.registerDefaultState(this.getStateDefinition().any().setValue(PART, BedPart.FOOT).setValue(OCCUPIED, false));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DyedSkyrootBedBlockEntity(pos, state);
    }
}
