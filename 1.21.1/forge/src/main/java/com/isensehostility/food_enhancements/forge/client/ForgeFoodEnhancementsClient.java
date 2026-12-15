package com.isensehostility.food_enhancements.forge.client;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.client.FoodEnhancementsClient;
import net.blay09.mods.balm.api.client.BalmClient;
import net.blay09.mods.balm.forge.ForgeLoadContext;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

public class ForgeFoodEnhancementsClient {

    public static void initialize(ForgeLoadContext context, IEventBus modEventBus) {
        BalmClient.initializeMod(FoodEnhancements.MOD_ID, context, FoodEnhancementsClient::initialize);
        modEventBus.addListener(ForgeFoodEnhancementsClient::onClientSetup);
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> FoodEnhancementsClient.registerItemProperties(ItemProperties::register));
    }
}
