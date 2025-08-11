package com.aetherteam.beyondparity.client.renderer;

import com.aetherteam.beyondparity.AetherBeyondParity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

public class BeyondParityModelLayers {
    public static final ModelLayerLocation DYED_SKYROOT_BED_FOOT = register("dyed_skyroot_bed_foot");
    public static final ModelLayerLocation DYED_SKYROOT_BED_HEAD = register("dyed_skyroot_bed_head");
    public static final ModelLayerLocation SKYROOT_MIMIC = register("skyroot_mimic");
    public static final ModelLayerLocation SKYROOT_CHEST_MIMIC = register("skyroot_chest_mimic");

    private static ModelLayerLocation register(String name) {
        return register(name, "main");
    }

    private static ModelLayerLocation register(String name, String type) {
        return register(ResourceLocation.fromNamespaceAndPath(AetherBeyondParity.MODID, name), type);
    }

    private static ModelLayerLocation register(ResourceLocation identifier, String type) {
        return new ModelLayerLocation(identifier, type);
    }
}
