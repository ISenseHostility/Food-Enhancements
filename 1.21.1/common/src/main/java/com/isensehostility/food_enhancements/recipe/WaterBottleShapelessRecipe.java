package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.RecipeRegistry;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.Level;

/**
 * A shapeless recipe in which every {@code minecraft:potion} ingredient has to be a water bottle, and
 * which hands the empty bottle back (the game keeps it, as potions have no crafting remainder).
 * Recipe files can't ask for a potion's contents without a loader-specific ingredient (and Forge
 * has none for item components), so the check lives here and works the same on every loader.
 */
public class WaterBottleShapelessRecipe extends ShapelessRecipe {

    private NonNullList<Ingredient> shown;

    public WaterBottleShapelessRecipe(ShapelessRecipe base) {
        super(base.getGroup(), base.category(), base.getResultItem(RegistryAccess.EMPTY), base.getIngredients());
    }

    /**
     * Same matching, but recipe viewers show a water bottle instead of an empty potion. Worked out
     * on first use rather than while recipes load, when item tags aren't bound yet.
     */
    @Override
    public NonNullList<Ingredient> getIngredients() {
        if (shown == null) {
            shown = NonNullList.create();
            for (Ingredient ingredient : super.getIngredients()) {
                ItemStack[] items = ingredient.getItems();
                boolean potion = items.length == 1 && items[0].is(Items.POTION);
                shown.add(potion ? Ingredient.of(PotionContents.createItemStack(Items.POTION, Potions.WATER)) : ingredient);
            }
        }
        return shown;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        for (ItemStack stack : input.items()) {
            if (stack.is(Items.POTION) && !stack.getOrDefault(DataComponents.POTION_CONTENTS, PotionContents.EMPTY).is(Potions.WATER)) {
                return false;
            }
        }
        return super.matches(input, level);
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = super.getRemainingItems(input);
        for (int slot = 0; slot < remaining.size(); slot++) {
            if (input.getItem(slot).is(Items.POTION)) {
                remaining.set(slot, new ItemStack(Items.GLASS_BOTTLE));
            }
        }
        return remaining;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.WATER_BOTTLE.get();
    }
}
