package com.aetherteam.beyondparity.data.generators.tags;

import com.aetherteam.aether.AetherTags;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.BeyondParityTags;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class BeyondParityBlockTagData extends BlockTagsProvider {
    public BeyondParityBlockTagData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, @Nullable ExistingFileHelper helper) {
        super(output, registries, AetherBeyondParity.MODID, helper);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        // Beyond Parity
        this.tag(BeyondParityTags.Blocks.LOG_WALLS).add(
                BeyondParityBlocks.SKYROOT_LOG_WALL.get(),
                BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get(),
                BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get(),
                BeyondParityBlocks.SKYROOT_WOOD_WALL.get(),
                BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get(),
                BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get());

        // Aether
        this.tag(AetherTags.Blocks.TREATED_AS_VANILLA_BLOCK).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(AetherTags.Blocks.ENCHANTED_GRASS).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(AetherTags.Blocks.NON_BRONZE_DUNGEON_REPLACEABLE).add(
                BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get()
        );
        this.tag(AetherTags.Blocks.TREATED_AS_AETHER_BLOCK).add(
                BeyondParityBlocks.SKYROOT_LOG_WALL.get(),
                BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get(),
                BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get(),
                BeyondParityBlocks.SKYROOT_WOOD_WALL.get(),
                BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get(),
                BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE.get(),
                BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get(),
                BeyondParityBlocks.HOLYSTONE_HEADSTONE.get(),
                BeyondParityBlocks.HOLYSTONE_KEYSTONE.get(),
                BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get(),
                BeyondParityBlocks.ZANITE_BARS.get(),
                BeyondParityBlocks.ZANITE_DOOR.get(),
                BeyondParityBlocks.ZANITE_TRAPDOOR.get(),
                BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get(),
                BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get(),
                BeyondParityBlocks.HOLYSTONE_FURNACE.get(),
                BeyondParityBlocks.SKYROOT_CHEST.get(),
                BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get(),
                BeyondParityBlocks.SKYROOT_LADDER.get(),
                BeyondParityBlocks.WHITE_SKYROOT_BED.get(),
                BeyondParityBlocks.ORANGE_SKYROOT_BED.get(),
                BeyondParityBlocks.MAGENTA_SKYROOT_BED.get(),
                BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get(),
                BeyondParityBlocks.YELLOW_SKYROOT_BED.get(),
                BeyondParityBlocks.LIME_SKYROOT_BED.get(),
                BeyondParityBlocks.PINK_SKYROOT_BED.get(),
                BeyondParityBlocks.GRAY_SKYROOT_BED.get(),
                BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get(),
                BeyondParityBlocks.CYAN_SKYROOT_BED.get(),
                BeyondParityBlocks.PURPLE_SKYROOT_BED.get(),
                BeyondParityBlocks.BLUE_SKYROOT_BED.get(),
                BeyondParityBlocks.BROWN_SKYROOT_BED.get(),
                BeyondParityBlocks.GREEN_SKYROOT_BED.get(),
                BeyondParityBlocks.RED_SKYROOT_BED.get(),
                BeyondParityBlocks.BLACK_SKYROOT_BED.get(),
                BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get(),
                BeyondParityBlocks.ZANITE_CHAIN.get(),
                BeyondParityBlocks.AMBROSIUM_LANTERN.get());

        // Vanilla
        this.tag(BlockTags.DIRT).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(BlockTags.ENDERMAN_HOLDABLE).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(BlockTags.VALID_SPAWN).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(BlockTags.BAMBOO_PLANTABLE_ON).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(BlockTags.LOGS_THAT_BURN).addTag(BeyondParityTags.Blocks.LOG_WALLS);
        this.tag(BlockTags.LOGS).addTag(BeyondParityTags.Blocks.LOG_WALLS);
        this.tag(BlockTags.CLIMBABLE).add(
                BeyondParityBlocks.SKYROOT_LADDER.get());
        this.tag(BlockTags.DOORS).add(
                BeyondParityBlocks.ZANITE_DOOR.get());
        this.tag(BlockTags.TRAPDOORS).add(
                BeyondParityBlocks.ZANITE_TRAPDOOR.get());
        this.tag(BlockTags.PRESSURE_PLATES).add(
                BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get());
        this.tag(BlockTags.STAIRS).add(
                BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get());
        this.tag(BlockTags.SLABS).add(
                BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get());
        this.tag(BlockTags.WALLS).add(
                BeyondParityBlocks.SKYROOT_LOG_WALL.get(),
                BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get(),
                BeyondParityBlocks.SKYROOT_WOOD_WALL.get(),
                BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get(),
                BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get(),
                BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get());
        this.tag(BlockTags.BEDS).add(
                BeyondParityBlocks.WHITE_SKYROOT_BED.get(),
                BeyondParityBlocks.ORANGE_SKYROOT_BED.get(),
                BeyondParityBlocks.MAGENTA_SKYROOT_BED.get(),
                BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get(),
                BeyondParityBlocks.YELLOW_SKYROOT_BED.get(),
                BeyondParityBlocks.LIME_SKYROOT_BED.get(),
                BeyondParityBlocks.PINK_SKYROOT_BED.get(),
                BeyondParityBlocks.GRAY_SKYROOT_BED.get(),
                BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get(),
                BeyondParityBlocks.CYAN_SKYROOT_BED.get(),
                BeyondParityBlocks.PURPLE_SKYROOT_BED.get(),
                BeyondParityBlocks.BLUE_SKYROOT_BED.get(),
                BeyondParityBlocks.BROWN_SKYROOT_BED.get(),
                BeyondParityBlocks.GREEN_SKYROOT_BED.get(),
                BeyondParityBlocks.RED_SKYROOT_BED.get(),
                BeyondParityBlocks.BLACK_SKYROOT_BED.get());
        this.tag(BlockTags.CAMPFIRES).add(BeyondParityBlocks.AMBROSIUM_CAMPFIRE.get());
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                BeyondParityBlocks.HOLYSTONE_FURNACE.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE.get(),
                BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get(),
                BeyondParityBlocks.HOLYSTONE_HEADSTONE.get(),
                BeyondParityBlocks.HOLYSTONE_KEYSTONE.get(),
                BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get(),
                BeyondParityBlocks.ZANITE_DOOR.get(),
                BeyondParityBlocks.ZANITE_TRAPDOOR.get(),
                BeyondParityBlocks.ZANITE_BARS.get(),
                BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get(),
                BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get(),
                BeyondParityBlocks.ZANITE_CHAIN.get(),
                BeyondParityBlocks.AMBROSIUM_LANTERN.get());
        this.tag(BlockTags.MINEABLE_WITH_SHOVEL).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(BlockTags.MINEABLE_WITH_AXE).add(
                BeyondParityBlocks.SKYROOT_LOG_WALL.get(),
                BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get(),
                BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get(),
                BeyondParityBlocks.SKYROOT_WOOD_WALL.get(),
                BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get(),
                BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get(),
                BeyondParityBlocks.AMBROSIUM_CAMPFIRE.get(),
                BeyondParityBlocks.SKYROOT_CHEST.get(),
                BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get(),
                BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get(),
                BeyondParityBlocks.SKYROOT_LADDER.get(),
                BeyondParityBlocks.WHITE_SKYROOT_BED.get(),
                BeyondParityBlocks.ORANGE_SKYROOT_BED.get(),
                BeyondParityBlocks.MAGENTA_SKYROOT_BED.get(),
                BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get(),
                BeyondParityBlocks.YELLOW_SKYROOT_BED.get(),
                BeyondParityBlocks.LIME_SKYROOT_BED.get(),
                BeyondParityBlocks.PINK_SKYROOT_BED.get(),
                BeyondParityBlocks.GRAY_SKYROOT_BED.get(),
                BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get(),
                BeyondParityBlocks.CYAN_SKYROOT_BED.get(),
                BeyondParityBlocks.PURPLE_SKYROOT_BED.get(),
                BeyondParityBlocks.BLUE_SKYROOT_BED.get(),
                BeyondParityBlocks.BROWN_SKYROOT_BED.get(),
                BeyondParityBlocks.GREEN_SKYROOT_BED.get(),
                BeyondParityBlocks.RED_SKYROOT_BED.get(),
                BeyondParityBlocks.BLACK_SKYROOT_BED.get(),
                BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get());
        this.tag(BlockTags.CONVERTABLE_TO_MUD).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(BlockTags.SCULK_REPLACEABLE).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(BlockTags.SNIFFER_DIGGABLE_BLOCK).add(
                BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.tag(BlockTags.SNAPS_GOAT_HORN).addTag(BeyondParityTags.Blocks.LOG_WALLS);

        // Forge
        this.tag(Tags.Blocks.CHESTS_WOODEN).add(
                BeyondParityBlocks.SKYROOT_CHEST.get(),
                BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get());
        this.tag(Tags.Blocks.CHESTS_TRAPPED).add(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get());
    }
}
