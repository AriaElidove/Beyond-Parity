package com.aetherteam.beyondparity.block;

import com.aetherteam.aether.block.miscellaneous.FacingPillarBlock;
import com.aetherteam.aether.mixin.mixins.common.accessor.FireBlockAccessor;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.block.dungeon.SkyrootChestMimicBlock;
import com.aetherteam.beyondparity.block.natural.DoubleDropsWall;
import com.aetherteam.beyondparity.block.natural.EnchantedGrassBlock;
import com.aetherteam.beyondparity.block.utility.*;
import com.aetherteam.beyondparity.blockentity.*;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import com.aetherteam.nitrogen.item.block.EntityBlockItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public class BeyondParityBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(AetherBeyondParity.MODID);

    public static final DeferredBlock<Block> ENCHANTED_GRASS_BLOCK = register("enchanted_grass_block", () -> new EnchantedGrassBlock(Block.Properties.of().mapColor(MapColor.GOLD).randomTicks().strength(0.2F).sound(SoundType.GRASS)));

    public static final DeferredBlock<WallBlock> SKYROOT_LOG_WALL = register("skyroot_log_wall", () -> new DoubleDropsWall(Block.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).ignitedByLava().strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<WallBlock> STRIPPED_SKYROOT_LOG_WALL = register("stripped_skyroot_log_wall", () -> new WallBlock(Block.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).ignitedByLava().strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<WallBlock> GOLDEN_OAK_LOG_WALL = register("golden_oak_log_wall", () -> new DoubleDropsWall(Block.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).ignitedByLava().strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<WallBlock> SKYROOT_WOOD_WALL = register("skyroot_wood_wall", () -> new DoubleDropsWall(Block.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).ignitedByLava().strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<WallBlock> STRIPPED_SKYROOT_WOOD_WALL = register("stripped_skyroot_wood_wall", () -> new WallBlock(Block.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).ignitedByLava().strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredBlock<WallBlock> GOLDEN_OAK_WOOD_WALL = register("golden_oak_wood_wall", () -> new DoubleDropsWall(Block.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).ignitedByLava().strength(2.0F).sound(SoundType.WOOD)));

    public static final DeferredBlock<Block> POLISHED_HOLYSTONE = register("polished_holystone", () -> new Block(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(1.5F, 6.0F).requiresCorrectToolForDrops()));
    public static final DeferredBlock<Block> CHISELED_HOLYSTONE_BRICKS = register("chiseled_holystone_bricks", () -> new Block(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(2.0F, 10.0F).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FacingPillarBlock> HOLYSTONE_HEADSTONE = register("holystone_headstone", () -> new FacingPillarBlock(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(2.0F, 10.0F).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FacingPillarBlock> HOLYSTONE_KEYSTONE = register("holystone_keystone", () -> new FacingPillarBlock(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(2.0F, 10.0F).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FacingPillarBlock> HOLYSTONE_HIGHLIGHT = register("holystone_highlight", () -> new FacingPillarBlock(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(2.0F, 10.0F).requiresCorrectToolForDrops()));

    public static final DeferredBlock<IronBarsBlock> ZANITE_BARS = register("zanite_bars", () -> new IronBarsBlock(Block.Properties.ofFullCopy(Blocks.IRON_BARS)));
    public static final DeferredBlock<DoorBlock> ZANITE_DOOR = register("zanite_door", () -> new DoorBlock(BeyondParityBlockSetTypes.ZANITE, Block.Properties.ofFullCopy(Blocks.IRON_DOOR)));
    public static final DeferredBlock<TrapDoorBlock> ZANITE_TRAPDOOR = register("zanite_trapdoor", () -> new TrapDoorBlock(BeyondParityBlockSetTypes.ZANITE, Block.Properties.ofFullCopy(Blocks.IRON_TRAPDOOR)));
    public static final DeferredBlock<PressurePlateBlock> ZANITE_PRESSURE_PLATE = register("zanite_pressure_plate", () -> new ZanitePressurePlateBlock(BeyondParityBlockSetTypes.ZANITE, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).forceSolidOn().requiresCorrectToolForDrops().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<ChainBlock> ZANITE_CHAIN = register("zanite_chain", () -> new ChainBlock(BlockBehaviour.Properties.of().forceSolidOn().requiresCorrectToolForDrops().strength(5.0F, 6.0F).sound(SoundType.CHAIN).noOcclusion()));

    public static final DeferredBlock<LanternBlock> AMBROSIUM_LANTERN = register("ambrosium_lantern", () -> new LanternBlock(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).forceSolidOn().requiresCorrectToolForDrops().strength(3.5F).sound(SoundType.LANTERN).lightLevel((state) -> 15).noOcclusion().pushReaction(PushReaction.DESTROY)));
    public static final DeferredBlock<CampfireBlock> AMBROSIUM_CAMPFIRE = register("ambrosium_campfire", () -> new AmbrosiumCampfireBlock(false, 1, BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.0F).sound(SoundType.WOOD).lightLevel((state) -> state.getValue(BlockStateProperties.LIT) ? 15 : 0).noOcclusion().ignitedByLava()));

    public static final DeferredBlock<Block> SKYROOT_CRAFTING_TABLE = register("skyroot_crafting_table", () -> new SkyrootCraftingTableBlock(Block.Properties.ofFullCopy(Blocks.CRAFTING_TABLE)));
    public static final DeferredBlock<Block> HOLYSTONE_FURNACE = register("holystone_furnace", () -> new HolystoneFurnaceBlock(Block.Properties.ofFullCopy(Blocks.FURNACE)));
    public static final DeferredBlock<Block> SKYROOT_CHEST = register("skyroot_chest", () -> new SkyrootChestBlock(Block.Properties.ofFullCopy(Blocks.CHEST), BeyondParityBlockEntityTypes.SKYROOT_CHEST::get));
    public static final DeferredBlock<Block> SKYROOT_TRAPPED_CHEST = register("skyroot_trapped_chest", () -> new SkyrootTrappedChestBlock(Block.Properties.ofFullCopy(Blocks.TRAPPED_CHEST), BeyondParityBlockEntityTypes.SKYROOT_TRAPPED_CHEST::get));
    public static final DeferredBlock<LadderBlock> SKYROOT_LADDER = register("skyroot_ladder", () -> new LadderBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LADDER).strength(0.4F).sound(SoundType.LADDER).noOcclusion()));

    public static final DeferredBlock<LeverBlock> HOLYSTONE_LEVER = register("holystone_lever", () -> new LeverBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LEVER)));

    public static final DeferredBlock<BedBlock> WHITE_SKYROOT_BED = register("white_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.WHITE, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> ORANGE_SKYROOT_BED = register("orange_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.ORANGE, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> MAGENTA_SKYROOT_BED = register("magenta_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.MAGENTA, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> LIGHT_BLUE_SKYROOT_BED = register("light_blue_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.LIGHT_BLUE, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> YELLOW_SKYROOT_BED = register("yellow_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.YELLOW, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> LIME_SKYROOT_BED = register("lime_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.LIME, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> PINK_SKYROOT_BED = register("pink_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.PINK, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> GRAY_SKYROOT_BED = register("gray_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.GRAY, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> LIGHT_GRAY_SKYROOT_BED = register("light_gray_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.LIGHT_GRAY, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> CYAN_SKYROOT_BED = register("cyan_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.CYAN, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> PURPLE_SKYROOT_BED = register("purple_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.PURPLE, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> BLUE_SKYROOT_BED = register("blue_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.BLUE, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> BROWN_SKYROOT_BED = register("brown_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.BROWN, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> GREEN_SKYROOT_BED = register("green_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.GREEN, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> RED_SKYROOT_BED = register("red_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.RED, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));
    public static final DeferredBlock<BedBlock> BLACK_SKYROOT_BED = register("black_skyroot_bed", () -> new DyedSkyrootBedBlock(DyeColor.BLACK, Block.Properties.ofFullCopy(Blocks.WHITE_BED)));

    public static final DeferredBlock<Block> SKYROOT_CHEST_MIMIC = register("skyroot_chest_mimic", () -> new SkyrootChestMimicBlock(Block.Properties.ofFullCopy(SKYROOT_CHEST.get()).noLootTable()));

    public static final DeferredBlock<WallBlock> POLISHED_HOLYSTONE_WALL = register("polished_holystone_wall", () -> new WallBlock(Block.Properties.ofFullCopy(BeyondParityBlocks.POLISHED_HOLYSTONE.get()).forceSolidOn()));
    public static final DeferredBlock<StairBlock> POLISHED_HOLYSTONE_STAIRS = register("polished_holystone_stairs", () -> new StairBlock(BeyondParityBlocks.POLISHED_HOLYSTONE.get().defaultBlockState(), Block.Properties.ofFullCopy(BeyondParityBlocks.POLISHED_HOLYSTONE.get())));
    public static final DeferredBlock<SlabBlock> POLISHED_HOLYSTONE_SLAB = register("polished_holystone_slab", () -> new SlabBlock(Block.Properties.ofFullCopy(BeyondParityBlocks.POLISHED_HOLYSTONE.get()).strength(2.0F, 6.0F)));

    public static void registerFlammability() {
        FireBlockAccessor fireBlockAccessor = (FireBlockAccessor) Blocks.FIRE;
        fireBlockAccessor.callSetFlammable(BeyondParityBlocks.SKYROOT_LOG_WALL.get(), 5, 5);
        fireBlockAccessor.callSetFlammable(BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get(), 5, 5);
        fireBlockAccessor.callSetFlammable(BeyondParityBlocks.SKYROOT_WOOD_WALL.get(), 5, 5);
        fireBlockAccessor.callSetFlammable(BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get(), 5, 5);
    }

    private static <T extends Block> DeferredBlock<T> baseRegister(String name, Supplier<? extends T> block, Function<DeferredBlock<T>, Supplier<? extends Item>> item) {
        DeferredBlock<T> register = BLOCKS.register(name, block);
        BeyondParityItems.ITEMS.register(name, item.apply(register));
        return register;
    }

    private static <B extends Block> DeferredBlock<B> register(String name, Supplier<B> block) {
        return baseRegister(name, block, BeyondParityBlocks::registerBlockItem);
    }

    private static <T extends Block> Supplier<BlockItem> registerBlockItem(final DeferredBlock<T> deferredBlock) {
        return () -> {
            T block = Objects.requireNonNull(deferredBlock.get());
            if (block == SKYROOT_CHEST.get()) {
                return new EntityBlockItem(block, SkyrootChestBlockEntity::new, new Item.Properties());
            } else if (block == SKYROOT_TRAPPED_CHEST.get()) {
                return new EntityBlockItem(block, SkyrootTrappedChestBlockEntity::new, new Item.Properties());
            } else if (block == WHITE_SKYROOT_BED.get()
                    || block == ORANGE_SKYROOT_BED.get()
                    || block == MAGENTA_SKYROOT_BED.get()
                    || block == LIGHT_BLUE_SKYROOT_BED.get()
                    || block == YELLOW_SKYROOT_BED.get()
                    || block == LIME_SKYROOT_BED.get()
                    || block == PINK_SKYROOT_BED.get()
                    || block == GRAY_SKYROOT_BED.get()
                    || block == LIGHT_GRAY_SKYROOT_BED.get()
                    || block == CYAN_SKYROOT_BED.get()
                    || block == PURPLE_SKYROOT_BED.get()
                    || block == BLUE_SKYROOT_BED.get()
                    || block == BROWN_SKYROOT_BED.get()
                    || block == GREEN_SKYROOT_BED.get()
                    || block == RED_SKYROOT_BED.get()
                    || block == BLACK_SKYROOT_BED.get()) {
                return new EntityBlockItem(block, () -> new DyedSkyrootBedBlockEntity(((DyedSkyrootBedBlock) block).getColor()), new Item.Properties().stacksTo(1));
            } else if (block == SKYROOT_CHEST_MIMIC.get()) {
                return new EntityBlockItem(block, SkyrootChestMimicBlockEntity::new, new Item.Properties());
            } else {
                return new BlockItem(block, new Item.Properties());
            }
        };
    }
}
