package com.isensehostility.food_enhancements.loot;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

/**
 * Adds the mod's drops to loot tables without replacing them, so other mods and data packs
 * that change the same tables keep working. Each table gets one extra pool per injection that
 * rolls a table of ours from {@code data/food_enhancements/loot_tables/inject/}; the actual
 * drops, counts and Looting bonuses are defined there. Every loader injects into a table
 * whether it comes from the game, a mod or a data pack.
 */
public final class LootInjections {

    private static final Map<ResourceLocation, ResourceLocation> INJECTIONS = Map.ofEntries(
            Map.entry(new ResourceLocation("entities/spider"), id("inject/entities/spider")),
            Map.entry(new ResourceLocation("entities/cave_spider"), id("inject/entities/cave_spider")),
            Map.entry(new ResourceLocation("entities/squid"), id("inject/entities/squid")),
            Map.entry(new ResourceLocation("entities/glow_squid"), id("inject/entities/glow_squid")),
            Map.entry(new ResourceLocation("entities/bat"), id("inject/entities/bat")),
            Map.entry(new ResourceLocation("blocks/birch_leaves"), id("inject/blocks/birch_leaves")),
            Map.entry(new ResourceLocation("chests/village/village_plains_house"), id("inject/chests/village_house")),
            Map.entry(new ResourceLocation("chests/village/village_taiga_house"), id("inject/chests/village_house")),
            Map.entry(new ResourceLocation("chests/village/village_savanna_house"), id("inject/chests/village_house")),
            Map.entry(new ResourceLocation("chests/village/village_snowy_house"), id("inject/chests/village_house")),
            Map.entry(new ResourceLocation("chests/village/village_desert_house"), id("inject/chests/village_house"))
    );

    /**
     * Illager flesh goes into every entity loot table, vanilla or modded. The injected table only
     * drops it when the entity that died is in the {@code food_enhancements:drops_illager_flesh}
     * entity tag, so illusioners and illagers from other mods drop it too.
     */
    private static final ResourceLocation ILLAGER = id("inject/entities/illager");

    private LootInjections() {
    }

    /** Our tables to roll from the given loot table, if the mod adds anything to it. */
    public static List<ResourceLocation> injectionsFor(ResourceLocation lootTableId) {
        List<ResourceLocation> injections = new ArrayList<>(2);
        ResourceLocation injection = INJECTIONS.get(lootTableId);
        if (injection != null) {
            injections.add(injection);
        }
        if (lootTableId.getPath().startsWith("entities/")) {
            injections.add(ILLAGER);
        }
        return injections;
    }

    /** A pool that rolls the given table of ours once. */
    public static LootPool.Builder pool(ResourceLocation injection) {
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootTableReference.lootTableReference(injection));
    }
}
