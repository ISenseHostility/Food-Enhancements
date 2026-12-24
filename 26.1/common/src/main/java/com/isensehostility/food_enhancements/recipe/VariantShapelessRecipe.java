package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.item.FoodVariants;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;

import java.util.List;

/**
 * A shapeless recipe whose result gets a cosmetic variant (the flavour of a jelly, the colour of
 * a caramel apple) picked from the ingredients that were used.
 */
public abstract class VariantShapelessRecipe extends CustomShapelessRecipe {

    protected VariantShapelessRecipe(Recipe.CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo,
                                     ItemStackTemplate result, List<Ingredient> ingredients) {
        super(commonInfo, bookInfo, result, ingredients);
    }

    protected abstract String variantKey();

    /** The variant for one ingredient, or 0 if it doesn't decide the variant. */
    protected abstract int variantOf(ItemStack ingredient);

    /** The variant when no ingredient decides it. */
    protected int defaultVariant() {
        return 0;
    }

    @Override
    public ItemStack assemble(CraftingInput input) {
        ItemStack result = super.assemble(input);
        int variant = defaultVariant();
        for (ItemStack ingredient : input.items()) {
            if (!ingredient.isEmpty()) {
                int candidate = variantOf(ingredient);
                if (candidate != 0) {
                    variant = candidate;
                }
            }
        }
        FoodVariants.set(result, variantKey(), variant);
        return result;
    }
}
