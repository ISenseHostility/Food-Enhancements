// Written by tools/generate_data.py from shared/data/villager_trade/: change those files and run the script.
package com.isensehostility.food_enhancements.init;

import java.util.List;

/** The trades the mod adds to villagers, which the loaders register. */
public final class Trades {

    /**
     * A villager of {@code profession} (a vanilla profession's name) at {@code level} (1 to 5) takes
     * {@code wantsCount} of the item {@code wants} for {@code givesCount} of the item {@code gives}.
     */
    public record Trade(String profession, int level, String wants, int wantsCount, String gives, int givesCount,
                        int maxUses, int xp, float priceMultiplier) {
    }

    public static final List<Trade> TRADES = List.of(
            new Trade("butcher", 2, "minecraft:emerald", 1, "food_enhancements:cooked_chicken_skewer", 4, 16, 5, 0.05F),
            new Trade("butcher", 3, "minecraft:emerald", 1, "food_enhancements:seasoned_pork", 4, 12, 10, 0.05F),
            new Trade("farmer", 2, "minecraft:emerald", 1, "food_enhancements:green_apple", 4, 16, 5, 0.05F),
            new Trade("farmer", 3, "minecraft:emerald", 1, "food_enhancements:sweet_berry_pie", 3, 12, 10, 0.05F),
            new Trade("fisherman", 2, "minecraft:emerald", 1, "food_enhancements:sushi_roll", 4, 16, 5, 0.05F)
    );

    private Trades() {
    }
}
