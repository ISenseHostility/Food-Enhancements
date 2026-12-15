package com.isensehostility.food_enhancements.forge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.forge.client.ForgeFoodEnhancementsClient;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.forge.ForgeLoadContext;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(FoodEnhancements.MOD_ID)
public class ForgeFoodEnhancements {

    @SuppressWarnings("removal")
    public ForgeFoodEnhancements() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ForgeLoadContext context = new ForgeLoadContext(modEventBus);
        Balm.initializeMod(FoodEnhancements.MOD_ID, context, FoodEnhancements::initialize);
        if (FMLEnvironment.dist.isClient()) {
            ForgeFoodEnhancementsClient.initialize(context, modEventBus);
        }

        MinecraftForge.EVENT_BUS.addListener(this::onLootTableLoad);
    }

    private void onLootTableLoad(LootTableLoadEvent event) {
        LootInjections.poolFor(event.getName()).ifPresent(pool ->
                event.getTable().addPool(pool.name(FoodEnhancements.MOD_ID + ":inject").build()));
    }
}
