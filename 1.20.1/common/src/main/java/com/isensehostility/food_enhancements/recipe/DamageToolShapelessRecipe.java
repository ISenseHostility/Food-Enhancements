package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.RecipeRegistry;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/**
 * A shapeless recipe that keeps the tools used in it: each one stays in the grid with one more
 * point of damage, and breaks once it runs out. Used to cut a pumpkin into slices with shears.
 */
public class DamageToolShapelessRecipe extends ShapelessRecipe {

    public DamageToolShapelessRecipe(ShapelessRecipe base) {
        super(base.getId(), base.getGroup(), base.category(), base.getResultItem(RegistryAccess.EMPTY), base.getIngredients());
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingContainer container) {
        NonNullList<ItemStack> remaining = super.getRemainingItems(container);
        for (int slot = 0; slot < remaining.size(); slot++) {
            ItemStack ingredient = container.getItem(slot);
            if (remaining.get(slot).isEmpty() && ingredient.isDamageableItem()) {
                remaining.set(slot, damaged(ingredient));
            }
        }
        return remaining;
    }

    private static ItemStack damaged(ItemStack tool) {
        ItemStack copy = tool.copyWithCount(1);
        int damage = copy.getDamageValue() + 1;
        if (damage >= copy.getMaxDamage()) {
            return ItemStack.EMPTY;
        }
        copy.setDamageValue(damage);
        return copy;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.DAMAGE_TOOL.get();
    }
}
