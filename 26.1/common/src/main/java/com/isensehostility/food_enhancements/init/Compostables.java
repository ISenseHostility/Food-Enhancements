// Written by tools/generate_data.py from shared/data/compostables.json: change that file and run the script.
package com.isensehostility.food_enhancements.init;

import java.util.Map;

/** The mod's items that go in a composter, and the chance that each raises its level. */
public final class Compostables {

    /** Item name (in the mod's namespace) to the chance, from 0 to 1, that it raises the composter's level. */
    public static final Map<String, Float> CHANCES = Map.ofEntries(
            Map.entry("green_apple", 0.65F),
            Map.entry("pumpkin_slice", 0.5F),
            Map.entry("grated_carrot", 0.5F),
            Map.entry("cookie_crumbs", 0.5F),
            Map.entry("toast", 0.85F),
            Map.entry("roasted_pumpkin_seeds", 0.3F),
            Map.entry("honeyed_wheat", 0.65F),
            Map.entry("cooked_mushroom", 0.65F),
            Map.entry("cake_slice", 0.85F),
            Map.entry("pancakes", 0.85F),
            Map.entry("french_toast", 0.85F),
            Map.entry("roasted_beetroot", 0.65F),
            Map.entry("baked_apple", 0.65F),
            Map.entry("milk_and_honey_bread", 0.85F),
            Map.entry("apple_pie", 1.0F),
            Map.entry("sweet_berry_pie", 1.0F),
            Map.entry("glow_berry_pie", 1.0F),
            Map.entry("carrot_cake", 1.0F)
    );

    private Compostables() {
    }
}
