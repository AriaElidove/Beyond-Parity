package com.aetherteam.beyondparity;

import com.aetherteam.aether.world.structurepiece.AetherStructurePieceTypes;
import com.aetherteam.beyondparity.block.BeyondParityBlocks;
import com.aetherteam.beyondparity.blockentity.BeyondParityBlockEntityTypes;
import com.aetherteam.beyondparity.data.BeyondParityData;
import com.aetherteam.beyondparity.entity.BeyondParityEntityTypes;
import com.aetherteam.beyondparity.event.listeners.ToolAbilityListener;
import com.aetherteam.beyondparity.inventory.menu.BeyondParityMenuTypes;
import com.aetherteam.beyondparity.item.BeyondParityCreativeTabs;
import com.aetherteam.beyondparity.item.BeyondParityItems;
import com.aetherteam.beyondparity.mixin.BeyondParityMixinHooks;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(BeyondParity.MODID)
public class BeyondParity { //todo programmer art resource pack
    public static final String MODID = "aether_beyond_parity";
    public static final Logger LOGGER = LogUtils.getLogger();

    public BeyondParity(ModContainer mod, IEventBus bus) {
        bus.addListener(this::commonSetup);
        bus.addListener(BeyondParityData::dataSetup);

        bus.addListener(BeyondParityCreativeTabs::buildCreativeModeTabs);

        BeyondParityEntityTypes.listen(bus);

        this.eventSetup(NeoForge.EVENT_BUS);

        DeferredRegister<?>[] registers = {
                BeyondParityBlocks.BLOCKS,
                BeyondParityItems.ITEMS,
                BeyondParityEntityTypes.ENTITY_TYPES,
                BeyondParityMenuTypes.MENU_TYPES,
                BeyondParityBlockEntityTypes.BLOCK_ENTITY_TYPES
        };

        for (DeferredRegister<?> register : registers) {
            register.register(bus);
        }
    }

    public void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            BeyondParityBlocks.registerFlammability();

            BeyondParityMixinHooks.ROOMS_TO_REPLACE_CHESTS_IN.add(AetherStructurePieceTypes.SILVER_DUNGEON_ROOM.get());
            BeyondParityMixinHooks.ROOMS_TO_REPLACE_CHESTS_IN.add(AetherStructurePieceTypes.BRONZE_DUNGEON_ROOM.get());
        });
    }

    public void eventSetup(IEventBus neoBus) {
        ToolAbilityListener.listen(neoBus);
    }
}
