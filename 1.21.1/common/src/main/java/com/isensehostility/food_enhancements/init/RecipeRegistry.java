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
        CARAMEL_APPLE = recipes.registerRecipeSerializer(() -> WrappedShapelessSerializer.of(CaramelAppleRecipe::new), id("caramel_apple"));
        JELLY = recipes.registerRecipeSerializer(() -> WrappedShapelessSerializer.of(JellyRecipe::new), id("jelly"));
        ICE_CREAM = recipes.registerRecipeSerializer(() -> WrappedShapelessSerializer.of(IceCreamRecipe::new), id("ice_cream"));
        NO_REMAINDER = recipes.registerRecipeSerializer(() -> WrappedShapelessSerializer.of(NoRemainderShapelessRecipe::new), id("crafting_shapeless_no_remainder"));
        WATER_BOTTLE = recipes.registerRecipeSerializer(() -> WrappedShapelessSerializer.of(WaterBottleShapelessRecipe::new), id("crafting_shapeless_water_bottle"));
        DAMAGE_TOOL = recipes.registerRecipeSerializer(() -> WrappedShapelessSerializer.of(DamageToolShapelessRecipe::new), id("crafting_shapeless_damage_tool"));
    }
}
