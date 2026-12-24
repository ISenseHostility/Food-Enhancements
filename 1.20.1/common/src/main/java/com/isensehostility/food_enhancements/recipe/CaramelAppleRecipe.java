package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.tag.ModTags;
import net.minecraft.world.item.ItemStack;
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
        if (ingredient.is(ModTags.RED_APPLES)) {
            return RED;
        }
        if (ingredient.is(ModTags.GREEN_APPLES)) {
            return GREEN;
        }
        return 0;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.CARAMEL_APPLE.get();
    }
}
