package com.isensehostility.food_enhancements.compat;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.ingredients.subtypes.ISubtypeInterpreter;
import mezz.jei.api.ingredients.subtypes.UidContext;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/**
 * Shows each Caramel Apple, Jelly and Ice Cream variant on its own in JEI, and adds an information page to the
 * items that only come from mobs, leaves and loot, which have no recipe to look up. JEI finds this class
 * through the annotation on Forge and NeoForge, and through the "jei_mod_plugin" entrypoint on Fabric;
 * nothing else loads it, so the mod runs without JEI.
 */
@JeiPlugin
public class FoodEnhancementsJeiPlugin implements IModPlugin {

    @Override
    public Identifier getPluginUid() {
        return FoodEnhancements.id("jei_plugin");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        registration.registerSubtypeInterpreter(ItemRegistry.CARAMEL_APPLE.value(), variants(FoodVariants.APPLE_TYPE));
        registration.registerSubtypeInterpreter(ItemRegistry.JELLY.value(), variants(FoodVariants.JELLY_TYPE));
        registration.registerSubtypeInterpreter(ItemRegistry.ICE_CREAM.value(), variants(FoodVariants.ICE_CREAM_TYPE));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        ItemInformation.forEach((item, text) -> registration.addIngredientInfo(item, text));
    }

    /**
     * Tells the variants apart in the ingredient list, but not when looking up recipes: the same
     * recipe makes every colour, so it shows up for each of them.
     */
    private static ISubtypeInterpreter<ItemStack> variants(String key) {
        return (stack, context) -> {
            int variant = FoodVariants.get(stack, key);
            return context == UidContext.Ingredient && variant != 0 ? variant : null;
        };
    }
}
