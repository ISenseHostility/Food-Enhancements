package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.item.FoodVariants;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/**
 * A shapeless recipe whose result gets a cosmetic variant (the flavour of a jelly, the colour of
 * a caramel apple) picked from the ingredients that were used.
 */
public abstract class VariantShapelessRecipe extends ShapelessRecipe {

    protected VariantShapelessRecipe(ShapelessRecipe base) {
        super(base.getGroup(), base.category(), base.getResultItem(RegistryAccess.EMPTY), base.getIngredients());
    }

    protected abstract String variantKey();

    /** The variant for one ingredient, or 0 if it doesn't decide the variant. */
    protected abstract int variantOf(ItemStack ingredient);

    /** The variant when no ingredient decides it. */
    protected int defaultVariant() {
        return 0;
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        ItemStack result = super.assemble(input, registries);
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
