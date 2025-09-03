package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.AetherTags;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.aether.item.AetherItems;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.BeyondParityTags;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.data.providers.BeyondParityRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class BeyondParityRecipeData extends BeyondParityRecipeProvider {
    public BeyondParityRecipeData(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, AetherBeyondParity.MODID);
    }

    @Override
    protected void buildRecipes(RecipeOutput consumer) {
        List<Item> list = List.of(
                Items.BLACK_DYE,
                Items.BLUE_DYE,
                Items.BROWN_DYE,
                Items.CYAN_DYE,
                Items.GRAY_DYE,
                Items.GREEN_DYE,
                Items.LIGHT_BLUE_DYE,
                Items.LIGHT_GRAY_DYE,
                Items.LIME_DYE,
                Items.MAGENTA_DYE,
                Items.ORANGE_DYE,
                Items.PINK_DYE,
                Items.PURPLE_DYE,
                Items.RED_DYE,
                Items.YELLOW_DYE,
                Items.WHITE_DYE
        );
        List<Item> list2 = List.of(
                BeyondParityBlocks.BLACK_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.BLUE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.BROWN_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.CYAN_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.GRAY_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.GREEN_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.LIME_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.MAGENTA_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.ORANGE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.PINK_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.PURPLE_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.RED_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.YELLOW_SKYROOT_BED.get().asItem(),
                BeyondParityBlocks.WHITE_SKYROOT_BED.get().asItem()
        );

        colorBlockWithDye(consumer, list, list2, "bed");
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.BLACK_SKYROOT_BED, Blocks.BLACK_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.BLUE_SKYROOT_BED, Blocks.BLUE_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.BROWN_SKYROOT_BED, Blocks.BROWN_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.CYAN_SKYROOT_BED, Blocks.CYAN_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.GRAY_SKYROOT_BED, Blocks.GRAY_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.GREEN_SKYROOT_BED, Blocks.GREEN_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.LIGHT_BLUE_SKYROOT_BED, Blocks.LIGHT_BLUE_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.LIGHT_GRAY_SKYROOT_BED, Blocks.LIGHT_GRAY_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.LIME_SKYROOT_BED, Blocks.LIME_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.MAGENTA_SKYROOT_BED, Blocks.MAGENTA_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.ORANGE_SKYROOT_BED, Blocks.ORANGE_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.PINK_SKYROOT_BED, Blocks.PINK_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.PURPLE_SKYROOT_BED, Blocks.PURPLE_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.RED_SKYROOT_BED, Blocks.RED_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.WHITE_SKYROOT_BED, Blocks.WHITE_WOOL);
        BeyondParityRecipeProvider.bedFromPlanksAndWool(consumer, BeyondParityBlocks.YELLOW_SKYROOT_BED, Blocks.YELLOW_WOOL);

        wall(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.SKYROOT_LOG_WALL.get(), AetherBlocks.SKYROOT_LOG.get());
        wall(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.SKYROOT_WOOD_WALL.get(), AetherBlocks.SKYROOT_WOOD.get());
        wall(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.STRIPPED_SKYROOT_LOG_WALL.get(), AetherBlocks.STRIPPED_SKYROOT_LOG.get());
        wall(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.STRIPPED_SKYROOT_WOOD_WALL.get(), AetherBlocks.STRIPPED_SKYROOT_WOOD.get());
        wall(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.GOLDEN_OAK_LOG_WALL.get(), AetherBlocks.GOLDEN_OAK_LOG.get());
        wall(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.GOLDEN_OAK_WOOD_WALL.get(), AetherBlocks.GOLDEN_OAK_WOOD.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.POLISHED_HOLYSTONE.get(), 4)
                .define('#', AetherBlocks.HOLYSTONE.get())
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(AetherBlocks.HOLYSTONE.get()), has(AetherBlocks.HOLYSTONE.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, AetherBlocks.HOLYSTONE_BRICKS.get(), 4)
                .define('#', BeyondParityBlocks.POLISHED_HOLYSTONE.get())
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(BeyondParityBlocks.POLISHED_HOLYSTONE.get()), has(BeyondParityBlocks.POLISHED_HOLYSTONE.get()))
                .save(consumer, this.name("holystone_bricks_from_polished_holystone"));

        chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS, Ingredient.of(AetherBlocks.HOLYSTONE_BRICK_SLAB))
                .unlockedBy(getHasName(AetherBlocks.HOLYSTONE_BRICK_SLAB), has(AetherBlocks.HOLYSTONE_BRICK_SLAB))
                .save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.HOLYSTONE_HEADSTONE.get(), 9).define('#', AetherBlocks.HOLYSTONE_BRICKS.get()).pattern("###").pattern("###").pattern("###").unlockedBy(getHasName(AetherBlocks.HOLYSTONE_BRICKS.get()), has(AetherBlocks.HOLYSTONE_BRICKS.get())).save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.HOLYSTONE_KEYSTONE.get(), 9).define('#', AetherBlocks.HOLYSTONE_BRICKS.get()).define('H', AetherBlocks.HOLYSTONE.get()).pattern("###").pattern("###").pattern("HHH").unlockedBy(getHasName(AetherBlocks.HOLYSTONE_BRICKS.get()), has(AetherBlocks.HOLYSTONE_BRICKS.get())).save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get(), 9).define('#', AetherBlocks.HOLYSTONE_BRICKS.get()).define('H', AetherBlocks.HOLYSTONE.get()).pattern("###").pattern("H#H").pattern("H#H").unlockedBy(getHasName(AetherBlocks.HOLYSTONE_BRICKS.get()), has(AetherBlocks.HOLYSTONE_BRICKS.get())).save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get())
                .define('#', AetherBlocks.SKYROOT_PLANKS.get())
                .pattern("##")
                .pattern("##")
                .unlockedBy(getHasName(BeyondParityBlocks.SKYROOT_CRAFTING_TABLE.get()), has(AetherTags.Items.PLANKS_CRAFTING))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_FURNACE.get())
                .define('#', BeyondParityTags.Items.HOLYSTONE_FURNACE_CRAFTING)
                .pattern("###")
                .pattern("# #")
                .pattern("###")
                .unlockedBy(getHasName(BeyondParityBlocks.HOLYSTONE_FURNACE.get()), has(AetherBlocks.HOLYSTONE.get()))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Blocks.BLAST_FURNACE)
                .group("minecraft:blast_furnace")
                .define('#', Blocks.SMOOTH_STONE)
                .define('X', BeyondParityBlocks.HOLYSTONE_FURNACE.get())
                .define('I', Items.IRON_INGOT)
                .pattern("III")
                .pattern("IXI")
                .pattern("###")
                .unlockedBy("has_smooth_stone", has(Blocks.SMOOTH_STONE))
                .save(consumer, this.name("holystone_blast_furnace"));
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, Blocks.SMOKER)
                .group("minecraft:smoker")
                .define('#', ItemTags.LOGS)
                .define('X', BeyondParityBlocks.HOLYSTONE_FURNACE.get())
                .pattern(" # ")
                .pattern("#X#")
                .pattern(" # ")
                .unlockedBy(getHasName(BeyondParityBlocks.HOLYSTONE_FURNACE.get()), has(BeyondParityBlocks.HOLYSTONE_FURNACE.get()))
                .save(consumer, this.name("holystone_smoker"));

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BeyondParityBlocks.SKYROOT_CHEST.get())
                .define('#', AetherTags.Items.PLANKS_CRAFTING)
                .pattern("###")
                .pattern("# #")
                .pattern("###")
                .unlockedBy(getHasName(BeyondParityBlocks.SKYROOT_CHEST.get()), has(AetherTags.Items.PLANKS_CRAFTING))
                .save(consumer);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, BeyondParityBlocks.SKYROOT_TRAPPED_CHEST.get())
                .requires(BeyondParityBlocks.SKYROOT_CHEST.get())
                .requires(Blocks.TRIPWIRE_HOOK)
                .unlockedBy("has_tripwire_hook", has(Blocks.TRIPWIRE_HOOK))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BeyondParityBlocks.SKYROOT_LADDER.get(), 3)
                .define('#', BeyondParityTags.Items.SKYROOT_LADDER_CRAFTING)
                .pattern("# #")
                .pattern("###")
                .pattern("# #")
                .unlockedBy(getHasName(BeyondParityBlocks.SKYROOT_LADDER.get()), has(AetherTags.Items.SKYROOT_STICKS))
                .save(consumer);

        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.POLISHED_HOLYSTONE.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_HEADSTONE.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_KEYSTONE.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get(), AetherBlocks.HOLYSTONE.get(), 2);

        this.stonecuttingRecipe(consumer, RecipeCategory.BUILDING_BLOCKS, AetherBlocks.HOLYSTONE_BRICKS.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, AetherBlocks.HOLYSTONE_BRICK_WALL.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.BUILDING_BLOCKS, AetherBlocks.HOLYSTONE_BRICK_STAIRS.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.BUILDING_BLOCKS, AetherBlocks.HOLYSTONE_BRICK_SLAB.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get(), 2);
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_HEADSTONE.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_KEYSTONE.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get(), 2);

        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get(), AetherBlocks.HOLYSTONE_BRICKS.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_HEADSTONE.get(), AetherBlocks.HOLYSTONE_BRICKS.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_KEYSTONE.get(), AetherBlocks.HOLYSTONE_BRICKS.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get(), AetherBlocks.HOLYSTONE_BRICKS.get());

        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BeyondParityBlocks.ZANITE_BARS, 16)
                .define('#', Ingredient.of(AetherTags.Items.GEMS_ZANITE))
                .pattern("###")
                .pattern("###")
                .unlockedBy("has_zanite_gemstone", has(AetherTags.Items.GEMS_ZANITE))
                .save(consumer);
        doorBuilder(BeyondParityBlocks.ZANITE_DOOR.get(), Ingredient.of(AetherTags.Items.GEMS_ZANITE)).unlockedBy("has_zanite_gemstone", has(AetherTags.Items.GEMS_ZANITE)).save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BeyondParityBlocks.ZANITE_TRAPDOOR.get())
                .define('#', Ingredient.of(AetherTags.Items.GEMS_ZANITE))
                .pattern("##")
                .pattern("##")
                .unlockedBy("has_zanite_gemstone", has(AetherTags.Items.GEMS_ZANITE))
                .save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BeyondParityBlocks.ZANITE_PRESSURE_PLATE.get())
                .define('#', Ingredient.of(AetherTags.Items.GEMS_ZANITE))
                .pattern("##")
                .unlockedBy("has_zanite_gemstone", has(AetherTags.Items.GEMS_ZANITE))
                .save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BeyondParityBlocks.ZANITE_CHAIN.get(), 9)
                .define('#', Ingredient.of(AetherTags.Items.GEMS_ZANITE))
                .pattern("#")
                .pattern("#")
                .pattern("#")
                .unlockedBy("has_zanite_gemstone", has(AetherTags.Items.GEMS_ZANITE))
                .save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BeyondParityBlocks.AMBROSIUM_LANTERN, 8)
                .define('#', AetherBlocks.AMBROSIUM_TORCH.get())
                .define('X', Ingredient.of(AetherTags.Items.GEMS_ZANITE))
                .pattern("XXX")
                .pattern("X#X")
                .pattern("XXX")
                .unlockedBy("has_zanite_gemstone", has(AetherTags.Items.GEMS_ZANITE))
                .save(consumer);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, BeyondParityBlocks.AMBROSIUM_CAMPFIRE)
                .define('L', ItemTags.LOGS)
                .define('S', Tags.Items.RODS_WOODEN)
                .define('#', AetherItems.AMBROSIUM_SHARD)
                .pattern(" S ")
                .pattern("S#S")
                .pattern("LLL")
                .unlockedBy("has_stick", has(Tags.Items.RODS_WOODEN))
                .unlockedBy("has_coal", has(ItemTags.COALS))
                .save(consumer);

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, BeyondParityBlocks.HOLYSTONE_LEVER)
                .define('#', AetherBlocks.HOLYSTONE)
                .define('X', AetherTags.Items.SKYROOT_STICKS)
                .pattern("X")
                .pattern("#")
                .unlockedBy("has_holystone", has(AetherBlocks.HOLYSTONE))
                .save(consumer);

        wall(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.POLISHED_HOLYSTONE_WALL.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());
        this.stairs(BeyondParityBlocks.POLISHED_HOLYSTONE_STAIRS, BeyondParityBlocks.POLISHED_HOLYSTONE).save(consumer);
        slab(consumer, RecipeCategory.BUILDING_BLOCKS, BeyondParityBlocks.POLISHED_HOLYSTONE_SLAB.get(), BeyondParityBlocks.POLISHED_HOLYSTONE.get());

        this.ambrosiumEnchanting(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get(), Blocks.GRASS_BLOCK).save(consumer, this.name("ambrosium_enchant_grass_to_enchanted_grass"));
    }
}
