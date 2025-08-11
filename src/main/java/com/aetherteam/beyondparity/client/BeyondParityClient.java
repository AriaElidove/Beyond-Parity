package com.aetherteam.beyondparity.client;

import com.aetherteam.beyondparity.AetherBeyondParity;
import com.aetherteam.beyondparity.client.gui.screen.inventory.HolystoneFurnaceScreen;
import com.aetherteam.beyondparity.client.renderer.BeyondParityRenderers;
import com.aetherteam.beyondparity.inventory.menu.BeyondParityMenuTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@Mod(value = AetherBeyondParity.MODID, dist = Dist.CLIENT)
public class BeyondParityClient {
    public BeyondParityClient(ModContainer mod, IEventBus bus) {
        bus.addListener(BeyondParityClient::clientSetup);
        bus.addListener(BeyondParityClient::registerGuiFactories);

        BeyondParityRenderers.listener(bus);
    }

    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            BeyondParityAtlases.registerSkyrootChestAtlases();
        });
    }

    public static void registerGuiFactories(RegisterMenuScreensEvent event) {
        event.register(BeyondParityMenuTypes.HOLYSTONE_FURNACE.get(), HolystoneFurnaceScreen::new);
    }
}
