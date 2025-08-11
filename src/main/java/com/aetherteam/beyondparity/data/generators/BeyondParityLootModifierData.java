package com.aetherteam.beyondparity.data.generators;

import com.aetherteam.aether.entity.AetherEntityTypes;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import com.aetherteam.nitrogen.loot.modifiers.AddEntityDropsModifier;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;

import java.util.concurrent.CompletableFuture;

public class BeyondParityLootModifierData extends GlobalLootModifierProvider {
    public BeyondParityLootModifierData(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, AetherBeyondParity.MODID);
    }

    @Override
    protected void start() {
        this.add("golden_swet_ball", new AddEntityDropsModifier(
                new ItemStack(BeyondParityItems.GOLDEN_SWET_BALL.get()),
                new LootItemFunction[] {
                        SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 1.0F)).build(),
                        EnchantedCountIncreaseFunction.lootingMultiplier(this.registries, UniformGenerator.between(0.0F, 1.0F)).build()
                },
                new LootItemCondition[] {
                        LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().of(AetherEntityTypes.GOLDEN_SWET.get())).build()
                })
        );
    }
}
