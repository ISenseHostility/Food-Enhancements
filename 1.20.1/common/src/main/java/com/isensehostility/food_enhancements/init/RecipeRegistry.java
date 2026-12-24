package com.isensehostility.food_enhancements.init;

import com.isensehostility.food_enhancements.recipe.CaramelAppleRecipe;
import com.isensehostility.food_enhancements.recipe.DamageToolShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.IceCreamRecipe;
import com.isensehostility.food_enhancements.recipe.JellyRecipe;
import com.isensehostility.food_enhancements.recipe.NoRemainderShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.WaterBottleShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.WrappedShapelessSerializer;
import net.blay09.mods.balm.api.DeferredObject;
import net.blay09.mods.balm.api.recipe.BalmRecipes;
import net.minecraft.world.item.crafting.RecipeSerializer;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

public class RecipeRegistry {

    public static DeferredObject<RecipeSerializer<CaramelAppleRecipe>> CARAMEL_APPLE;
    public static DeferredObject<RecipeSerializer<JellyRecipe>> JELLY;
    public static DeferredObject<RecipeSerializer<IceCreamRecipe>> ICE_CREAM;
    public static DeferredObject<RecipeSerializer<NoRemainderShapelessRecipe>> NO_REMAINDER;
    public static DeferredObject<RecipeSerializer<WaterBottleShapelessRecipe>> WATER_BOTTLE;
    public static DeferredObject<RecipeSerializer<DamageToolShapelessRecipe>> DAMAGE_TOOL;

    public static void initialize(BalmRecipes recipes) {
        CARAMEL_APPLE = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(CaramelAppleRecipe::new), id("caramel_apple"));
        JELLY = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(JellyRecipe::new), id("jelly"));
        ICE_CREAM = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(IceCreamRecipe::new), id("ice_cream"));
        NO_REMAINDER = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(NoRemainderShapelessRecipe::new), id("crafting_shapeless_no_remainder"));
        WATER_BOTTLE = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(WaterBottleShapelessRecipe::new), id("crafting_shapeless_water_bottle"));
        DAMAGE_TOOL = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(DamageToolShapelessRecipe::new), id("crafting_shapeless_damage_tool"));
    }
}
