package com.aetherteam.beyondparity.mixin;

import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

import java.util.HashSet;

public class BeyondParityMixinHooks {
    public static final HashSet<StructurePieceType> ROOMS_TO_REPLACE_CHESTS_IN = new HashSet<>();

    /**
     * Changes chests or chest mimics to their skyroot counterparts.
     * @param state The chest's {@link BlockState}.
     * @param structurePieceType The {@link StructurePieceType} that the chest is in.
     * @return The new chest {@link BlockState}.
     */
    public static BlockState replaceChest(BlockState state, StructurePieceType structurePieceType) {
        if (ROOMS_TO_REPLACE_CHESTS_IN.contains(structurePieceType)) {
            if (state.is(Blocks.CHEST)) {
                return BeyondParityBlocks.SKYROOT_CHEST.get().withPropertiesOf(state);
            } else if (state.is(AetherBlocks.CHEST_MIMIC.get())) {
                return BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get().withPropertiesOf(state);
            }
        }
        return state;
    }
}
