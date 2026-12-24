package com.isensehostility.food_enhancements.recipe;

import com.isensehostility.food_enhancements.tag.ModTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.Locale;

/**
 * The colours Jelly and Ice Cream come in. The ingredients that give a colour are in the item tag
 * {@code food_enhancements:flavours/<colour>}, so data packs and other mods can add theirs.
 */
public enum Flavour {
    RED, GREEN, YELLOW, ORANGE, PURPLE, WHITE, BROWN, FIERY;

    private final TagKey<Item> ingredients = ModTags.item("flavours/" + name().toLowerCase(Locale.ROOT));

    /** The number an item stores for the colour, from 1 (red) to 8 (fiery). Items in worlds have it, so keep the order. */
    public int variant() {
        return ordinal() + 1;
    }

    /** The number for the colour an ingredient gives, or 0 if it doesn't give one. */
    public static int variantOf(ItemStack ingredient) {
        for (Flavour flavour : values()) {
            if (ingredient.is(flavour.ingredients)) {
                return flavour.variant();
            }
        }
        return 0;
    }
}
