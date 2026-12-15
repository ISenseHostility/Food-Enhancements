package com.isensehostility.food_enhancements.fabric.client;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.client.FoodEnhancementsClient;
import net.blay09.mods.balm.api.EmptyLoadContext;
import net.blay09.mods.balm.api.client.BalmClient;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.item.ItemProperties;

public class FabricFoodEnhancementsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        BalmClient.initializeMod(FoodEnhancements.MOD_ID, EmptyLoadContext.INSTANCE, FoodEnhancementsClient::initialize);
        FoodEnhancementsClient.registerItemProperties(ItemProperties::register);
    }
}
