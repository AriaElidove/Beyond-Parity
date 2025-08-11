package com.aetherteam.beyondparity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class BeyondParityTags {
    public static class Blocks {
        public static final TagKey<Block> LOG_WALLS = tag("log_walls");

        private static TagKey<Block> tag(String name) {
            return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(AetherBeyondParity.MODID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> LOG_WALLS = tag("log_walls");
        public static final TagKey<Item> SKYROOT_LADDER_CRAFTING = tag("skyroot_ladder_crafting");
        public static final TagKey<Item> HOLYSTONE_FURNACE_CRAFTING = tag("holystone_furnace_crafting");

        private static TagKey<Item> tag(String name) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(AetherBeyondParity.MODID, name));
        }
    }
}
