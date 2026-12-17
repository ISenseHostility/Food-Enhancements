package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.tag.ModTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.ItemLike;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Jelly takes its colour from the flavouring that went into it. */
public class JellyRecipe extends VariantShapelessRecipe {

    public static final int RED = 1;
    public static final int GREEN = 2;
    public static final int YELLOW = 3;
    public static final int ORANGE = 4;
    public static final int PURPLE = 5;
    public static final int WHITE = 6;
    public static final int BROWN = 7;
    public static final int FIERY = 8;

    private static Map<Item, Integer> flavours;

    public JellyRecipe(Recipe.CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo,
                       ItemStackTemplate result, List<Ingredient> ingredients) {
        super(commonInfo, bookInfo, result, ingredients);
    }

    private static Map<Item, Integer> flavours() {
        if (flavours == null) {
            Map<Item, Integer> map = new HashMap<>();
            put(map, RED, Items.APPLE, Items.SWEET_BERRIES, Items.MELON_SLICE, Items.GLISTERING_MELON_SLICE);
            put(map, GREEN, ItemRegistry.GREEN_APPLE.value());
            put(map, YELLOW, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE, Items.GLOW_BERRIES, Items.HONEY_BOTTLE, ItemRegistry.GOLDEN_BERRIES.value());
            put(map, ORANGE, ItemRegistry.COOKIE_CRUMBS.value(), ItemRegistry.CARAMEL.value());
            put(map, PURPLE, Items.CHORUS_FRUIT);
            put(map, WHITE, ItemRegistry.MARSHMALLOW.value());
            put(map, BROWN, Items.COCOA_BEANS);
            put(map, FIERY, Items.BLAZE_POWDER, Items.MAGMA_CREAM);
            flavours = map;
        }
        return flavours;
    }

    private static void put(Map<Item, Integer> map, int flavour, ItemLike... items) {
        for (ItemLike item : items) {
            map.put(item.asItem(), flavour);
        }
    }

    @Override
    protected String variantKey() {
        return FoodVariants.JELLY_TYPE;
    }

    @Override
    protected int variantOf(ItemStack ingredient) {
        // Tags, so milk bottles and pumpkin slices from other mods colour the jelly too.
        if (ingredient.is(ModTags.MILK_BOTTLES)) {
            return WHITE;
        }
        if (ingredient.is(ModTags.PUMPKIN_SLICES)) {
            return ORANGE;
        }
        return flavours().getOrDefault(ingredient.getItem(), 0);
    }

    @Override
    public RecipeSerializer<ShapelessRecipe> getSerializer() {
        return RecipeRegistry.JELLY.value();
    }
}
