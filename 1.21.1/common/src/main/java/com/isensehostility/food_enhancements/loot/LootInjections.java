package com.isensehostility.food_enhancements.loot;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.Map;
import java.util.Optional;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

/**
 * Adds the mod's drops to vanilla loot tables without replacing them, so other mods and data
 * packs that change the same tables keep working. Each vanilla table gets one extra pool that
 * rolls a table of ours from {@code data/food_enhancements/loot_table/inject/}; the actual
 * drops, counts and Looting bonuses are defined there.
 */
public final class LootInjections {

    private static final Map<ResourceLocation, ResourceKey<LootTable>> INJECTIONS = Map.of(
            vanilla("entities/spider"), injection("entities/spider"),
            vanilla("entities/cave_spider"), injection("entities/cave_spider"),
            vanilla("entities/squid"), injection("entities/squid"),
            vanilla("entities/bat"), injection("entities/bat"),
            vanilla("entities/pillager"), injection("entities/illager"),
            vanilla("entities/vindicator"), injection("entities/illager"),
            vanilla("entities/evoker"), injection("entities/illager"),
            vanilla("blocks/birch_leaves"), injection("blocks/birch_leaves")
    );

    private LootInjections() {
    }

    private static ResourceLocation vanilla(String path) {
        return ResourceLocation.withDefaultNamespace(path);
    }

    private static ResourceKey<LootTable> injection(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, id("inject/" + path));
    }

    /** The pool to add to the given loot table, if the mod adds anything to it. */
    public static Optional<LootPool.Builder> poolFor(ResourceLocation lootTableId) {
        ResourceKey<LootTable> injection = INJECTIONS.get(lootTableId);
        if (injection == null) {
            return Optional.empty();
        }
        return Optional.of(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(NestedLootTable.lootTableReference(injection)));
    }
}
