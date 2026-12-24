package com.isensehostility.food_enhancements.item;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.recipe.CaramelAppleRecipe;
import com.isensehostility.food_enhancements.recipe.Flavour;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

import java.util.ArrayList;
import java.util.List;

/**
 * Reads and writes the cosmetic variant stored on Caramel Apples, Jelly and Ice Cream.
 * The variant lives in the item's custom data under the same keys the mod has always used, so
 * items carried over from older worlds (whose tags the game moves into custom data) keep their look.
 * The item model definitions in {@code assets/food_enhancements/items} pick the texture from it.
 */
public final class FoodVariants {

    public static final String APPLE_TYPE = "apple_type";
    public static final String JELLY_TYPE = "jelly_type";
    public static final String ICE_CREAM_TYPE = "ice_cream_type";

    private FoodVariants() {
    }

    public static int get(ItemStack stack, String key) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        return data != null ? data.copyTag().getIntOr(key, 0) : 0;
    }

    public static void set(ItemStack stack, String key, int value) {
        // CustomData.update drops the component again once nothing is left in it.
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> {
            if (value == 0) {
                tag.remove(key);
            } else {
                tag.putInt(key, value);
            }
        });
    }

    /**
     * The stacks the creative tab lists for an item: one for each variant of a Caramel Apple, Jelly or Ice Cream,
     * so recipe viewers that read the tab (JEI, REI and EMI) show every colour, and the item itself for
     * everything else.
     */
    public static List<ItemStack> creativeTabStacks(Item item) {
        if (item == ItemRegistry.CARAMEL_APPLE.value()) {
            return variants(item, APPLE_TYPE, CaramelAppleRecipe.GREEN);
        }
        if (item == ItemRegistry.JELLY.value()) {
            return variants(item, JELLY_TYPE, Flavour.values().length);
        }
        if (item == ItemRegistry.ICE_CREAM.value()) {
            return variants(item, ICE_CREAM_TYPE, Flavour.values().length);
        }
        return List.of(new ItemStack(item));
    }

    private static List<ItemStack> variants(Item item, String key, int last) {
        List<ItemStack> stacks = new ArrayList<>();
        for (int variant = 1; variant <= last; variant++) {
            ItemStack stack = new ItemStack(item);
            set(stack, key, variant);
            stacks.add(stack);
        }
        return stacks;
    }
}
