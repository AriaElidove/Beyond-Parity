package com.aetherteam.beyondparity.item;

import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.aether.item.AetherCreativeTabs;
import com.aetherteam.aether.item.AetherItems;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

public class BeyondParityCreativeTabs {
    public static void buildCreativeModeTabs(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tab = event.getTabKey();
        if (tab == AetherCreativeTabs.AETHER_BUILDING_BLOCKS.getKey()) {
            event.insertAfter(new ItemStack(AetherBlocks.SKYROOT_LOG.get()), new ItemStack(BeyondParityBlocks.SKYROOT_LOG_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.STRIPPED_SKYROOT_LOG.get()), new ItemStack(BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.SKYROOT_WOOD.get()), new ItemStack(BeyondParityBlocks.SKYROOT_WOOD_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.STRIPPED_SKYROOT_WOOD.get()), new ItemStack(BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.GOLDEN_OAK_LOG.get()), new ItemStack(BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.GOLDEN_OAK_WOOD.get()), new ItemStack(BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.MOSSY_HOLYSTONE_WALL.get()), new ItemStack(BeyondParityBlocks.POLISHED_HOLYSTONE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.POLISHED_HOLYSTONE.get()), new ItemStack(BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get()), new ItemStack(BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get()), new ItemStack(BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.HOLYSTONE_BRICK_WALL.get()), new ItemStack(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get()), new ItemStack(BeyondParityBlocks.HOLYSTONE_HEADSTONE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.HOLYSTONE_HEADSTONE.get()), new ItemStack(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get()), new ItemStack(BeyondParityBlocks.HOLYSTONE_KEYSTONE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.ZANITE_BLOCK.get()), new ItemStack(BeyondParityBlocks.ZANITE_BARS.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.ZANITE_BARS.get()), new ItemStack(BeyondParityBlocks.ZANITE_DOOR.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.ZANITE_DOOR.get()), new ItemStack(BeyondParityBlocks.ZANITE_TRAPDOOR.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.ZANITE_TRAPDOOR.get()), new ItemStack(BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get()), new ItemStack(BeyondParityBlocks.ZANITE_CHAIN.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (tab == AetherCreativeTabs.AETHER_NATURAL_BLOCKS.getKey()) {
            event.insertAfter(new ItemStack(AetherBlocks.ENCHANTED_AETHER_GRASS_BLOCK.get()), new ItemStack(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.SKYROOT_LOG.get()), new ItemStack(BeyondParityBlocks.SKYROOT_LOG_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.GOLDEN_OAK_LOG.get()), new ItemStack(BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (tab == AetherCreativeTabs.AETHER_DUNGEON_BLOCKS.getKey()) {
            event.insertAfter(new ItemStack(AetherBlocks.CHEST_MIMIC.get()), new ItemStack(BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (tab == AetherCreativeTabs.AETHER_FUNCTIONAL_BLOCKS.getKey()) {
            event.insertAfter(new ItemStack(AetherBlocks.AMBROSIUM_TORCH.get()), new ItemStack(BeyondParityBlocks.AMBROSIUM_LANTERN.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.AMBROSIUM_LANTERN.get()), new ItemStack(BeyondParityBlocks.ZANITE_CHAIN.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertBefore(new ItemStack(AetherBlocks.ALTAR.get()), new ItemStack(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.INCUBATOR.get()), new ItemStack(BeyondParityBlocks.HOLYSTONE_FURNACE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.HOLYSTONE_FURNACE.get()), new ItemStack(BeyondParityBlocks.AMBROSIUM_CAMPFIRE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertBefore(new ItemStack(AetherBlocks.SKYROOT_BOOKSHELF.get()), new ItemStack(BeyondParityBlocks.SKYROOT_LADDER.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertBefore(new ItemStack(AetherBlocks.TREASURE_CHEST.get()), new ItemStack(BeyondParityBlocks.SKYROOT_CHEST.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.CHEST_MIMIC.get()), new ItemStack(BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get()), new ItemStack(BeyondParityBlocks.WHITE_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.WHITE_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.ORANGE_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.ORANGE_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.MAGENTA_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.MAGENTA_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.YELLOW_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.YELLOW_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.LIME_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.LIME_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.PINK_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.PINK_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.GRAY_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.GRAY_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.CYAN_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.CYAN_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.PURPLE_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.PURPLE_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.BLUE_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.BLUE_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.BROWN_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.BROWN_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.GREEN_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.GREEN_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.RED_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(BeyondParityBlocks.RED_SKYROOT_BED.get()), new ItemStack(BeyondParityBlocks.BLACK_SKYROOT_BED.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (tab == AetherCreativeTabs.AETHER_REDSTONE_BLOCKS.getKey()) {
            event.insertBefore(new ItemStack(AetherBlocks.SKYROOT_BUTTON.get()), new ItemStack(BeyondParityBlocks.HOLYSTONE_LEVER.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertBefore(new ItemStack(AetherBlocks.INCUBATOR.get()), new ItemStack(BeyondParityBlocks.SKYROOT_CHEST.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.INCUBATOR.get()), new ItemStack(BeyondParityBlocks.HOLYSTONE_FURNACE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertBefore(new ItemStack(BeyondParityBlocks.HOLYSTONE_FURNACE.get()), new ItemStack(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.HOLYSTONE_PRESSURE_PLATE.get()), new ItemStack(BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.SKYROOT_DOOR.get()), new ItemStack(BeyondParityBlocks.ZANITE_DOOR.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            event.insertAfter(new ItemStack(AetherBlocks.SKYROOT_TRAPDOOR.get()), new ItemStack(BeyondParityBlocks.ZANITE_TRAPDOOR.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (tab == AetherCreativeTabs.AETHER_INGREDIENTS.getKey()) {
            event.insertAfter(new ItemStack(AetherItems.SWET_BALL.get()), new ItemStack(BeyondParityItems.GOLDEN_SWET_BALL.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
        if (tab == AetherCreativeTabs.AETHER_SPAWN_EGGS.getKey()) {
            event.insertAfter(new ItemStack(AetherItems.SHEEPUFF_SPAWN_EGG.get()), new ItemStack(BeyondParityItems.SKYROOT_CHEST_MIMIC_SPAWN_EGG.get()), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }
}
