package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

/** Caramel apples look red or green depending on the apple they were made with. */
public class CaramelAppleRecipe extends VariantShapelessRecipe {

    public static final int RED = 1;
    public static final int GREEN = 2;

    public CaramelAppleRecipe(ShapelessRecipe base) {
        super(base);
    }

    @Override
    protected String variantKey() {
        return FoodVariants.APPLE_TYPE;
    }

    @Override
    protected int variantOf(ItemStack ingredient) {
        if (ingredient.is(Items.APPLE)) {
            return RED;
        }
        if (ingredient.is(ItemRegistry.GREEN_APPLE.get())) {
            return GREEN;
        }
        return 0;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.CARAMEL_APPLE.get();
    }
}
