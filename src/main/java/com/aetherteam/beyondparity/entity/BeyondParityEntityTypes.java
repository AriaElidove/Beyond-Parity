package com.aetherteam.beyondparity.entity;

import com.aetherteam.aether.entity.monster.dungeon.Mimic;
import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.entity.monster.dungeon.SkyrootMimic;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BeyondParityEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, AetherBeyondParity.MODID);

    // Hostile Mobs
    public static final DeferredHolder<EntityType<?>, EntityType<SkyrootMimic>> SKYROOT_MIMIC = ENTITY_TYPES.register("skyroot_mimic",
            () -> EntityType.Builder.of(SkyrootMimic::new, MobCategory.MONSTER).sized(1.0F, 2.0F).clientTrackingRange(8).build("skyroot_mimic"));

    public static void listen(IEventBus bus) {
        bus.addListener(BeyondParityEntityTypes::registerEntityAttributes);
    }

    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(BeyondParityEntityTypes.SKYROOT_MIMIC.get(), Mimic.createMobAttributes().build());
    }
}
