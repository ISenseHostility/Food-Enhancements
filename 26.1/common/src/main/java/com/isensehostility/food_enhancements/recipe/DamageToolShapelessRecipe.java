package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.tag.ModTags;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

import java.util.List;

/**
 * A shapeless recipe that keeps the tools used in it: each one stays in the grid with one more
 * point of damage, and breaks once it runs out. Shears that can't wear out stay as they are. Used to
 * cut a pumpkin into slices with shears.
 */
public class DamageToolShapelessRecipe extends CustomShapelessRecipe {

    public DamageToolShapelessRecipe(Recipe.CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo,
                                     ItemStackTemplate result, List<Ingredient> ingredients) {
        super(commonInfo, bookInfo, result, ingredients);
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = super.getRemainingItems(input);
        for (int slot = 0; slot < remaining.size(); slot++) {
            ItemStack ingredient = input.getItem(slot);
            if (remaining.get(slot).isEmpty() && ingredient.isDamageableItem()) {
                remaining.set(slot, damaged(ingredient));
            } else if (remaining.get(slot).isEmpty() && ingredient.is(ModTags.SHEARS)) {
                // Unbreakable, or from a mod that gives its shears no durability.
                remaining.set(slot, ingredient.copyWithCount(1));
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
    public RecipeSerializer<ShapelessRecipe> getSerializer() {
        return RecipeRegistry.DAMAGE_TOOL.value();
    }
}
