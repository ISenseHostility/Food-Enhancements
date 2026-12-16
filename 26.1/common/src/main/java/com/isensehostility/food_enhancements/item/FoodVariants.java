package com.isensehostility.food_enhancements.item;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

/**
 * Reads and writes the cosmetic variant stored on Caramel Apples and Jelly.
 * The variant lives in the item's custom data under the same keys the mod has always used, so
 * items carried over from older worlds (whose tags the game moves into custom data) keep their look.
 * The item model definitions in {@code assets/food_enhancements/items} pick the texture from it.
 */
public final class FoodVariants {

    public static final String APPLE_TYPE = "apple_type";
    public static final String JELLY_TYPE = "jelly_type";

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
}
