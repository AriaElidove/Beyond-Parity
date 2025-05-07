package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.beyondparity.BeyondParity;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import com.aetherteam.nitrogen.data.providers.NitrogenItemModelProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class BeyondParityItemModelData extends NitrogenItemModelProvider {
    public BeyondParityItemModelData(PackOutput output, ExistingFileHelper helper) {
        super(output, BeyondParity.MODID, helper);
    }

    @Override
    protected void registerModels() {
        this.eggItem(BeyondParityItems.SKYROOT_CHEST_MIMIC_SPAWN_EGG.get());

        this.itemBlock(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get());
        this.itemBlock(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get());
        this.itemBlock(BeyondParityBlocks.HOLYSTONE_HEADSTONE.get());
        this.itemBlock(BeyondParityBlocks.HOLYSTONE_KEYSTONE.get());
        this.itemBlock(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get());
        this.itemBlock(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get());
        this.itemBlock(BeyondParityBlocks.HOLYSTONE_FURNACE.get());
        this.lookalikeBlock(BeyondParityBlocks.SKYROOT_CHEST.get(), this.mcLoc("item/chest"));
        this.lookalikeBlock(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get(), this.mcLoc("item/chest"));
        this.itemBlockFlat(BeyondParityBlocks.SKYROOT_LADDER.get(), "construction/");
        this.lookalikeBlock(BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get(), this.mcLoc("item/chest"));
        this.itemBlockFlat(BeyondParityBlocks.ZANITE_BARS.get(), "construction/");
        this.item(BeyondParityBlocks.ZANITE_DOOR.get().asItem(), "miscellaneous/");
        this.itemBlock(BeyondParityBlocks.ZANITE_TRAPDOOR.get(), "_bottom");
        this.itemBlock(BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get());
    }
}
