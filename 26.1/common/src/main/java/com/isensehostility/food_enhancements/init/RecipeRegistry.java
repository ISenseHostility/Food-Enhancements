package com.isensehostility.food_enhancements.init;

import com.isensehostility.food_enhancements.recipe.CaramelAppleRecipe;
import com.isensehostility.food_enhancements.recipe.CustomShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.DamageToolShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.IceCreamRecipe;
import com.isensehostility.food_enhancements.recipe.JellyRecipe;
import com.isensehostility.food_enhancements.recipe.NoRemainderShapelessRecipe;
import com.isensehostility.food_enhancements.recipe.WaterBottleShapelessRecipe;
import net.blay09.mods.balm.world.item.crafting.BalmRecipeTypeRegistrar;
import net.minecraft.core.Holder;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

public class RecipeRegistry {

    public static Holder<RecipeSerializer<ShapelessRecipe>> CARAMEL_APPLE;
    public static Holder<RecipeSerializer<ShapelessRecipe>> JELLY;
    public static Holder<RecipeSerializer<ShapelessRecipe>> ICE_CREAM;
    public static Holder<RecipeSerializer<ShapelessRecipe>> NO_REMAINDER;
    public static Holder<RecipeSerializer<ShapelessRecipe>> WATER_BOTTLE;
    public static Holder<RecipeSerializer<ShapelessRecipe>> DAMAGE_TOOL;

    public static void initialize(BalmRecipeTypeRegistrar recipes) {
        CARAMEL_APPLE = register(recipes, "caramel_apple", CustomShapelessRecipe.serializer(CaramelAppleRecipe::new));
        JELLY = register(recipes, "jelly", CustomShapelessRecipe.serializer(JellyRecipe::new));
        ICE_CREAM = register(recipes, "ice_cream", CustomShapelessRecipe.serializer(IceCreamRecipe::new));
        NO_REMAINDER = register(recipes, "crafting_shapeless_no_remainder", CustomShapelessRecipe.serializer(NoRemainderShapelessRecipe::new));
        WATER_BOTTLE = register(recipes, "crafting_shapeless_water_bottle", CustomShapelessRecipe.serializer(WaterBottleShapelessRecipe::new));
        DAMAGE_TOOL = register(recipes, "crafting_shapeless_damage_tool", CustomShapelessRecipe.serializer(DamageToolShapelessRecipe::new));
    }

    private static Holder<RecipeSerializer<ShapelessRecipe>> register(BalmRecipeTypeRegistrar recipes, String name, RecipeSerializer<ShapelessRecipe> serializer) {
        return recipes.<CraftingInput, ShapelessRecipe>registerSerializer(name, id -> serializer).asHolder();
    }
}
