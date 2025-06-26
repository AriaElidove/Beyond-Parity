package com.aetherteam.beyondparity.event.hooks;

import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.ItemAbility;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.Map;

public class AbilityHooks {
    public static class ToolHooks {
        /**
         * Blocks able to be flattened with {@link ItemAbilities#SHOVEL_FLATTEN}, and the equivalent result block.
         */
        public static final Map<Block, Block> FLATTENABLES = (new ImmutableMap.Builder<Block, Block>())
                .put(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get(), Blocks.DIRT_PATH)
                .build();

        /**
         * Blocks able to be tilled with {@link ItemAbilities#HOE_TILL}, and the equivalent result block.
         */
        public static final Map<Block, Block> TILLABLES = (new ImmutableMap.Builder<Block, Block>())
                .put(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get(), Blocks.FARMLAND)
                .build();

        public static final Map<Block, Block> STRIPPABLES = (new ImmutableMap.Builder<Block, Block>())
                .put(BeyondParityBlocks.SKYROOT_LOG_WALL.get(), BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get())
                .put(BeyondParityBlocks.SKYROOT_WOOD_WALL.get(), BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get())
                .build();

        /**
         * Handles modifying blocks when a {@link ItemAbility} is performed on them.
         *
         * @param accessor The {@link LevelAccessor} of the level.
         * @param pos      The {@link Block} within the level.
         * @param old      The old {@link BlockState} of the block an action is being performed on.
         * @param action   The {@link ItemAbility} being performed on the block.
         * @return The new {@link BlockState} of the block.
         * @see com.aetherteam.aether.event.listeners.abilities.ToolAbilityListener#setupToolModifications(BlockEvent.BlockToolModificationEvent)
         */
        public static BlockState setupItemAbilities(LevelAccessor accessor, BlockPos pos, BlockState old, ItemAbility action) {
            Block oldBlock = old.getBlock();
            if (action == ItemAbilities.SHOVEL_FLATTEN) {
                if (FLATTENABLES.containsKey(oldBlock)) {
                    return FLATTENABLES.get(oldBlock).withPropertiesOf(old);
                }
            } else if (action == ItemAbilities.HOE_TILL) {
                if (accessor.getBlockState(pos.above()).isAir()) {
                    if (TILLABLES.containsKey(oldBlock)) {
                        return TILLABLES.get(oldBlock).withPropertiesOf(old);
                    }
                }
            } else if (action == ItemAbilities.AXE_STRIP) {
                if (STRIPPABLES.containsKey(oldBlock)) {
                    return STRIPPABLES.get(oldBlock).withPropertiesOf(old);
                }
            }
            return old;
        }
    }
}
