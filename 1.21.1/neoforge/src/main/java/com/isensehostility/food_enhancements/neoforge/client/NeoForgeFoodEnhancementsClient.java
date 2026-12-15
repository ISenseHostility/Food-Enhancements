package com.isensehostility.food_enhancements.neoforge.client;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.client.FoodEnhancementsClient;
import net.blay09.mods.balm.api.client.BalmClient;
import net.blay09.mods.balm.neoforge.NeoForgeLoadContext;
import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = FoodEnhancements.MOD_ID, dist = Dist.CLIENT)
public class NeoForgeFoodEnhancementsClient {

    public NeoForgeFoodEnhancementsClient(IEventBus modEventBus) {
        BalmClient.initializeMod(FoodEnhancements.MOD_ID, new NeoForgeLoadContext(modEventBus), FoodEnhancementsClient::initialize);
        modEventBus.addListener(FMLClientSetupEvent.class, event ->
                event.enqueueWork(() -> FoodEnhancementsClient.registerItemProperties(ItemProperties::register)));
    }
}
