package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.RecipeRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;

import java.util.List;

/**
 * A shapeless recipe in which every {@code minecraft:potion} ingredient has to be a water bottle, and
 * which hands the empty bottle back (the game keeps it, as potions have no crafting remainder).
 * Recipe files can't ask for a potion's contents without a loader-specific ingredient (and Forge
 * has none for item components), so the check lives here and works the same on every loader.
 */
public class WaterBottleShapelessRecipe extends CustomShapelessRecipe {

    public WaterBottleShapelessRecipe(Recipe.CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo,
                                      ItemStackTemplate result, List<Ingredient> ingredients) {
        super(commonInfo, bookInfo, result, ingredients);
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

    /** Same as vanilla's, but the recipe book and recipe viewers show a water bottle instead of an empty potion. */
    @Override
    public List<RecipeDisplay> display() {
        SlotDisplay waterBottle = new SlotDisplay.ItemStackSlotDisplay(
                ItemStackTemplate.fromNonEmptyStack(PotionContents.createItemStack(Items.POTION, Potions.WATER)));
        return List.of(new ShapelessCraftingRecipeDisplay(
                ingredients.stream().map(ingredient -> isPotion(ingredient) ? waterBottle : ingredient.display()).toList(),
                new SlotDisplay.ItemStackSlotDisplay(result),
                new SlotDisplay.ItemSlotDisplay(Items.CRAFTING_TABLE)));
    }

    // Ingredient.items() is deprecated because tags may not be bound yet; recipes are only displayed once they are.
    @SuppressWarnings("deprecation")
    private static boolean isPotion(Ingredient ingredient) {
        List<Holder<Item>> items = ingredient.items().toList();
        return items.size() == 1 && items.getFirst().value() == Items.POTION;
    }

    @Override
    public RecipeSerializer<ShapelessRecipe> getSerializer() {
        return RecipeRegistry.WATER_BOTTLE.value();
    }
}
