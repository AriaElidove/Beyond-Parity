package com.aetherteam.beyondparity.data.generators.tags;

import com.aetherteam.aether.AetherTags;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.beyondparity.BeyondParity;
import com.aetherteam.beyondparity.BeyondParityTags;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class BeyondParityItemTagData extends ItemTagsProvider {
    public BeyondParityItemTagData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper helper) {
        super(output, registries, blockTags, BeyondParity.MODID, helper);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        // Beyond Parity
        this.tag(BeyondParityTags.Items.SKYROOT_LADDER_CRAFTING).addTag(
                AetherTags.Items.SKYROOT_STICKS);
        this.tag(BeyondParityTags.Items.HOLYSTONE_FURNACE_CRAFTING).add(
                AetherBlocks.HOLYSTONE.get().asItem());

        // Forge
        this.tag(Tags.Items.CHESTS_WOODEN).add(BeyondParityBlocks.SKYROOT_CHEST.get().asItem());
    }
}
