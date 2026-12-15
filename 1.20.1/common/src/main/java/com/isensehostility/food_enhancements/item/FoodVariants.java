package com.isensehostility.food_enhancements.item;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;

/**
 * Reads and writes the cosmetic variant stored on Caramel Apples and Jelly.
 * The keys are the same ones the mod has always used, so items from older worlds keep their look.
 */
public final class FoodVariants {

    public static final String APPLE_TYPE = "apple_type";
    public static final String JELLY_TYPE = "jelly_type";

    private FoodVariants() {
    }

    public static int get(ItemStack stack, String key) {
        // Read-only on purpose: creating a tag here (as getOrCreateTag does) would change the
        // stack while it is being rendered and stop it from stacking with untouched copies.
        CompoundTag tag = stack.getTag();
        return tag != null ? tag.getInt(key) : 0;
    }

    public static void set(ItemStack stack, String key, int value) {
        if (value == 0) {
            CompoundTag tag = stack.getTag();
            if (tag != null) {
                tag.remove(key);
                if (tag.isEmpty()) {
                    stack.setTag(null);
                }
            }
        } else {
            stack.getOrCreateTag().putInt(key, value);
        }
    }
}
