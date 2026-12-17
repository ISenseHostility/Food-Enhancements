package com.isensehostility.food_enhancements.fabric;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.api.EmptyLoadContext;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;

public class FabricFoodEnhancements implements ModInitializer {

    @Override
    public void onInitialize() {
        Balm.initializeMod(FoodEnhancements.MOD_ID, EmptyLoadContext.INSTANCE, FoodEnhancements::initialize);
        FoodEnhancements.forEachCompostable(CompostingChanceRegistry.INSTANCE::add);

        // Every table, including ones a mod or data pack supplies, the same as on Forge and NeoForge.
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            for (var injection : LootInjections.injectionsFor(key.location())) {
                tableBuilder.withPool(LootInjections.pool(injection));
            }
        });
    }
}
