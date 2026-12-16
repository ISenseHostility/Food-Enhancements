package com.isensehostility.food_enhancements.init;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.recipe.CaramelAppleRecipe;
import com.isensehostility.food_enhancements.recipe.CustomShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.JellyRecipe;
import com.isensehostility.food_enhancements.recipe.NoRemainderShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.WaterBottleShapelessRecipe;
import net.blay09.mods.balm.core.BalmRegistrar;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/**
 * The mod's recipe serializers. They are plain objects, so recipes return them directly instead of
 * looking them up again in the registry.
 */
public class RecipeRegistry {

    public static final RecipeSerializer<ShapelessRecipe> CARAMEL_APPLE = CustomShapelessRecipe.serializer(CaramelAppleRecipe::new);
    public static final RecipeSerializer<ShapelessRecipe> JELLY = CustomShapelessRecipe.serializer(JellyRecipe::new);
    public static final RecipeSerializer<ShapelessRecipe> NO_REMAINDER = CustomShapelessRecipe.serializer(NoRemainderShapelessRecipe::new);
    public static final RecipeSerializer<ShapelessRecipe> WATER_BOTTLE = CustomShapelessRecipe.serializer(WaterBottleShapelessRecipe::new);

    public static void initialize(BalmRegistrar registrar) {
        BalmRegistrar.Scoped<RecipeSerializer<?>> serializers = registrar.scoped(Registries.RECIPE_SERIALIZER, FoodEnhancements.MOD_ID);
        serializers.register("caramel_apple", id -> CARAMEL_APPLE);
        serializers.register("jelly", id -> JELLY);
        serializers.register("crafting_shapeless_no_remainder", id -> NO_REMAINDER);
        serializers.register("crafting_shapeless_water_bottle", id -> WATER_BOTTLE);
    }
}
