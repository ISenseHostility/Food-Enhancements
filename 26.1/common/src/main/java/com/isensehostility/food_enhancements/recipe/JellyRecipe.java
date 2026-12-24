package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

import java.util.List;

/** Jelly takes its colour from the flavouring that went into it. */
public class JellyRecipe extends VariantShapelessRecipe {

    public JellyRecipe(Recipe.CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo,
                       ItemStackTemplate result, List<Ingredient> ingredients) {
        super(commonInfo, bookInfo, result, ingredients);
    }

    @Override
    protected String variantKey() {
        return FoodVariants.JELLY_TYPE;
    }

    @Override
    protected int variantOf(ItemStack ingredient) {
        return Flavour.variantOf(ingredient);
    }

    @Override
    public RecipeSerializer<ShapelessRecipe> getSerializer() {
        return RecipeRegistry.JELLY.value();
    }
}
