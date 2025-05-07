package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.data.providers.AetherLanguageProvider;
import com.aetherteam.beyondparity.BeyondParity;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.inventory.menu.BeyondParityMenuTypes;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import net.minecraft.data.PackOutput;

public class BeyondParityLanguageData extends AetherLanguageProvider {
    public BeyondParityLanguageData(PackOutput output) {
        super(output, BeyondParity.MODID);
    }

    @Override
    protected void addTranslations() {
        this.addItem(BeyondParityItems.SKYROOT_CHEST_MIMIC_SPAWN_EGG, "Skyroot Chest Mimic Spawn Egg");

        this.addBlock(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK, "Enchanted Grass Block");
        this.addBlock(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS, "Chiseled Holystone Bricks");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_HEADSTONE, "Holystone Headstone");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_KEYSTONE, "Holystone Keystone");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT, "Holystone Highlight");
        this.addBlock(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE, "Skyroot Crafting Table");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_FURNACE, "Holystone Furnace");
        this.addBlock(BeyondParityBlocks.SKYROOT_CHEST, "Skyroot Chest");
        this.addBlock(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST, "Skyroot Trapped Chest");
        this.addBlock(BeyondParityBlocks.SKYROOT_LADDER, "Skyroot Ladder");
        this.addBlock(BeyondParityBlocks.SKYROOT_CHEST_MIMIC, "Skyroot Chest Mimic");
        this.addBlock(BeyondParityBlocks.ZANITE_BARS, "Zanite Bars");
        this.addBlock(BeyondParityBlocks.ZANITE_DOOR, "Zanite Door");
        this.addBlock(BeyondParityBlocks.ZANITE_TRAPDOOR, "Zanite Trapdoor");
        this.addBlock(BeyondParityBlocks.ZANITE_PRESSURE_PLATE, "Zanite Pressure Plate");

        this.addContainerType(BeyondParityMenuTypes.HOLYSTONE_FURNACE, "Holystone Furnace");

        this.addLore(BeyondParityBlocks.HOLYSTONE_HEADSTONE, "");
        this.addLore(BeyondParityBlocks.HOLYSTONE_KEYSTONE, "");
        this.addLore(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT, "");
        this.addLore(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE, "A workbench made of Skyroot, capable of crafting anything you might need.");
        this.addLore(BeyondParityBlocks.HOLYSTONE_FURNACE, "A furnace constructed from Holystone. This can be used to cook both ores and food while surviving in the Aether.");
        this.addLore(BeyondParityBlocks.SKYROOT_CHEST, "A Skyroot container that can be used to store all the goods you collect on your adventures.");
        this.addLore(BeyondParityBlocks.SKYROOT_LADDER, "A Skyroot ladder. Handy for vertical travel.");
        this.addLore(BeyondParityBlocks.SKYROOT_CHEST_MIMIC, "It may look like a normal Skyroot Chest, but it really isn't. As soon as you right-click on it, a Chest Mimic will pop out! These appear in Bronze and Silver Dungeons.");

        this.addPackDescription("mod", "The Aether: Beyond Parity Resources");
    }
}
