package com.isensehostility.food_enhancements.fabric;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.fabric.platform.runtime.FabricLoadContext;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;

public class FabricFoodEnhancements implements ModInitializer {

    @Override
    public void onInitialize() {
        Balm.initializeMod(FoodEnhancements.MOD_ID, FabricLoadContext.INSTANCE, new FoodEnhancements(FabricCreativeModeTab::builder));

        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            // Only the game's own tables: a data pack that replaces one stays in full control of it.
            if (source.isBuiltin()) {
                LootInjections.poolFor(key.identifier(), registries.lookupOrThrow(Registries.LOOT_TABLE)).ifPresent(tableBuilder::withPool);
            }
        });
    }
}
