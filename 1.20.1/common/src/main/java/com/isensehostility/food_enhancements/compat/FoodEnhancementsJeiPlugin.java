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
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * Shows each Caramel Apple and Jelly variant on its own in JEI, and adds an information page to the
 * items that only come from mobs, leaves and loot, which have no recipe to look up. JEI finds this class
 * through the annotation on Forge and NeoForge, and through the "jei_mod_plugin" entrypoint on Fabric;
 * nothing else loads it, so the mod runs without JEI.
 */
@JeiPlugin
public class FoodEnhancementsJeiPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return FoodEnhancements.id("jei_plugin");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        registration.registerSubtypeInterpreter(ItemRegistry.CARAMEL_APPLE.get(), new VariantInterpreter(FoodVariants.APPLE_TYPE));
        registration.registerSubtypeInterpreter(ItemRegistry.JELLY.get(), new VariantInterpreter(FoodVariants.JELLY_TYPE));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        info(registration, ItemRegistry.SPIDER_LEG.get(), "spider_leg");
        info(registration, ItemRegistry.CAVE_SPIDER_LEG.get(), "cave_spider_leg");
        info(registration, ItemRegistry.SQUID_TENTACLE.get(), "squid_tentacle");
        info(registration, ItemRegistry.GLOW_SQUID_TENTACLE.get(), "glow_squid_tentacle");
        info(registration, ItemRegistry.BAT_WING.get(), "bat_wing");
        info(registration, ItemRegistry.ILLAGER_FLESH.get(), "illager_flesh");
        info(registration, ItemRegistry.GREEN_APPLE.get(), "green_apple");
    }

    private static void info(IRecipeRegistration registration, Item item, String name) {
        // The same text EMI shows, from assets/food_enhancements/recipe/additions/.
        registration.addIngredientInfo(item, Component.translatable("info." + FoodEnhancements.MOD_ID + "." + name));
    }

    /**
     * Tells the variants apart in the ingredient list, but not when looking up recipes: the same
     * recipe makes every colour, so it shows up for each of them.
     */
    private record VariantInterpreter(String key) implements ISubtypeInterpreter<ItemStack> {

        @Override
        public Object getSubtypeData(ItemStack stack, UidContext context) {
            int variant = FoodVariants.get(stack, key);
            return context == UidContext.Ingredient && variant != 0 ? variant : null;
        }

        @Override
        public String getLegacyStringSubtypeInfo(ItemStack stack, UidContext context) {
            Object data = getSubtypeData(stack, context);
            return data != null ? data.toString() : "";
        }
    }
}
