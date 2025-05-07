package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.AetherTags;
import com.aetherteam.aether.block.AetherBlocks;
import com.aetherteam.aether.data.providers.AetherRecipeProvider;
import com.aetherteam.beyondparity.BeyondParity;
import com.aetherteam.beyondparity.BeyondParityTags;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.nitrogen.data.providers.NitrogenRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;

import java.util.concurrent.CompletableFuture;

public class BeyondParityRecipeData extends AetherRecipeProvider {
    public BeyondParityRecipeData(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, BeyondParity.MODID);
    }

    @Override
    protected void buildRecipes(RecipeOutput consumer) {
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

        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.CHISELED_HOLYSTONE_BRICKS.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_HEADSTONE.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_KEYSTONE.get(), AetherBlocks.HOLYSTONE.get());
        this.stonecuttingRecipe(consumer, RecipeCategory.DECORATIONS, BeyondParityBlocks.HOLYSTONE_HIGHLIGHT.get(), AetherBlocks.HOLYSTONE.get());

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

        this.ambrosiumEnchanting(BeyondParityBlocks.ENCHANTED_GRASS_BLOCK.get(), Blocks.GRASS_BLOCK).save(consumer, this.name("ambrosium_enchant_grass_to_enchanted_grass"));
    }
}
