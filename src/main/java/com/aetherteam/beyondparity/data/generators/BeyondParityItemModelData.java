package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.Aether;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import com.aetherteam.nitrogen.data.providers.NitrogenItemModelProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class BeyondParityItemModelData extends NitrogenItemModelProvider {
    public BeyondParityItemModelData(PackOutput output, ExistingFileHelper helper) {
        super(output, AetherBeyondParity.MODID, helper);
    }

    @Override
    protected void registerModels() {
        this.item(BeyondParityItems.GOLDEN_SWET_BALL.get(), "materials/");
        this.eggItem(BeyondParityItems.SKYROOT_CHEST_MIMIC_SPAWN_EGG.get());

        this.itemBlock(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.itemLogWallBlock(BeyondParityBlocks.SKYROOT_LOG_WALL.get(), AetherBlocks.SKYROOT_LOG.get(), "natural/", Aether.MODID);
        this.itemLogWallBlock(BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get(), AetherBlocks.STRIPPED_SKYROOT_LOG.get(), "natural/", Aether.MODID);
        this.itemLogWallBlock(BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get(), AetherBlocks.GOLDEN_OAK_LOG.get(), AetherBlocks.SKYROOT_LOG.get(), "natural/", Aether.MODID);
        this.itemWoodWallBlock(BeyondParityBlocks.SKYROOT_WOOD_WALL.get(), AetherBlocks.SKYROOT_LOG.get(), "natural/", Aether.MODID);
        this.itemWoodWallBlock(BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get(), AetherBlocks.STRIPPED_SKYROOT_LOG.get(), "natural/", Aether.MODID);
        this.itemWoodWallBlock(BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get(), AetherBlocks.GOLDEN_OAK_LOG.get(), "natural/", Aether.MODID);
        this.itemBlock(BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.itemBlock(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get());
        this.itemBlock(BeyondParityBlocks.HOLYSTONE_HEADSTONE.get());
        this.itemBlock(BeyondParityBlocks.HOLYSTONE_KEYSTONE.get());
        this.itemBlock(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get());
        this.itemBlock(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get());
        this.itemBlock(BeyondParityBlocks.HOLYSTONE_FURNACE.get());
        this.lookalikeBlock(BeyondParityBlocks.SKYROOT_CHEST.get(), this.mcLoc("item/chest"));
        this.lookalikeBlock(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get(), this.mcLoc("item/chest"));
        this.itemBlockFlat(BeyondParityBlocks.SKYROOT_LADDER.get(), "construction/");
        this.lookalikeBlock(BeyondParityBlocks.WHITE_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.ORANGE_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.MAGENTA_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.YELLOW_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.LIME_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.PINK_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.GRAY_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.CYAN_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.PURPLE_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.BLUE_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.BROWN_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.GREEN_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.RED_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.BLACK_SKYROOT_BED.get(), this.mcLoc("item/template_bed"));
        this.lookalikeBlock(BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get(), this.mcLoc("item/chest"));
        this.itemBlockFlat(BeyondParityBlocks.ZANITE_BARS.get(), "construction/");
        this.item(BeyondParityBlocks.ZANITE_DOOR.get().asItem(), "miscellaneous/");
        this.itemBlock(BeyondParityBlocks.ZANITE_TRAPDOOR.get(), "_bottom");
        this.itemBlock(BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get());
        this.item(BeyondParityBlocks.ZANITE_CHAIN.get().asItem(), "miscellaneous/");
        this.item(BeyondParityBlocks.AMBROSIUM_LANTERN.get().asItem(), "miscellaneous/");
        this.item(BeyondParityBlocks.AMBROSIUM_CAMPFIRE.get().asItem(), "miscellaneous/");
        this.itemBlockFlat(BeyondParityBlocks.HOLYSTONE_LEVER.get(), "utility/");
        this.itemWallBlock(BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get(), "construction/");
        this.itemBlock(BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get());
        this.itemBlock(BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get());
    }
}
