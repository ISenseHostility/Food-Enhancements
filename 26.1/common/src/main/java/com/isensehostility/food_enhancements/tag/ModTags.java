package com.isensehostility.food_enhancements.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

/** Item tags the mod's code reads. Their contents are in data/food_enhancements/tags. */
public final class ModTags {

    /** Apples that make a red caramel apple. */
    public static final TagKey<Item> RED_APPLES = item("apples/red");
    /** Apples that make a green caramel apple. */
    public static final TagKey<Item> GREEN_APPLES = item("apples/green");

    private ModTags() {
    }

    /** One of the mod's item tags. */
    public static TagKey<Item> item(String name) {
        return TagKey.create(Registries.ITEM, id(name));
    }
}
