package com.isensehostility.food_enhancements.forge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.forge.platform.runtime.ForgeLoadContext;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FoodEnhancements.MOD_ID)
public class ForgeFoodEnhancements {

    public ForgeFoodEnhancements(FMLJavaModLoadingContext context) {
        Balm.initializeMod(FoodEnhancements.MOD_ID, new ForgeLoadContext(context.getModBusGroup()), new FoodEnhancements());

        LootTableLoadEvent.BUS.addListener(ForgeFoodEnhancements::onLootTableLoad);
    }

    private static void onLootTableLoad(LootTableLoadEvent event) {
        LootInjections.poolFor(event.getName()).ifPresent(pool ->
                event.getTable().addPool(pool.name(FoodEnhancements.MOD_ID + ":inject").build()));
    }
}
