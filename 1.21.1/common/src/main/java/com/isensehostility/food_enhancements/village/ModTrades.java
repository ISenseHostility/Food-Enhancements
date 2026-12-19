package com.isensehostility.food_enhancements.village;

import com.isensehostility.food_enhancements.init.Trades;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.item.trading.MerchantOffer;

/**
 * Turns the trades in {@link Trades}, which tools/generate_data.py writes from shared/data/villager_trade/,
 * into vanilla trade listings for the loaders to register. Minecraft 26.1 and newer load the same trades
 * from data instead.
 */
public final class ModTrades {

    /** Receives one of the mod's trades. */
    @FunctionalInterface
    public interface Listener {
        void accept(ResourceLocation profession, int level, VillagerTrades.ItemListing listing);
    }

    private ModTrades() {
    }

    /** Calls the listener with each trade, the profession that offers it and the level it unlocks at. */
    public static void forEach(Listener listener) {
        for (Trades.Trade trade : Trades.TRADES) {
            listener.accept(ResourceLocation.parse(trade.profession()), trade.level(), listing(trade));
        }
    }

    private static VillagerTrades.ItemListing listing(Trades.Trade trade) {
        // The items are looked up when a villager gets the trade, by which time every mod's items are registered.
        return (trader, random) -> new MerchantOffer(
                new ItemCost(item(trade.wants()), trade.wantsCount()),
                new ItemStack(item(trade.gives()), trade.givesCount()),
                trade.maxUses(), trade.xp(), trade.priceMultiplier());
    }

    private static Item item(String id) {
        return BuiltInRegistries.ITEM.get(ResourceLocation.parse(id));
    }
}
