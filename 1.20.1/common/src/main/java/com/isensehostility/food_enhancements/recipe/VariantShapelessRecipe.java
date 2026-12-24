package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.item.FoodVariants;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/**
 * A shapeless recipe whose result gets a cosmetic variant (the flavour of a jelly, the colour of
 * a caramel apple) picked from the ingredients that were used.
 */
public abstract class VariantShapelessRecipe extends ShapelessRecipe {

    protected VariantShapelessRecipe(ShapelessRecipe base) {
        super(base.getId(), base.getGroup(), base.category(), base.getResultItem(RegistryAccess.EMPTY), base.getIngredients());
    }

    protected abstract String variantKey();

    /** The variant for one ingredient, or 0 if it doesn't decide the variant. */
    protected abstract int variantOf(ItemStack ingredient);

    /** The variant when no ingredient decides it. */
    protected int defaultVariant() {
        return 0;
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess registryAccess) {
        ItemStack result = super.assemble(container, registryAccess);
        int variant = defaultVariant();
        for (int slot = 0; slot < container.getContainerSize(); slot++) {
            ItemStack ingredient = container.getItem(slot);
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
