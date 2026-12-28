package com.isensehostility.food_enhancements.neoforge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.item.AnimalFeeding;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.item.Milking;
import com.isensehostility.food_enhancements.loot.LootInjections;
import com.isensehostility.food_enhancements.village.ModTrades;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.neoforge.NeoForgeLoadContext;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;

/**
 * NeoForge reads composter chances from the {@code neoforge:compostables} data map, which
 * tools/generate_data.py writes into the mod's data, so there is nothing to register here.
 */
@Mod(FoodEnhancements.MOD_ID)
public class NeoForgeFoodEnhancements {

    public NeoForgeFoodEnhancements(IEventBus modEventBus) {
        Balm.initializeMod(FoodEnhancements.MOD_ID, new NeoForgeLoadContext(modEventBus), FoodEnhancements::initialize);

        modEventBus.addListener(this::onBuildCreativeTab);
        NeoForge.EVENT_BUS.addListener(this::onLootTableLoad);
        NeoForge.EVENT_BUS.addListener(this::onVillagerTrades);
        NeoForge.EVENT_BUS.addListener(this::onEntityInteract);
    }

    private void onLootTableLoad(LootTableLoadEvent event) {
        for (ResourceKey<LootTable> injection : LootInjections.injectionsFor(event.getName())) {
            // Pool names must be unique within a table, so each injection is named after its table.
            event.getTable().addPool(LootInjections.pool(injection).name(injection.location().toString()).build());
        }
    }

    private void onVillagerTrades(VillagerTradesEvent event) {
        ResourceLocation type = BuiltInRegistries.VILLAGER_PROFESSION.getKey(event.getType());
        ModTrades.forEach((profession, level, listing) -> {
            if (profession.equals(type)) {
                event.getTrades().get(level).add(listing);
            }
        });
    }

    private void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        if (AnimalFeeding.feed(event.getEntity(), event.getHand(), event.getTarget())
                || Milking.milk(event.getEntity(), event.getHand(), event.getTarget())) {
            event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide));
            event.setCanceled(true);
        }
    }

    /** Balm adds the plain Caramel Apple, Jelly and Ice Cream to the tab; list each variant instead, so recipe viewers show every colour. */
    private void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (!event.getTabKey().location().equals(FoodEnhancements.id(FoodEnhancements.MOD_ID))) {
            return;
        }
        for (Item item : FoodVariants.itemsWithVariants()) {
            ItemStack plain = new ItemStack(item);
            if (!event.getParentEntries().contains(plain)) {
                continue;
            }
            ItemStack previous = plain;
            for (ItemStack variant : FoodVariants.creativeTabStacks(item)) {
                event.insertAfter(previous, variant, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                previous = variant;
            }
            event.remove(plain, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }
}
