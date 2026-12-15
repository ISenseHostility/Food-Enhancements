package com.isensehostility.food_enhancements;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.init.RecipeRegistry;
import net.blay09.mods.balm.api.Balm;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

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
}
