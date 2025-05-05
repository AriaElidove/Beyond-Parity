package com.aetherteam.beyondparity.blockentity;

import com.aetherteam.beyondparity.BeyondParity;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BeyondParityBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, BeyondParity.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HolystoneFurnaceBlockEntity>> HOLYSTONE_FURNACE = BLOCK_ENTITY_TYPES.register("holystone_furnace", () ->
            BlockEntityType.Builder.of(HolystoneFurnaceBlockEntity::new, BeyondParityBlocks.HOLYSTONE_FURNACE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SkyrootChestBlockEntity>> SKYROOT_CHEST = BLOCK_ENTITY_TYPES.register("skyroot_chest", () ->
            BlockEntityType.Builder.of(SkyrootChestBlockEntity::new, BeyondParityBlocks.SKYROOT_CHEST.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SkyrootTrappedChestBlockEntity>> SKYROOT_TRAPPED_CHEST = BLOCK_ENTITY_TYPES.register("skyroot_trapped_chest", () ->
            BlockEntityType.Builder.of(SkyrootTrappedChestBlockEntity::new, BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SkyrootChestMimicBlockEntity>> SKYROOT_CHEST_MIMIC = BLOCK_ENTITY_TYPES.register("skyroot_chest_mimic", () ->
            BlockEntityType.Builder.of(SkyrootChestMimicBlockEntity::new, BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get()).build(null));
}
