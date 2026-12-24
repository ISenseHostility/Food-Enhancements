package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/**
 * Ice cream takes its colour from the flavouring that went into it, like jelly. The milk in it is a
 * white flavour too, so white is only the colour when nothing else in the recipe gives one.
 */
public class IceCreamRecipe extends VariantShapelessRecipe {

    public IceCreamRecipe(ShapelessRecipe base) {
        super(base);
    }

    @Override
    protected String variantKey() {
        return FoodVariants.ICE_CREAM_TYPE;
    }

    @Override
    protected int variantOf(ItemStack ingredient) {
        int flavour = Flavour.variantOf(ingredient);
        return flavour == Flavour.WHITE.variant() ? 0 : flavour;
    }

    @Override
    protected int defaultVariant() {
        return Flavour.WHITE.variant();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.ICE_CREAM.get();
    }
}
