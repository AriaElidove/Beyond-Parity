package com.aetherteam.beyondparity.data;

import com.aetherteam.beyondparity.data.generators.*;
import com.aetherteam.beyondparity.data.generators.tags.BeyondParityBlockTagData;
import com.aetherteam.beyondparity.data.generators.tags.BeyondParityItemTagData;
import net.minecraft.DetectedVersion;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.util.InclusiveRange;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public class BeyondParityData {
    public static void dataSetup(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        ExistingFileHelper fileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        PackOutput packOutput = generator.getPackOutput();

        // Client Data
        generator.addProvider(event.includeClient(), new BeyondParityBlockStateData(packOutput, fileHelper));
        generator.addProvider(event.includeClient(), new BeyondParityItemModelData(packOutput, fileHelper));
        generator.addProvider(event.includeClient(), new BeyondParityLanguageData(packOutput));

        // Server Data
        generator.addProvider(event.includeServer(), new BeyondParityRecipeData(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), BeyondParityLootTableData.create(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new BeyondParityLootModifierData(packOutput, lookupProvider));
        generator.addProvider(event.includeServer(), new BeyondParityDataMapData(packOutput, lookupProvider));
        // Tags
        BeyondParityBlockTagData blockTags = new BeyondParityBlockTagData(packOutput, lookupProvider, fileHelper);
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new BeyondParityItemTagData(packOutput, lookupProvider, blockTags.contentsGetter(), fileHelper));

        // pack.mcmeta
        generator.addProvider(true, new PackMetadataGenerator(packOutput).add(PackMetadataSection.TYPE, new PackMetadataSection(
                Component.translatable("pack.aether_beyond_parity.mod.description"),
                DetectedVersion.BUILT_IN.getPackVersion(PackType.SERVER_DATA),
                Optional.of(new InclusiveRange<>(0, Integer.MAX_VALUE)))));
    }
}
