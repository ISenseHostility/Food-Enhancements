package com.isensehostility.food_enhancements.item;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.recipe.CaramelAppleRecipe;
import com.isensehostility.food_enhancements.recipe.Flavour;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Reads and writes the cosmetic variant stored on Caramel Apples, Jelly and Ice Cream.
 * The keys are the same ones the mod has always used, so items from older worlds keep their look.
 */
public final class FoodVariants {

    public static final String APPLE_TYPE = "apple_type";
    public static final String JELLY_TYPE = "jelly_type";
    public static final String ICE_CREAM_TYPE = "ice_cream_type";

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

    /**
     * The stacks the creative tab lists for an item: one for each variant of a Caramel Apple, Jelly or Ice Cream,
     * so recipe viewers that read the tab (JEI, REI and EMI) show every colour, and the item itself for
     * everything else.
     */
    public static List<ItemStack> creativeTabStacks(Item item) {
        if (item == ItemRegistry.CARAMEL_APPLE.get()) {
            return variants(item, APPLE_TYPE, CaramelAppleRecipe.GREEN);
        }
        if (item == ItemRegistry.JELLY.get()) {
            return variants(item, JELLY_TYPE, Flavour.values().length);
        }
        if (item == ItemRegistry.ICE_CREAM.get()) {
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

    /** The items that come in variants, which the creative tab lists once per variant. */
    public static List<Item> itemsWithVariants() {
        return List.of(ItemRegistry.CARAMEL_APPLE.get(), ItemRegistry.JELLY.get(), ItemRegistry.ICE_CREAM.get());
    }

    /** Replaces each plain Caramel Apple, Jelly and Ice Cream in a creative tab's list with one stack per variant. */
    public static void expandInTab(List<ItemStack> stacks) {
        for (int i = stacks.size() - 1; i >= 0; i--) {
            ItemStack stack = stacks.get(i);
            List<ItemStack> variants = creativeTabStacks(stack.getItem());
            if (variants.size() > 1 && get(stack, APPLE_TYPE) == 0 && get(stack, JELLY_TYPE) == 0 && get(stack, ICE_CREAM_TYPE) == 0) {
                stacks.remove(i);
                stacks.addAll(i, variants);
            }
        }
    }
}
