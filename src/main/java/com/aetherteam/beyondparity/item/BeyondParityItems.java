package com.aetherteam.beyondparity.item;

import com.aetherteam.aether.item.materials.SwetBallItem;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.entity.BeyondParityEntityTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BeyondParityItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AetherBeyondParity.MODID);

    public static final DeferredItem<Item> GOLDEN_SWET_BALL = ITEMS.register("golden_swet_ball", () -> new SwetBallItem(new Item.Properties()));
    public static final DeferredItem<SpawnEggItem> SKYROOT_CHEST_MIMIC_SPAWN_EGG = ITEMS.register("skyroot_chest_mimic_spawn_egg", () -> new DeferredSpawnEggItem(BeyondParityEntityTypes.SKYROOT_MIMIC, 0x696B51,0x47443A, new Item.Properties()));
}
