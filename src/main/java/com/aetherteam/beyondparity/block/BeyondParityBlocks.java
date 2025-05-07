package com.aetherteam.beyondparity.block;

import com.aetherteam.aether.block.miscellaneous.FacingPillarBlock;
import com.aetherteam.beyondparity.BeyondParity;
import com.aetherteam.beyondparity.block.dungeon.SkyrootChestMimicBlock;
import com.aetherteam.beyondparity.block.natural.EnchantedGrassBlock;
import com.aetherteam.beyondparity.block.utility.HolystoneFurnaceBlock;
import com.aetherteam.beyondparity.block.utility.SkyrootChestBlock;
import com.aetherteam.beyondparity.block.utility.SkyrootCraftingTableBlock;
import com.aetherteam.beyondparity.block.utility.SkyrootTrappedChestBlock;
import com.aetherteam.beyondparity.blockentity.BeyondParityBlockEntityTypes;
import com.aetherteam.beyondparity.blockentity.SkyrootChestBlockEntity;
import com.aetherteam.beyondparity.blockentity.SkyrootChestMimicBlockEntity;
import com.aetherteam.beyondparity.blockentity.SkyrootTrappedChestBlockEntity;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import com.aetherteam.nitrogen.item.block.EntityBlockItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

public class BeyondParityBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(BeyondParity.MODID);

    public static final DeferredBlock<Block> ENCHANTED_GRASS_BLOCK = register("enchanted_grass_block", () -> new EnchantedGrassBlock(Block.Properties.of().mapColor(MapColor.GOLD).randomTicks().strength(0.2F).sound(SoundType.GRASS)));

    public static final DeferredBlock<Block> CHISELED_HOLYSTONE_BRICKS = register("chiseled_holystone_bricks", () -> new Block(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(2.0F, 10.0F).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FacingPillarBlock> HOLYSTONE_HEADSTONE = register("holystone_headstone", () -> new FacingPillarBlock(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(2.0F, 10.0F).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FacingPillarBlock> HOLYSTONE_KEYSTONE = register("holystone_keystone", () -> new FacingPillarBlock(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(2.0F, 10.0F).requiresCorrectToolForDrops()));
    public static final DeferredBlock<FacingPillarBlock> HOLYSTONE_HIGHLIGHT = register("holystone_highlight", () -> new FacingPillarBlock(Block.Properties.of().mapColor(MapColor.WOOL).instrument(NoteBlockInstrument.BASEDRUM).strength(2.0F, 10.0F).requiresCorrectToolForDrops()));

    public static final DeferredBlock<IronBarsBlock> ZANITE_BARS = register("zanite_bars", () -> new IronBarsBlock(Block.Properties.ofFullCopy(Blocks.IRON_BARS)));
    public static final DeferredBlock<DoorBlock> ZANITE_DOOR = register("zanite_door", () -> new DoorBlock(BeyondParityBlockSetTypes.ZANITE, Block.Properties.ofFullCopy(Blocks.IRON_DOOR)));
    public static final DeferredBlock<TrapDoorBlock> ZANITE_TRAPDOOR = register("zanite_trapdoor", () -> new TrapDoorBlock(BeyondParityBlockSetTypes.ZANITE, Block.Properties.ofFullCopy(Blocks.IRON_TRAPDOOR)));
    public static final DeferredBlock<WeightedPressurePlateBlock> ZANITE_PRESSURE_PLATE = register("zanite_pressure_plate", () -> new WeightedPressurePlateBlock(150, BeyondParityBlockSetTypes.ZANITE, BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PURPLE).forceSolidOn().requiresCorrectToolForDrops().noCollission().strength(0.5F).pushReaction(PushReaction.DESTROY)));

    public static final DeferredBlock<Block> SKYROOT_CRAFTING_TABLE = register("skyroot_crafting_table", () -> new SkyrootCraftingTableBlock(Block.Properties.ofFullCopy(Blocks.CRAFTING_TABLE)));
    public static final DeferredBlock<Block> HOLYSTONE_FURNACE = register("holystone_furnace", () -> new HolystoneFurnaceBlock(Block.Properties.ofFullCopy(Blocks.FURNACE)));
    public static final DeferredBlock<Block> SKYROOT_CHEST = register("skyroot_chest", () -> new SkyrootChestBlock(Block.Properties.ofFullCopy(Blocks.CHEST), BeyondParityBlockEntityTypes.SKYROOT_CHEST::get));
    public static final DeferredBlock<Block> SKYROOT_TRAPPED_CHEST = register("skyroot_trapped_chest", () -> new SkyrootTrappedChestBlock(Block.Properties.ofFullCopy(Blocks.TRAPPED_CHEST), BeyondParityBlockEntityTypes.SKYROOT_TRAPPED_CHEST::get));
    public static final DeferredBlock<LadderBlock> SKYROOT_LADDER = register("skyroot_ladder", () -> new LadderBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.LADDER).strength(0.4F).sound(SoundType.LADDER).noOcclusion()));

    public static final DeferredBlock<Block> SKYROOT_CHEST_MIMIC = register("skyroot_chest_mimic", () -> new SkyrootChestMimicBlock(Block.Properties.ofFullCopy(SKYROOT_CHEST.get()).noLootTable()));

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
            } else if (block == SKYROOT_CHEST_MIMIC.get()) {
                return new EntityBlockItem(block, SkyrootChestMimicBlockEntity::new, new Item.Properties());
            } else {
                return new BlockItem(block, new Item.Properties());
            }
        };
    }
}
