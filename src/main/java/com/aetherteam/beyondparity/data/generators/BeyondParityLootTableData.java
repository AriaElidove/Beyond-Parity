package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.beyondparity.data.generators.loot.BeyondParityBlockLoot;
import com.aetherteam.beyondparity.data.generators.loot.BeyondParityEntityLoot;
import com.aetherteam.beyondparity.loot.BeyondParityLoot;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class BeyondParityLootTableData {
    public static LootTableProvider create(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        return new LootTableProvider(output, BeyondParityLoot.IMMUTABLE_LOOT_TABLES, List.of(
                new LootTableProvider.SubProviderEntry(BeyondParityBlockLoot::new, LootContextParamSets.BLOCK),
                new LootTableProvider.SubProviderEntry(BeyondParityEntityLoot::new, LootContextParamSets.ENTITY)
        ), registries);
    }
}
