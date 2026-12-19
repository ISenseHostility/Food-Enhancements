package com.isensehostility.food_enhancements.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

/**
 * Adds the mod's drops to loot tables without replacing them, so other mods and data packs
 * that change the same tables keep working. Each table gets one extra pool per injection that
 * rolls a table of ours from {@code data/food_enhancements/loot_table/inject/}; the actual
 * drops, counts and Looting bonuses are defined there. Every loader injects into a table
 * whether it comes from the game, a mod or a data pack.
 */
public final class LootInjections {

    private static final Map<ResourceLocation, ResourceKey<LootTable>> INJECTIONS = Map.ofEntries(
            Map.entry(vanilla("entities/spider"), injection("entities/spider")),
            Map.entry(vanilla("entities/cave_spider"), injection("entities/cave_spider")),
            Map.entry(vanilla("entities/squid"), injection("entities/squid")),
            Map.entry(vanilla("entities/glow_squid"), injection("entities/glow_squid")),
            Map.entry(vanilla("entities/bat"), injection("entities/bat")),
            Map.entry(vanilla("blocks/birch_leaves"), injection("blocks/birch_leaves")),
            Map.entry(vanilla("chests/village/village_plains_house"), injection("chests/village_house")),
            Map.entry(vanilla("chests/village/village_taiga_house"), injection("chests/village_house")),
            Map.entry(vanilla("chests/village/village_savanna_house"), injection("chests/village_house")),
            Map.entry(vanilla("chests/village/village_snowy_house"), injection("chests/village_house")),
            Map.entry(vanilla("chests/village/village_desert_house"), injection("chests/village_house"))
    );

    /**
     * Illager flesh goes into every entity loot table, vanilla or modded. The injected table only
     * drops it when the entity that died is in the {@code food_enhancements:drops_illager_flesh}
     * entity tag, so illusioners and illagers from other mods drop it too.
     */
    private static final ResourceKey<LootTable> ILLAGER = injection("entities/illager");

    private LootInjections() {
    }

    private static ResourceLocation vanilla(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }

    private static ResourceKey<LootTable> injection(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, id("inject/" + path));
    }

    /** Our tables to roll from the given loot table, if the mod adds anything to it. */
    public static List<ResourceKey<LootTable>> injectionsFor(ResourceLocation lootTableId) {
        List<ResourceKey<LootTable>> injections = new ArrayList<>(2);
        ResourceKey<LootTable> injection = INJECTIONS.get(lootTableId);
        if (injection != null) {
            injections.add(injection);
        }
        if (lootTableId.getPath().startsWith("entities/")) {
            injections.add(ILLAGER);
        }
        return injections;
    }

    /** A pool that rolls the given table of ours once. */
    public static LootPool.Builder pool(ResourceKey<LootTable> injection) {
        return LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(NestedLootTable.lootTableReference(injection));
    }
}
