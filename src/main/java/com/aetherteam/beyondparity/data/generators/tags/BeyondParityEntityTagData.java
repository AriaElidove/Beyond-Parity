package com.aetherteam.beyondparity.data.generators.tags;

import com.aetherteam.aether.AetherTags;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.entity.BeyondParityEntityTypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class BeyondParityEntityTagData extends EntityTypeTagsProvider {
    public BeyondParityEntityTagData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, @Nullable ExistingFileHelper helper) {
        super(output, registries, AetherBeyondParity.MODID, helper);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        // Aether
        this.tag(AetherTags.Entities.TREATED_AS_AETHER_ENTITY).add(BeyondParityEntityTypes.SKYROOT_MIMIC.get());
        this.tag(AetherTags.Entities.DUNGEON_ENTITIES).add(BeyondParityEntityTypes.SKYROOT_MIMIC.get());
    }
}
