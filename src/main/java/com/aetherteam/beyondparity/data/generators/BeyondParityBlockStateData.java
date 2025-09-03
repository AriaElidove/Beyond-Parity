package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.Aether;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.data.providers.BeyondParityBlockStateProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.client.model.generators.ModelBuilder;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class BeyondParityBlockStateData extends BeyondParityBlockStateProvider {
    public BeyondParityBlockStateData(PackOutput output, ExistingFileHelper helper) {
        super(output, AetherBeyondParity.MODID, helper);
    }

    @Override
    public void registerStatesAndModels() {
        this.enchantedVanillaGrass(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get(), Blocks.GRASS_BLOCK, Blocks.DIRT);
        this.makeLogWalls();
        this.block(BeyondParityBlocks.POLISHED_HOLYSTONE.get(), "construction/");
        this.block(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get(), "construction/");
        this.holystonePillar(BeyondParityBlocks.HOLYSTONE_HEADSTONE.get());
        this.holystonePillar(BeyondParityBlocks.HOLYSTONE_KEYSTONE.get());
        this.holystonePillar(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get());
        this.skyrootCraftingTable(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get(), AetherBlocks.SKYROOT_PLANKS.get(), "construction/", Aether.MODID);
        this.furnace(BeyondParityBlocks.HOLYSTONE_FURNACE.get());
        this.skyrootChest(BeyondParityBlocks.SKYROOT_CHEST.get());
        this.skyrootChest(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get());
        this.skyrootLadder(BeyondParityBlocks.SKYROOT_LADDER.get());
        this.bed(BeyondParityBlocks.WHITE_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.ORANGE_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.MAGENTA_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.YELLOW_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.LIME_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.PINK_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.GRAY_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.CYAN_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.PURPLE_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.BLUE_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.BROWN_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.GREEN_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.RED_SKYROOT_BED.get());
        this.bed(BeyondParityBlocks.BLACK_SKYROOT_BED.get());
        this.skyrootChest(BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get());
        this.bars(BeyondParityBlocks.ZANITE_BARS.get());
        this.doorBlock(BeyondParityBlocks.ZANITE_DOOR.get(), this.texture(this.name(BeyondParityBlocks.ZANITE_DOOR.get()), "construction/", "_bottom"), this.texture(this.name(BeyondParityBlocks.ZANITE_DOOR.get()), "construction/", "_top"));
        this.trapdoorBlock(BeyondParityBlocks.ZANITE_TRAPDOOR.get(), this.texture(this.name(BeyondParityBlocks.ZANITE_TRAPDOOR.get()), "construction/"), false);
        this.pressurePlateBlock(BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get(), ResourceLocation.fromNamespaceAndPath(Aether.MODID, "block/construction/zanite_block"));
        this.chain(BeyondParityBlocks.ZANITE_CHAIN.get());
        this.lantern(BeyondParityBlocks.AMBROSIUM_LANTERN.get());
        this.campfire(BeyondParityBlocks.AMBROSIUM_CAMPFIRE.get());
        this.lever(BeyondParityBlocks.HOLYSTONE_LEVER.get());
        this.wallBlock(BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get(), "construction/");
        this.stairs(BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get(), "construction/");
        this.slab(BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get(), "construction/");
    }

    private void makeLogWalls() {
        ModelFile postBig = this.makeWallPostModel(4, 16, "wooden_post_big");
        ModelFile postShort = this.makeWallPostModel(3, 14, "wooden_post_short");
        ModelFile postTall = this.makeWallPostModel(3, 16, "wooden_post_tall");

        ModelFile side = this.makeWallSideModel(5, 14, "wooden_side", ModelBuilder.FaceRotation.CLOCKWISE_90, 0, 5);
        ModelFile sideAlt = this.makeWallSideModel(5, 14, "wooden_side_alt", ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90, 11, 16);
        ModelFile sideTall = this.makeWallSideModel(5, 16, "wooden_side_tall", ModelBuilder.FaceRotation.CLOCKWISE_90, 0, 5);
        ModelFile sideTallAlt = this.makeWallSideModel(5, 16, "wooden_side_tall_alt", ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90, 11, 16);

        ModelFile sideShort = this.makeWallSideModel(4, 14, "wooden_side_short", ModelBuilder.FaceRotation.CLOCKWISE_90, 0, 4);
        ModelFile sideAltShort = this.makeWallSideModel(4, 14, "wooden_side_alt_short", ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90, 12, 16);
        ModelFile sideTallShort = this.makeWallSideModel(4, 16, "wooden_side_tall_short", ModelBuilder.FaceRotation.CLOCKWISE_90, 0, 4);
        ModelFile sideTallAltShort = this.makeWallSideModel(4, 16, "wooden_side_tall_alt_short", ModelBuilder.FaceRotation.COUNTERCLOCKWISE_90, 12, 16);

        this.logWallBlock(BeyondParityBlocks.SKYROOT_LOG_WALL.get(), AetherBlocks.SKYROOT_LOG.get(), "natural/", Aether.MODID, true, postBig, postShort, postTall, side, sideAlt, sideTall, sideTallAlt, sideShort, sideAltShort, sideTallShort, sideTallAltShort);
        this.logWallBlock(BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get(), AetherBlocks.STRIPPED_SKYROOT_LOG.get(), "natural/", Aether.MODID, true, postBig, postShort, postTall, side, sideAlt, sideTall, sideTallAlt, sideShort, sideAltShort, sideTallShort, sideTallAltShort);
        this.logWallBlock(BeyondParityBlocks.SKYROOT_WOOD_WALL.get(), AetherBlocks.SKYROOT_LOG.get(), "natural/", Aether.MODID, false, postBig, postShort, postTall, side, sideAlt, sideTall, sideTallAlt, sideShort, sideAltShort, sideTallShort, sideTallAltShort);
        this.logWallBlock(BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get(), AetherBlocks.STRIPPED_SKYROOT_LOG.get(), "natural/", Aether.MODID, false, postBig, postShort, postTall, side, sideAlt, sideTall, sideTallAlt, sideShort, sideAltShort, sideTallShort, sideTallAltShort);
        this.logWallBlockTop(BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get(), AetherBlocks.GOLDEN_OAK_LOG.get(), AetherBlocks.SKYROOT_LOG.get(), "natural/", Aether.MODID, true, postBig, postShort, postTall, side, sideAlt, sideTall, sideTallAlt, sideShort, sideAltShort, sideTallShort, sideTallAltShort);
        this.logWallBlock(BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get(), AetherBlocks.GOLDEN_OAK_LOG.get(), "natural/", Aether.MODID, false, postBig, postShort, postTall, side, sideAlt, sideTall, sideTallAlt, sideShort, sideAltShort, sideTallShort, sideTallAltShort);
    }
}
