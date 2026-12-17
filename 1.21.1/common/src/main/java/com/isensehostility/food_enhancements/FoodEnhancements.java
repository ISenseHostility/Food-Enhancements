package com.isensehostility.food_enhancements;

import com.isensehostility.food_enhancements.init.Compostables;
import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.init.RecipeRegistry;
import net.blay09.mods.balm.api.Balm;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.BiConsumer;

/**
 * Loader-independent entry point. Each loader calls {@link #initialize()} through Balm.
 */
public class FoodEnhancements {

    public static final String MOD_ID = "food_enhancements";

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public static void initialize() {
        Balm.getItems().registerCreativeModeTab(() -> new ItemStack(ItemRegistry.SQUID_TENTACLE.get()), id(MOD_ID));
        ItemRegistry.initialize(Balm.getItems());
        RecipeRegistry.initialize(Balm.getRecipes());
    }

    /**
     * Hands each item a composter accepts, with its chance to add a layer, to the loader's
     * composter registry. Call once the items are registered.
     */
    public static void forEachCompostable(BiConsumer<Item, Float> registrar) {
        Compostables.CHANCES.forEach((name, chance) -> registrar.accept(
                BuiltInRegistries.ITEM.getOptional(id(name))
                        .orElseThrow(() -> new IllegalStateException("Compostable item " + id(name) + " is not registered")),
                chance));
    }
}
