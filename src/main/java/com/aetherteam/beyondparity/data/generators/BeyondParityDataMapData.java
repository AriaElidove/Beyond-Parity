package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class BeyondParityDataMapData extends DataMapProvider {
    public BeyondParityDataMapData(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider);
    }

    @Override
    protected void gather() {
        var fuels = this.builder(NeoForgeDataMaps.FURNACE_FUELS);
        fuels.add(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.asItem().builtInRegistryHolder(), new FurnaceFuel(300), false);
        fuels.add(BeyondParityBlocks.SKYROOT_LADDER.asItem().builtInRegistryHolder(), new FurnaceFuel(300), false);
    }
}
