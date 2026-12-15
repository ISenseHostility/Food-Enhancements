package com.isensehostility.food_enhancements.fabric;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.api.EmptyLoadContext;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;

public class FabricFoodEnhancements implements ModInitializer {

    @Override
    public void onInitialize() {
        Balm.initializeMod(FoodEnhancements.MOD_ID, EmptyLoadContext.INSTANCE, FoodEnhancements::initialize);

        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, tableBuilder, source) -> {
            // Only the game's own tables: a data pack that replaces one stays in full control of it.
            if (source.isBuiltin()) {
                LootInjections.poolFor(id).ifPresent(tableBuilder::withPool);
            }
        });
    }
}
