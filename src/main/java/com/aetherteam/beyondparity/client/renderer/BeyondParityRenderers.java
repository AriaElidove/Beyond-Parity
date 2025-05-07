package com.aetherteam.beyondparity.client.renderer;

import com.aetherteam.aether.client.renderer.entity.model.MimicModel;
import com.aetherteam.beyondparity.blockentity.BeyondParityBlockEntityTypes;
import com.aetherteam.beyondparity.client.renderer.blockentity.DyedSkyrootBedRenderer;
import com.aetherteam.beyondparity.client.renderer.blockentity.SkyrootChestMimicRenderer;
import com.aetherteam.beyondparity.client.renderer.blockentity.SkyrootChestRenderer;
import com.aetherteam.beyondparity.client.renderer.entity.SkyrootMimicRenderer;
import com.aetherteam.beyondparity.entity.BeyondParityEntityTypes;
import net.minecraft.client.renderer.blockentity.BedRenderer;
import net.minecraft.client.renderer.blockentity.ChestRenderer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

public class BeyondParityRenderers {
    public static void listener(IEventBus eventBus){
        eventBus.addListener(BeyondParityRenderers::registerEntityRenderers);
        eventBus.addListener(BeyondParityRenderers::registerLayerDefinitions);
    }

    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(BeyondParityBlockEntityTypes.DYED_SKYROOT_BED.get(), DyedSkyrootBedRenderer::new);
        event.registerBlockEntityRenderer(BeyondParityBlockEntityTypes.SKYROOT_CHEST.get(), SkyrootChestRenderer::new);
        event.registerBlockEntityRenderer(BeyondParityBlockEntityTypes.SKYROOT_CHEST_MIMIC.get(), SkyrootChestMimicRenderer::new);
        event.registerBlockEntityRenderer(BeyondParityBlockEntityTypes.SKYROOT_TRAPPED_CHEST.get(), SkyrootChestRenderer::new);

        event.registerEntityRenderer(BeyondParityEntityTypes.SKYROOT_MIMIC.get(), SkyrootMimicRenderer::new);
    }

    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BeyondParityModelLayers.DYED_SKYROOT_BED_FOOT, BedRenderer::createFootLayer);
        event.registerLayerDefinition(BeyondParityModelLayers.DYED_SKYROOT_BED_HEAD, BedRenderer::createHeadLayer);
        event.registerLayerDefinition(BeyondParityModelLayers.SKYROOT_CHEST_MIMIC, ChestRenderer::createSingleBodyLayer);

        event.registerLayerDefinition(BeyondParityModelLayers.SKYROOT_MIMIC, MimicModel::createBodyLayer);
    }
}
