package com.isensehostility.food_enhancements.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

/** Item tags the mod's code reads. Their contents are in data/food_enhancements/tags. */
public final class ModTags {

    /** Milk bottles from this mod and others, such as Farmer's Delight. */
    public static final TagKey<Item> MILK_BOTTLES = item("milk_bottles");
    /** Pumpkin slices from this mod and others, such as Farmer's Delight. */
    public static final TagKey<Item> PUMPKIN_SLICES = item("pumpkin_slices");

    private ModTags() {
    }

    private static TagKey<Item> item(String name) {
        return TagKey.create(Registries.ITEM, id(name));
    }
}
