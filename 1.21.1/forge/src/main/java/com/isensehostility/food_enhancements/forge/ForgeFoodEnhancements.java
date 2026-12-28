package com.isensehostility.food_enhancements.forge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.forge.client.ForgeFoodEnhancementsClient;
import com.isensehostility.food_enhancements.item.AnimalFeeding;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.item.Milking;
import com.isensehostility.food_enhancements.loot.LootInjections;
import com.isensehostility.food_enhancements.village.ModTrades;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.forge.ForgeLoadContext;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.ComposterBlock;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.village.VillagerTradesEvent;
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

        modEventBus.addListener(this::onBuildCreativeTab);
        modEventBus.addListener(this::onCommonSetup);
        MinecraftForge.EVENT_BUS.addListener(this::onLootTableLoad);
        MinecraftForge.EVENT_BUS.addListener(this::onVillagerTrades);
        MinecraftForge.EVENT_BUS.addListener(this::onEntityInteract);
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
            ItemStack previous = plain;
            for (ItemStack variant : FoodVariants.creativeTabStacks(item)) {
                event.getEntries().putAfter(previous, variant, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
                previous = variant;
            }
            event.getEntries().remove(plain);
        }
    }
}
