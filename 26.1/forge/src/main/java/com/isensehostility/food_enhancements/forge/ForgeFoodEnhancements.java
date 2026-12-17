package com.isensehostility.food_enhancements.forge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.forge.platform.runtime.ForgeLoadContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FoodEnhancements.MOD_ID)
public class ForgeFoodEnhancements {

    public ForgeFoodEnhancements(FMLJavaModLoadingContext context) {
        Balm.initializeMod(FoodEnhancements.MOD_ID, new ForgeLoadContext(context.getModBusGroup()), new FoodEnhancements());

        FMLCommonSetupEvent.getBus(context.getModBusGroup()).addListener(ForgeFoodEnhancements::onCommonSetup);
        LootTableLoadEvent.BUS.addListener(ForgeFoodEnhancements::onLootTableLoad);
    }

    private static void onCommonSetup(FMLCommonSetupEvent event) {
        // The composter's map is not thread-safe, so fill it on the main thread.
        event.enqueueWork(() -> FoodEnhancements.forEachCompostable(
                (item, chance) -> ComposterBlock.COMPOSTABLES.put(item, chance.floatValue())));
    }

    private static void onLootTableLoad(LootTableLoadEvent event) {
        for (ResourceKey<LootTable> injection : LootInjections.injectionsFor(event.getName())) {
            // Pool names must be unique within a table, so each injection is named after its table.
            event.getTable().addPool(LootInjections.pool(injection).name(injection.identifier().toString()).build());
        }
    }
}
