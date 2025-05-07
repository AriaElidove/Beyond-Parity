package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.Aether;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.beyondparity.BeyondParity;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.data.providers.BeyondParityBlockStateProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class BeyondParityBlockStateData extends BeyondParityBlockStateProvider {
    public BeyondParityBlockStateData(PackOutput output, ExistingFileHelper helper) {
        super(output, BeyondParity.MODID, helper);
    }

    @Override
    public void registerStatesAndModels() {
        this.enchantedVanillaGrass(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get(), Blocks.GRASS_BLOCK, Blocks.DIRT);
        this.block(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get(), "construction/");
        this.holystonePillar(BeyondParityBlocks.HOLYSTONE_HEADSTONE.get());
        this.holystonePillar(BeyondParityBlocks.HOLYSTONE_KEYSTONE.get());
        this.holystonePillar(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get());
        this.skyrootCraftingTable(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get(), AetherBlocks.SKYROOT_PLANKS.get(), "construction/", Aether.MODID);
        this.furnace(BeyondParityBlocks.HOLYSTONE_FURNACE.get());
        this.skyrootChest(BeyondParityBlocks.SKYROOT_CHEST.get());
        this.skyrootChest(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get());
        this.skyrootLadder(BeyondParityBlocks.SKYROOT_LADDER.get());
        this.skyrootChest(BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get());
        this.bars(BeyondParityBlocks.ZANITE_BARS.get());
        this.doorBlock(BeyondParityBlocks.ZANITE_DOOR.get(), this.texture(this.name(BeyondParityBlocks.ZANITE_DOOR.get()), "construction/", "_bottom"), this.texture(this.name(BeyondParityBlocks.ZANITE_DOOR.get()), "construction/", "_top"));
        this.trapdoorBlock(BeyondParityBlocks.ZANITE_TRAPDOOR.get(), this.texture(this.name(BeyondParityBlocks.ZANITE_TRAPDOOR.get()), "construction/"), false);
        this.weightedPressurePlateBlock(BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get(), ResourceLocation.fromNamespaceAndPath(Aether.MODID, "block/construction/zanite_block"));
    }
}
