package com.aetherteam.beyondparity.data.generators.loot;

import com.aetherteam.aether.data.providers.AetherBlockLootSubProvider;
import com.aetherteam.aether.item.AetherItems;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class BeyondParityBlockLoot extends AetherBlockLootSubProvider {
    private static final Set<Item> EXPLOSION_RESISTANT = Set.of();

    public BeyondParityBlockLoot(HolderLookup.Provider registries) {
        super(EXPLOSION_RESISTANT, FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    public void generate() {
        this.add(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get(), (block) -> this.createSingleItemTableWithSilkTouch(block, Blocks.DIRT));
        this.dropSelfDouble(BeyondParityBlocks.SKYROOT_LOG_WALL.get());
        this.dropSelf(BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get());
        this.dropSelfDouble(BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get());
        this.dropSelfDouble(BeyondParityBlocks.SKYROOT_WOOD_WALL.get());
        this.dropSelf(BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get());
        this.dropSelfDouble(BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get());
        this.dropSelf(BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.dropSelf(BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get());
        this.dropSelf(BeyondParityBlocks.HOLYSTONE_HEADSTONE.get());
        this.dropSelf(BeyondParityBlocks.HOLYSTONE_KEYSTONE.get());
        this.dropSelf(BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get());
        this.dropSelf(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get());
        this.add(BeyondParityBlocks.HOLYSTONE_FURNACE.get(), this::createNameableBlockEntityTable);
        this.add(BeyondParityBlocks.SKYROOT_CHEST.get(), this::createNameableBlockEntityTable);
        this.add(BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get(), this::createNameableBlockEntityTable);
        this.dropSelf(BeyondParityBlocks.SKYROOT_LADDER.get());
        this.add(BeyondParityBlocks.WHITE_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.ORANGE_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.MAGENTA_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.YELLOW_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.LIME_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.PINK_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.GRAY_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.CYAN_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.PURPLE_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.BLUE_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.BROWN_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.GREEN_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.RED_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.add(BeyondParityBlocks.BLACK_SKYROOT_BED.get(), (bed) -> createSinglePropConditionTable(bed, BedBlock.PART, BedPart.HEAD));
        this.dropSelf(BeyondParityBlocks.ZANITE_BARS.get());
        this.add(BeyondParityBlocks.ZANITE_DOOR.get(), this.createDoorTable(BeyondParityBlocks.ZANITE_DOOR.get()));
        this.dropSelf(BeyondParityBlocks.ZANITE_TRAPDOOR.get());
        this.dropSelf(BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get());
        this.dropSelf(BeyondParityBlocks.ZANITE_CHAIN.get());
        this.dropSelf(BeyondParityBlocks.AMBROSIUM_LANTERN.get());
        this.add(BeyondParityBlocks.AMBROSIUM_CAMPFIRE.get(), (block) -> this.createSilkTouchDispatchTable(block, this.applyExplosionCondition(block, LootItem.lootTableItem(AetherItems.AMBROSIUM_SHARD).apply(SetItemCountFunction.setCount(ConstantValue.exactly(1.0F))))));

        this.dropSelf(BeyondParityBlocks.HOLYSTONE_LEVER.get());
        this.dropSelf(BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get());
        this.dropSelf(BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get());
        this.dropSelf(BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get());
    }

    @Override
    public Iterable<Block> getKnownBlocks() {
        return BeyondParityBlocks.BLOCKS.getEntries().stream().map(Supplier::get).collect(Collectors.toList());
    }
}
