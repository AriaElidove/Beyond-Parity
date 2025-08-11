package com.aetherteam.beyondparity.block.utility;

import com.aetherteam.beyondparity.blockentity.AmbrosiumCampfireBlockEntity;
import com.aetherteam.beyondparity.blockentity.BeyondParityBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class AmbrosiumCampfireBlock extends CampfireBlock {
    public AmbrosiumCampfireBlock(boolean spawnParticles, int fireDamage, Properties properties) {
        super(spawnParticles, fireDamage, properties);
    }

    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new AmbrosiumCampfireBlockEntity(pos, state);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> blockEntityType) {
        if (level.isClientSide) {
            return state.getValue(LIT) ? createTickerHelper(blockEntityType, BeyondParityBlockEntityTypes.AMBROSIUM_CAMPFIRE.get(), AmbrosiumCampfireBlockEntity::particleTick) : null;
        } else {
            return state.getValue(LIT) ? createTickerHelper(blockEntityType, BeyondParityBlockEntityTypes.AMBROSIUM_CAMPFIRE.get(), AmbrosiumCampfireBlockEntity::cookTick) : createTickerHelper(blockEntityType, BeyondParityBlockEntityTypes.AMBROSIUM_CAMPFIRE.get(), AmbrosiumCampfireBlockEntity::cooldownTick);
        }
    }
}

