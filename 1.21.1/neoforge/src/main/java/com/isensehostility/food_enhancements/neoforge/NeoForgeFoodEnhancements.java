package com.isensehostility.food_enhancements.neoforge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.neoforge.NeoForgeLoadContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.LootTableLoadEvent;

/**
 * NeoForge reads composter chances from the {@code neoforge:compostables} data map, which
 * tools/generate_data.py writes into the mod's data, so there is nothing to register here.
 */
@Mod(FoodEnhancements.MOD_ID)
public class NeoForgeFoodEnhancements {

    public NeoForgeFoodEnhancements(IEventBus modEventBus) {
        Balm.initializeMod(FoodEnhancements.MOD_ID, new NeoForgeLoadContext(modEventBus), FoodEnhancements::initialize);

        NeoForge.EVENT_BUS.addListener(this::onLootTableLoad);
    }

    private void onLootTableLoad(LootTableLoadEvent event) {
        for (ResourceKey<LootTable> injection : LootInjections.injectionsFor(event.getName())) {
            // Pool names must be unique within a table, so each injection is named after its table.
            event.getTable().addPool(LootInjections.pool(injection).name(injection.location().toString()).build());
        }
    }
}
