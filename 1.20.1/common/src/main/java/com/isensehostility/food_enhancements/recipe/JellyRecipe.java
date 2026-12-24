package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/** Jelly takes its colour from the flavouring that went into it. */
public class JellyRecipe extends VariantShapelessRecipe {

    public JellyRecipe(ShapelessRecipe base) {
        super(base);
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
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.JELLY.get();
    }
}
