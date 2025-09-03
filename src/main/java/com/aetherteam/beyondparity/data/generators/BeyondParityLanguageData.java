package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.data.providers.AetherLanguageProvider;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.entity.BeyondParityEntityTypes;
import com.aetherteam.beyondparity.inventory.menu.BeyondParityMenuTypes;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import net.minecraft.data.PackOutput;

public class BeyondParityLanguageData extends AetherLanguageProvider {
    public BeyondParityLanguageData(PackOutput output) {
        super(output, AetherBeyondParity.MODID);
    }

    @Override
    protected void addTranslations() {
        this.addItem(BeyondParityItems.GOLDEN_SWET_BALL, "Golden Swet Ball");
        this.addItem(BeyondParityItems.SKYROOT_CHEST_MIMIC_SPAWN_EGG, "Skyroot Chest Mimic Spawn Egg");

        this.addPerItemAbilityTooltip(BeyondParityItems.GOLDEN_SWET_BALL.get(), 1,"\u00A79Ability:\u00A7r Grows Grass");
        this.addPerItemAbilityTooltip(BeyondParityItems.GOLDEN_SWET_BALL.get(), 2,"\u00A73Use:\u00A7r Right-Click Block");

        this.addBlock(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK, "Enchanted Grass Block");
        this.addBlock(BeyondParityBlocks.SKYROOT_LOG_WALL, "Skyroot Log Wall");
        this.addBlock(BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL, "Stripped Skyroot Log Wall");
        this.addBlock(BeyondParityBlocks.GOLDEN_OAK_LOG_WALL, "Golden Oak Log Wall");
        this.addBlock(BeyondParityBlocks.SKYROOT_WOOD_WALL, "Skyroot Wood Wall");
        this.addBlock(BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL, "Stripped Skyroot Wood Wall");
        this.addBlock(BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL, "Golden Oak Wood Wall");
        this.addBlock(BeyondParityBlocks.POLISHED_HOLYSTONE, "Polished Holystone");
        this.addBlock(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS, "Chiseled Holystone Bricks");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_HEADSTONE, "Holystone Headstone");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_KEYSTONE, "Holystone Keystone");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT, "Holystone Highlight");
        this.addBlock(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE, "Skyroot Crafting Table");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_FURNACE, "Holystone Furnace");
        this.addBlock(BeyondParityBlocks.SKYROOT_CHEST, "Skyroot Chest");
        this.addBlock(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST, "Skyroot Trapped Chest");
        this.addBlock(BeyondParityBlocks.SKYROOT_LADDER, "Skyroot Ladder");
        this.addBlock(BeyondParityBlocks.WHITE_SKYROOT_BED, "White Skyroot Bed");
        this.addBlock(BeyondParityBlocks.ORANGE_SKYROOT_BED, "Orange Skyroot Bed");
        this.addBlock(BeyondParityBlocks.MAGENTA_SKYROOT_BED, "Magenta Skyroot Bed");
        this.addBlock(BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED, "Light Blue Skyroot Bed");
        this.addBlock(BeyondParityBlocks.YELLOW_SKYROOT_BED, "Yellow Skyroot Bed");
        this.addBlock(BeyondParityBlocks.LIME_SKYROOT_BED, "Lime Skyroot Bed");
        this.addBlock(BeyondParityBlocks.PINK_SKYROOT_BED, "Pink Skyroot Bed");
        this.addBlock(BeyondParityBlocks.GRAY_SKYROOT_BED, "Gray Skyroot Bed");
        this.addBlock(BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED, "Light Gray Skyroot Bed");
        this.addBlock(BeyondParityBlocks.CYAN_SKYROOT_BED, "Cyan Skyroot Bed");
        this.addBlock(BeyondParityBlocks.PURPLE_SKYROOT_BED, "Purple Skyroot Bed");
        this.addBlock(BeyondParityBlocks.BLUE_SKYROOT_BED, "Blue Skyroot Bed");
        this.addBlock(BeyondParityBlocks.BROWN_SKYROOT_BED, "Brown Skyroot Bed");
        this.addBlock(BeyondParityBlocks.GREEN_SKYROOT_BED, "Green Skyroot Bed");
        this.addBlock(BeyondParityBlocks.RED_SKYROOT_BED, "Red Skyroot Bed");
        this.addBlock(BeyondParityBlocks.BLACK_SKYROOT_BED, "Black Skyroot Bed");
        this.addBlock(BeyondParityBlocks.SKYROOT_CHEST_MIMIC, "Skyroot Chest Mimic");
        this.addBlock(BeyondParityBlocks.ZANITE_BARS, "Zanite Bars");
        this.addBlock(BeyondParityBlocks.ZANITE_DOOR, "Zanite Door");
        this.addBlock(BeyondParityBlocks.ZANITE_TRAPDOOR, "Zanite Trapdoor");
        this.addBlock(BeyondParityBlocks.ZANITE_PRESSURE_PLATE, "Zanite Pressure Plate");
        this.addBlock(BeyondParityBlocks.ZANITE_CHAIN, "Zanite Chain");
        this.addBlock(BeyondParityBlocks.AMBROSIUM_LANTERN, "Ambrosium Lantern");
        this.addBlock(BeyondParityBlocks.AMBROSIUM_CAMPFIRE, "Ambrosium Campfire");
        this.addBlock(BeyondParityBlocks.HOLYSTONE_LEVER, "Holystone Lever");
        this.addBlock(BeyondParityBlocks.POLISHED_HOLYSTONE_WALL, "Polished Holystone Wall");
        this.addBlock(BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS, "Polished Holystone Stairs");
        this.addBlock(BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB, "Polished Holystone Slab");

        this.addEntityType(BeyondParityEntityTypes.SKYROOT_MIMIC, "Skyroot Mimic");

        this.addContainerType(BeyondParityMenuTypes.HOLYSTONE_FURNACE, "Holystone Furnace");

        this.addLore(BeyondParityItems.GOLDEN_SWET_BALL, "A gooey orb that is dropped from Golden Swets. It can be used to fertilize soil. Another use is to put it alongside String to make a Lead.");
        this.addLore(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK, "A Grass Block that has been enchanted to allow for increasing harvest rates of Blue Berries.");
        this.addLore(BeyondParityBlocks.SKYROOT_LOG_WALL, "Crafted from Skyroot Logs. Can be used for decorative enclosures and defenses. Great for keeping nasty intruders away!");
        this.addLore(BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL, "Crafted from Stripped Skyroot Logs. Can be used for decorative enclosures and defenses. Great for keeping nasty intruders away!");
        this.addLore(BeyondParityBlocks.GOLDEN_OAK_LOG_WALL, "Crafted from Golden Oak Logs. Can be used for decorative enclosures and defenses. Great for keeping nasty intruders away!");
        this.addLore(BeyondParityBlocks.SKYROOT_WOOD_WALL, "Crafted from Skyroot Wood. Can be used for decorative enclosures and defenses. Great for keeping nasty intruders away!");
        this.addLore(BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL, "Crafted from Stripped Skyroot Wood. Can be used for decorative enclosures and defenses. Great for keeping nasty intruders away!");
        this.addLore(BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL, "Crafted from Golden Oak Wood. Can be used for decorative enclosures and defenses. Great for keeping nasty intruders away!");
        this.addLore(BeyondParityBlocks.POLISHED_HOLYSTONE, "This Holystone has been polished to a shine, making for a pleasant flooring option.");
        this.addLore(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS, "A decorative variant of Holystone Bricks. A cloud symbol is carved into every face of this block.");
        this.addLore(BeyondParityBlocks.HOLYSTONE_HEADSTONE, "A decorative variant of Holystone Bricks that can be oriented directionally. The top has rounded carvings resembling a Valkyrie.");
        this.addLore(BeyondParityBlocks.HOLYSTONE_KEYSTONE, "A decorative variant of Holystone Bricks that can be oriented directionally. Useful for bases or arches in your builds.");
        this.addLore(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT, "A decorative variant of Holystone Bricks that can be oriented directionally. This block can work for adding variation and accenting among other bricks.");
        this.addLore(BeyondParityBlocks.ZANITE_BARS, "Crafted from Zanite Gemstones, these robust bars are both ornate and intimidating, keeping even the most dangerous enemies out—or in.");
        this.addLore(BeyondParityBlocks.ZANITE_DOOR, "Crafted from Zanite Gemstones. This intricate door, which can only be opened by Redstone, helps keep your buildings safe, even from other players.");
        this.addLore(BeyondParityBlocks.ZANITE_TRAPDOOR, "Crafted from Zanite Gemstones. This trapdoor, which can only be opened by Redstone, is a surefire way to protect your mines from any unwanted intruders, even other players.");
        this.addLore(BeyondParityBlocks.ZANITE_PRESSURE_PLATE, "Crafted from Zanite Gemstones, this pressure plate can only be activated by Players.");
        this.addLore(BeyondParityBlocks.ZANITE_CHAIN, "A royal chain fashioned from Zanite Gemstones. It makes for an elegant decoration and a seamless place to hang Ambrosium Lanterns.");
        this.addLore(BeyondParityBlocks.AMBROSIUM_LANTERN, "This decorative light made by slotting an Ambrosium Torch in a Zanite cage can be placed on the floor or hung from ceilings or chains.");
        this.addLore(BeyondParityBlocks.AMBROSIUM_CAMPFIRE, "Crafting an Ambrosium Shard with logs and sticks makes this comforting Campfire, perfect for indoors and outdoors alike. It can even be used to cook food!");
        this.addLore(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE, "A workbench made of Skyroot, capable of crafting anything you might need.");
        this.addLore(BeyondParityBlocks.HOLYSTONE_FURNACE, "A furnace constructed from Holystone. This can be used to cook both ores and food while surviving in the Aether.");
        this.addLore(BeyondParityBlocks.SKYROOT_CHEST, "A Skyroot container that can be used to store all the goods you collect on your adventures.");
        this.addLore(BeyondParityBlocks.SKYROOT_LADDER, "A Skyroot Ladder. Handy for vertical travel.");
        this.addLore(BeyondParityBlocks.HOLYSTONE_LEVER, "These levers, made with materials native to the Aether, are useful for toggling Redstone power on-demand.");
        this.addLore(BeyondParityBlocks.WHITE_SKYROOT_BED, "Crafted with White Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.ORANGE_SKYROOT_BED, "Crafted with Orange Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.MAGENTA_SKYROOT_BED, "Crafted with Magenta Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED, "Crafted with Light Blue Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.YELLOW_SKYROOT_BED, "Crafted with Yellow Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.LIME_SKYROOT_BED, "Crafted with Lime Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.PINK_SKYROOT_BED, "Crafted with Pink Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.GRAY_SKYROOT_BED, "Crafted with Gray Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED, "Crafted with Light Gray Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.CYAN_SKYROOT_BED, "Crafted with Cyan Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.PURPLE_SKYROOT_BED, "Crafted with Purple Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.BLUE_SKYROOT_BED, "Crafted with Blue Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.BROWN_SKYROOT_BED, "Crafted with Brown Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.GREEN_SKYROOT_BED, "Crafted with Green Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.RED_SKYROOT_BED, "Crafted with Red Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.BLACK_SKYROOT_BED, "Crafted with Black Wool and Skyroot Planks. You can only sleep at night to skip nighttime, but during the day you can set your respawn point in the Aether. You cannot sleep while monsters are nearby.");
        this.addLore(BeyondParityBlocks.SKYROOT_CHEST_MIMIC, "It may look like a normal Skyroot Chest, but it really isn't. As soon as you right-click on it, a Chest Mimic will pop out! These appear in Bronze and Silver Dungeons.");
        this.addLore(BeyondParityBlocks.POLISHED_HOLYSTONE_WALL, "Crafted from Polished Holystone. Can be used for decorative enclosures and defenses. Great for keeping nasty intruders away!");
        this.addLore(BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS, "Crafted from Polished Holystone. Stairs are useful for adding verticality to builds and are often used for decoration too!");
        this.addLore(BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB, "Crafted from Polished Holystone. Slabs are half blocks, versatile for decoration and smooth slopes. Try adding some to a building's roofing!");

        this.addPackTitle("classic", "Beyond Parity Classic");

        this.addPackDescription("mod", "The Aether: Beyond Parity Resources");
        this.addPackDescription("classic", "The classic feeling of Beyond Parity");
    }
}
