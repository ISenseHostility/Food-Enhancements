package com.isensehostility.food_enhancements.fabric;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.item.AnimalFeeding;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.item.Milking;
import com.isensehostility.food_enhancements.loot.LootInjections;
import com.isensehostility.food_enhancements.village.ModTrades;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.api.EmptyLoadContext;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;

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

        // Balm adds the plain Caramel Apple, Jelly and Ice Cream to the tab; list each variant instead, so recipe viewers show every colour.
        ItemGroupEvents.modifyEntriesEvent(ResourceKey.create(Registries.CREATIVE_MODE_TAB, FoodEnhancements.id(FoodEnhancements.MOD_ID)))
                .register(entries -> {
                    FoodVariants.expandInTab(entries.getDisplayStacks());
                    FoodVariants.expandInTab(entries.getSearchTabStacks());
                });

        ModTrades.forEach((profession, level, listing) -> TradeOfferHelper.registerVillagerOffers(
                BuiltInRegistries.VILLAGER_PROFESSION.get(profession), level, offers -> offers.add(listing)));

        // The client only tells the server about a click that ends in SUCCESS.
        UseEntityCallback.EVENT.register((player, level, hand, entity, hit) ->
                AnimalFeeding.feed(player, hand, entity) || Milking.milk(player, hand, entity) ? InteractionResult.SUCCESS : InteractionResult.PASS);
    }
}
