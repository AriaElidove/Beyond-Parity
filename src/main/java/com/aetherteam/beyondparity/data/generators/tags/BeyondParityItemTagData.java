package com.aetherteam.beyondparity.data.generators.tags;

import com.aetherteam.aether.AetherTags;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.BeyondParityTags;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class BeyondParityItemTagData extends ItemTagsProvider {
    public BeyondParityItemTagData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper helper) {
        super(output, registries, blockTags, AetherBeyondParity.MODID, helper);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        // Beyond Parity
        this.copy(BeyondParityTags.Blocks.LOG_WALLS, BeyondParityTags.Items.LOG_WALLS);

        this.tag(BeyondParityTags.Items.SKYROOT_LADDER_CRAFTING).addTag(
                AetherTags.Items.SKYROOT_STICKS);
        this.tag(BeyondParityTags.Items.HOLYSTONE_FURNACE_CRAFTING).add(
                AetherBlocks.HOLYSTONE.get().asItem());

        // Aether
        this.tag(AetherTags.Items.SWET_BALLS).add(BeyondParityItems.GOLDEN_SWET_BALL.get());
        this.tag(AetherTags.Items.CRAFTS_SKYROOT_PLANKS).add(
                BeyondParityBlocks.SKYROOT_LOG_WALL.get().asItem(),
                BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get().asItem(),
                BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get().asItem(),
                BeyondParityBlocks.SKYROOT_WOOD_WALL.get().asItem(),
                BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get().asItem(),
                BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get().asItem());

        // Vanilla
        this.tag(ItemTags.LOGS_THAT_BURN).addTag( // Charcoal Recipes
                BeyondParityTags.Items.LOG_WALLS);
        this.tag(ItemTags.STAIRS).add(
                BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get().asItem());
        this.tag(ItemTags.SLABS).add(
                BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get().asItem());
        this.tag(ItemTags.WALLS).add(
                BeyondParityBlocks.SKYROOT_LOG_WALL.get().asItem(),
                BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get().asItem(),
                BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get().asItem(),
                BeyondParityBlocks.SKYROOT_WOOD_WALL.get().asItem(),
                BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get().asItem(),
                BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get().asItem(),
                BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get().asItem());
        this.tag(ItemTags.BEDS).add(
                BeyondParityBlocks.WHITE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.ORANGE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.MAGENTA_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.YELLOW_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.LIME_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.PINK_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.GRAY_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.CYAN_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.PURPLE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.BLUE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.BROWN_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.GREEN_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.RED_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.BLACK_SKYROOT_BED.get().asItem());

        // Forge
        this.tag(Tags.Items.CHESTS_WOODEN).add(
                BeyondParityBlocks.SKYROOT_CHEST.get().asItem(),
                BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get().asItem());
        this.tag(Tags.Items.CHESTS_TRAPPED).add(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get().asItem());
    }
}
