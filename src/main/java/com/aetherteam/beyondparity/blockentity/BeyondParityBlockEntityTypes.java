package com.aetherteam.beyondparity.blockentity;

import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BeyondParityBlockEntityTypes {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, AetherBeyondParity.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<AmbrosiumCampfireBlockEntity>> AMBROSIUM_CAMPFIRE = BLOCK_ENTITY_TYPES.register("ambrosium_campfire", () ->
            BlockEntityType.Builder.of(AmbrosiumCampfireBlockEntity::new, BeyondParityBlocks.AMBROSIUM_CAMPFIRE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<HolystoneFurnaceBlockEntity>> HOLYSTONE_FURNACE = BLOCK_ENTITY_TYPES.register("holystone_furnace", () ->
            BlockEntityType.Builder.of(HolystoneFurnaceBlockEntity::new, BeyondParityBlocks.HOLYSTONE_FURNACE.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SkyrootChestBlockEntity>> SKYROOT_CHEST = BLOCK_ENTITY_TYPES.register("skyroot_chest", () ->
            BlockEntityType.Builder.of(SkyrootChestBlockEntity::new, BeyondParityBlocks.SKYROOT_CHEST.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SkyrootTrappedChestBlockEntity>> SKYROOT_TRAPPED_CHEST = BLOCK_ENTITY_TYPES.register("skyroot_trapped_chest", () ->
            BlockEntityType.Builder.of(SkyrootTrappedChestBlockEntity::new, BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SkyrootChestMimicBlockEntity>> SKYROOT_CHEST_MIMIC = BLOCK_ENTITY_TYPES.register("skyroot_chest_mimic", () ->
            BlockEntityType.Builder.of(SkyrootChestMimicBlockEntity::new, BeyondParityBlocks.SKYROOT_CHEST_MIMIC.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DyedSkyrootBedBlockEntity>> DYED_SKYROOT_BED = BLOCK_ENTITY_TYPES.register("dyed_skyroot_bed", () ->
            BlockEntityType.Builder.of(DyedSkyrootBedBlockEntity::new, BeyondParityBlocks.RED_SKYROOT_BED.get(), BeyondParityBlocks.BLACK_SKYROOT_BED.get(), BeyondParityBlocks.BLUE_SKYROOT_BED.get(), BeyondParityBlocks.BROWN_SKYROOT_BED.get(), BeyondParityBlocks.CYAN_SKYROOT_BED.get(), BeyondParityBlocks.GRAY_SKYROOT_BED.get(), BeyondParityBlocks.GREEN_SKYROOT_BED.get(), BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get(), BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get(), BeyondParityBlocks.LIME_SKYROOT_BED.get(), BeyondParityBlocks.MAGENTA_SKYROOT_BED.get(), BeyondParityBlocks.ORANGE_SKYROOT_BED.get(), BeyondParityBlocks.PINK_SKYROOT_BED.get(), BeyondParityBlocks.PURPLE_SKYROOT_BED.get(), BeyondParityBlocks.WHITE_SKYROOT_BED.get(), BeyondParityBlocks.YELLOW_SKYROOT_BED.get()).build(null));
}
