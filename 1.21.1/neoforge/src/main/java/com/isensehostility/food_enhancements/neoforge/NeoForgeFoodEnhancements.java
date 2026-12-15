package com.isensehostility.food_enhancements.neoforge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.neoforge.NeoForgeLoadContext;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.LootTableLoadEvent;

@Mod(FoodEnhancements.MOD_ID)
public class NeoForgeFoodEnhancements {

    public NeoForgeFoodEnhancements(IEventBus modEventBus) {
        Balm.initializeMod(FoodEnhancements.MOD_ID, new NeoForgeLoadContext(modEventBus), FoodEnhancements::initialize);

        NeoForge.EVENT_BUS.addListener(this::onLootTableLoad);
    }

    private void onLootTableLoad(LootTableLoadEvent event) {
        LootInjections.poolFor(event.getName()).ifPresent(pool ->
                event.getTable().addPool(pool.name(FoodEnhancements.MOD_ID + ":inject").build()));
    }
}
