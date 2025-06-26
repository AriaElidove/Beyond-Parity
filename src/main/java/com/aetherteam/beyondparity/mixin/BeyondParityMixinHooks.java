package com.aetherteam.beyondparity.mixin;

import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.aether.world.structurepiece.AetherStructurePieceTypes;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;

import java.util.ArrayList;
import java.util.List;

public class BeyondParityMixinHooks {
    /**
     * Changes chests or chest mimics to their skyroot counterparts.
     * @param state The chest's {@link BlockState}.
     * @param structurePieceType The {@link StructurePieceType} that the chest is in.
     * @return The new chest {@link BlockState}.
     */
    public static BlockState replaceChest(BlockState state, StructurePieceType structurePieceType) {
        if (getValidPieceTypes().contains(structurePieceType)) {
            if (state.is(Blocks.CHEST)) {
                return BeyondParityBlocks.SKYROOT_CHEST.get().withPropertiesOf(state);
            } else if (state.is(AetherBlocks.CHEST_MIMIC.get())) {
                return BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get().withPropertiesOf(state);
            }
        }
        return state;
    }

    /**
     * @return The {@link StructurePieceType}s that can have their chests replaced.
     */
    public static List<StructurePieceType> getValidPieceTypes() {
        List<StructurePieceType> types = new ArrayList<>(); //todo this should use some kind of global list that can be added to so genesis can hook into it
        types.add(AetherStructurePieceTypes.SILVER_DUNGEON_ROOM.get());
        types.add(AetherStructurePieceTypes.BRONZE_DUNGEON_ROOM.get());
        //types.add(GenesisStructurePieceTypes.BRONZE_DUNGEON_ROOM.get());
        return types;
    }
}
