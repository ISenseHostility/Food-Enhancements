package com.isensehostility.food_enhancements.compat;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.init.ItemRegistry;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;

import java.util.function.BiConsumer;

/**
 * The items that come from mobs, leaves and loot, which have no recipe to look up, or that have another
 * way to get them, and the text of the information page each recipe viewer shows for them. JEI and REI get the pages from the mod's
 * plugins; EMI reads the same text from assets/food_enhancements/recipe/additions/.
 */
public final class ItemInformation {

    private ItemInformation() {
    }

    public static void forEach(BiConsumer<Item, Component> page) {
        page(page, ItemRegistry.SPIDER_LEG.value(), "spider_leg");
        page(page, ItemRegistry.CAVE_SPIDER_LEG.value(), "cave_spider_leg");
        page(page, ItemRegistry.SQUID_TENTACLE.value(), "squid_tentacle");
        page(page, ItemRegistry.GLOW_SQUID_TENTACLE.value(), "glow_squid_tentacle");
        page(page, ItemRegistry.BAT_WING.value(), "bat_wing");
        page(page, ItemRegistry.ILLAGER_FLESH.value(), "illager_flesh");
        page(page, ItemRegistry.GREEN_APPLE.value(), "green_apple");
        page(page, ItemRegistry.BOWL_OF_WATER.value(), "bowl_of_water");
        page(page, ItemRegistry.MILK_BOTTLE.value(), "milk_bottle");
    }

    private static void page(BiConsumer<Item, Component> page, Item item, String name) {
        page.accept(item, Component.translatable("info." + FoodEnhancements.MOD_ID + "." + name));
    }
}
