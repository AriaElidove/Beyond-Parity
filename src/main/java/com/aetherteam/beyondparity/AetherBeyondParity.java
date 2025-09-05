package com.aetherteam.beyondparity;

import com.aetherteam.aether.Aether;
import com.aetherteam.aether.world.structurepiece.AetherStructurePieceTypes;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.blockentity.BeyondParityBlockEntityTypes;
import com.aetherteam.beyondparity.data.BeyondParityData;
import com.aetherteam.beyondparity.entity.BeyondParityEntityTypes;
import com.aetherteam.beyondparity.event.listeners.ToolAbilityListener;
import com.aetherteam.beyondparity.inventory.menu.BeyondParityMenuTypes;
import com.aetherteam.beyondparity.item.BeyondParityCreativeTabs;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import com.aetherteam.beyondparity.mixin.BeyondParityMixinHooks;
import com.mojang.logging.LogUtils;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.flag.FeatureFlagSet;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@Mod(AetherBeyondParity.MODID)
public class AetherBeyondParity {
    public static final String MODID = "aether_beyond_parity";
    public static final Logger LOGGER = LogUtils.getLogger();

    public AetherBeyondParity(ModContainer mod, IEventBus bus) {
        bus.addListener(this::commonSetup);
        bus.addListener(BeyondParityData::dataSetup);
        bus.addListener(this::packSetup);

        bus.addListener(BeyondParityCreativeTabs::buildCreativeModeTabs);

        BeyondParityEntityTypes.listen(bus);

        this.eventSetup(NeoForge.EVENT_BUS);

        DeferredRegister<?>[] registers = {
                BeyondParityBlocks.BLOCKS,
                BeyondParityItems.ITEMS,
                BeyondParityEntityTypes.ENTITY_TYPES,
                BeyondParityMenuTypes.MENU_TYPES,
                BeyondParityBlockEntityTypes.BLOCK_ENTITY_TYPES
        };

        for (DeferredRegister<?> register : registers) {
            register.register(bus);
        }
    }

    public void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            BeyondParityBlocks.registerFlammability();

            BeyondParityMixinHooks.ROOMS_TO_REPLACE_CHESTS_IN.add(AetherStructurePieceTypes.SILVER_DUNGEON_ROOM.get());
            BeyondParityMixinHooks.ROOMS_TO_REPLACE_CHESTS_IN.add(AetherStructurePieceTypes.BRONZE_DUNGEON_ROOM.get());
        });
    }

    public void packSetup(AddPackFindersEvent event) {
        // Resource Packs
        this.setupClassicPack(event);
        this.setupTooltipsPack(event);
        this.setupAssetOverridePack(event);

        // Data Packs
        this.setupDataOverridePack(event);
    }

    /**
     * A built-in resource pack for programmer art.
     */
    private void setupClassicPack(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            Path resourcePath = ModList.get().getModFileById(AetherBeyondParity.MODID).getFile().findResource("packs/classic");
            PackMetadataSection metadata = new PackMetadataSection(Component.translatable("pack.aether_beyond_parity.classic.description"), SharedConstants.getCurrentVersion().getPackVersion(PackType.CLIENT_RESOURCES));
            event.addRepositorySource((source) ->
                    source.accept(new Pack(
                                    new PackLocationInfo("builtin/beyond_parity_classic", Component.translatable("pack.aether_beyond_parity.classic.title"), PackSource.BUILT_IN, Optional.empty()),
                                    new PathPackResources.PathResourcesSupplier(resourcePath),
                                    new Pack.Metadata(metadata.description(), PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of(), false),
                                    new PackSelectionConfig(false, Pack.Position.TOP, false)
                            )
                    ));
        }
    }

    /**
     * A built-in resource pack to include ability tooltips for items.<br><br>
     */
    private void setupTooltipsPack(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            Path resourcePath = ModList.get().getModFileById(AetherBeyondParity.MODID).getFile().findResource("packs/tooltips");
            PackMetadataSection metadata = new PackMetadataSection(Component.translatable("pack.aether_beyond_parity.tooltips.description"), SharedConstants.getCurrentVersion().getPackVersion(PackType.CLIENT_RESOURCES));
            event.addRepositorySource((source) ->
                    source.accept(new Pack(
                                    new PackLocationInfo("builtin/beyond_parity_tooltips", Component.translatable("pack.aether_beyond_parity.tooltips.title"), PackSource.BUILT_IN, Optional.empty()),
                                    new PathPackResources.PathResourcesSupplier(resourcePath),
                                    new Pack.Metadata(metadata.description(), PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of(), false),
                                    new PackSelectionConfig(false, Pack.Position.TOP, false)
                            )
                    )
            );
        }
    }

    /**
     * A built-in data pack for overriding some asset files in the Aether mod.
     */
    private void setupAssetOverridePack(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            Path resourcePath = ModList.get().getModFileById(AetherBeyondParity.MODID).getFile().findResource("packs/asset_override");
            PackMetadataSection metadata = new PackMetadataSection(Component.literal(""), SharedConstants.getCurrentVersion().getPackVersion(PackType.CLIENT_RESOURCES));
            event.addRepositorySource((source) ->
                    source.accept(new Pack(
                                    new PackLocationInfo("builtin/beyond_parity_asset_override", Component.literal(""),  PackSource.BUILT_IN, Optional.empty()),
                                    new PathPackResources.PathResourcesSupplier(resourcePath),
                                    new Pack.Metadata(metadata.description(), PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of(), true),
                                    new PackSelectionConfig(true, Pack.Position.TOP, false)
                            )
                    ));
        }
    }

    /**
     * A built-in data pack for overriding some datapack files in the Aether mod.
     */
    private void setupDataOverridePack(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.SERVER_DATA) {
            Path resourcePath = ModList.get().getModFileById(AetherBeyondParity.MODID).getFile().findResource("packs/data_override");
            PackMetadataSection metadata = new PackMetadataSection(Component.literal(""), SharedConstants.getCurrentVersion().getPackVersion(PackType.SERVER_DATA));
            event.addRepositorySource((source) ->
                    source.accept(new Pack(
                                    new PackLocationInfo("builtin/beyond_parity_data_override", Component.literal(""),  PackSource.BUILT_IN, Optional.empty()),
                                    new PathPackResources.PathResourcesSupplier(resourcePath),
                                    new Pack.Metadata(metadata.description(), PackCompatibility.COMPATIBLE, FeatureFlagSet.of(), List.of(), true),
                                    new PackSelectionConfig(true, Pack.Position.TOP, false)
                            )
                    ));
        }
    }

    public void eventSetup(IEventBus neoBus) {
        ToolAbilityListener.listen(neoBus);
    }
}
