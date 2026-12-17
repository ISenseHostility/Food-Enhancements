package com.isensehostility.food_enhancements.forge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.forge.client.ForgeFoodEnhancementsClient;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.forge.ForgeLoadContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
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

        modEventBus.addListener(this::onCommonSetup);
        MinecraftForge.EVENT_BUS.addListener(this::onLootTableLoad);
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        // The composter's map is not thread-safe, so fill it on the main thread.
        event.enqueueWork(() -> FoodEnhancements.forEachCompostable(
                (item, chance) -> ComposterBlock.COMPOSTABLES.put(item, chance.floatValue())));
    }

    private void onLootTableLoad(LootTableLoadEvent event) {
        for (ResourceKey<LootTable> injection : LootInjections.injectionsFor(event.getName())) {
            // Pool names must be unique within a table, so each injection is named after its table.
            event.getTable().addPool(LootInjections.pool(injection).name(injection.location().toString()).build());
        }
    }
}
