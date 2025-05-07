package com.aetherteam.beyondparity.data.providers;

import com.aetherteam.aether.AetherTags;
import com.aetherteam.aether.data.providers.AetherRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class BeyondParityRecipeProvider extends AetherRecipeProvider {
    public BeyondParityRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String id) {
        super(output, lookupProvider, id);
    }

    protected static void bedFromPlanksAndWool(RecipeOutput recipeOutput, ItemLike bed, ItemLike wool) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, bed)
                .define('#', wool)
                .define('X', AetherTags.Items.PLANKS_CRAFTING)
                .pattern("###")
                .pattern("XXX")
                .group("bed")
                .unlockedBy(getHasName(wool), has(wool))
                .save(recipeOutput);
    }
}
