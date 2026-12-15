package com.isensehostility.food_enhancements.loot;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootTableReference;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.Map;
import java.util.Optional;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

/**
 * Adds the mod's drops to vanilla loot tables without replacing them, so other mods and data
 * packs that change the same tables keep working. Each vanilla table gets one extra pool that
 * rolls a table of ours from {@code data/food_enhancements/loot_tables/inject/}; the actual
 * drops, counts and Looting bonuses are defined there.
 */
public final class LootInjections {

    private static final Map<ResourceLocation, ResourceLocation> INJECTIONS = Map.of(
            new ResourceLocation("entities/spider"), id("inject/entities/spider"),
            new ResourceLocation("entities/cave_spider"), id("inject/entities/cave_spider"),
            new ResourceLocation("entities/squid"), id("inject/entities/squid"),
            new ResourceLocation("entities/bat"), id("inject/entities/bat"),
            new ResourceLocation("entities/pillager"), id("inject/entities/illager"),
            new ResourceLocation("entities/vindicator"), id("inject/entities/illager"),
            new ResourceLocation("entities/evoker"), id("inject/entities/illager"),
            new ResourceLocation("blocks/birch_leaves"), id("inject/blocks/birch_leaves")
    );

    private LootInjections() {
    }

    /** The pool to add to the given loot table, if the mod adds anything to it. */
    public static Optional<LootPool.Builder> poolFor(ResourceLocation lootTableId) {
        ResourceLocation injection = INJECTIONS.get(lootTableId);
        if (injection == null) {
            return Optional.empty();
        }
        return Optional.of(LootPool.lootPool()
                .setRolls(ConstantValue.exactly(1))
                .add(LootTableReference.lootTableReference(injection)));
    }
}
