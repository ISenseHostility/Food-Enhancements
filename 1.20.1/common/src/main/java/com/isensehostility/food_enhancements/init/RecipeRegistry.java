package com.isensehostility.food_enhancements.init;

import com.isensehostility.food_enhancements.recipe.CaramelAppleRecipe;
import com.isensehostility.food_enhancements.recipe.DamageToolShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.JellyRecipe;
import com.isensehostility.food_enhancements.recipe.NoRemainderShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.WrappedShapelessSerializer;
import net.blay09.mods.balm.api.DeferredObject;
import net.blay09.mods.balm.api.recipe.BalmRecipes;
import net.minecraft.world.item.crafting.RecipeSerializer;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

public class RecipeRegistry {

    public static DeferredObject<RecipeSerializer<CaramelAppleRecipe>> CARAMEL_APPLE;
    public static DeferredObject<RecipeSerializer<JellyRecipe>> JELLY;
    public static DeferredObject<RecipeSerializer<NoRemainderShapelessRecipe>> NO_REMAINDER;
    public static DeferredObject<RecipeSerializer<DamageToolShapelessRecipe>> DAMAGE_TOOL;

    public static void initialize(BalmRecipes recipes) {
        CARAMEL_APPLE = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(CaramelAppleRecipe::new), id("caramel_apple"));
        JELLY = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(JellyRecipe::new), id("jelly"));
        NO_REMAINDER = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(NoRemainderShapelessRecipe::new), id("crafting_shapeless_no_remainder"));
        DAMAGE_TOOL = recipes.registerRecipeSerializer(() -> new WrappedShapelessSerializer<>(DamageToolShapelessRecipe::new), id("crafting_shapeless_damage_tool"));
    }
}
