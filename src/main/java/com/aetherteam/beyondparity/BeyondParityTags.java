package com.aetherteam.beyondparity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class BeyondParityTags {
    public static class Items {
        public static final TagKey<Item> SKYROOT_LADDER_CRAFTING = tag("skyroot_ladder_crafting");
        public static final TagKey<Item> HOLYSTONE_FURNACE_CRAFTING = tag("holystone_furnace_crafting");

        private static TagKey<Item> tag(String name) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(BeyondParity.MODID, name));
        }
    }
}
