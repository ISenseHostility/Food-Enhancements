package com.isensehostility.food_enhancements.neoforge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.neoforge.platform.runtime.NeoForgeLoadContext;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.LootTableLoadEvent;

@Mod(FoodEnhancements.MOD_ID)
public class NeoForgeFoodEnhancements {

    public NeoForgeFoodEnhancements(ModContainer modContainer, IEventBus modEventBus) {
        Balm.initializeMod(FoodEnhancements.MOD_ID, new NeoForgeLoadContext(modContainer, modEventBus), new FoodEnhancements(CreativeModeTab::builder));

        NeoForge.EVENT_BUS.addListener(this::onLootTableLoad);
    }

    private void onLootTableLoad(LootTableLoadEvent event) {
        for (ResourceKey<LootTable> injection : LootInjections.injectionsFor(event.getName())) {
            // Pool names must be unique within a table, so each injection is named after its table.
            event.getTable().addPool(LootInjections.pool(injection, event.getRegistries().lookupOrThrow(Registries.LOOT_TABLE))
                    .name(injection.identifier().toString()).build());
        }
    }
}
