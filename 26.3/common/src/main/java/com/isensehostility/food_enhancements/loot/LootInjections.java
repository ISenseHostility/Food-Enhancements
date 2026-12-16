package com.isensehostility.food_enhancements.loot;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;

import java.util.List;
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

    private static final Map<Identifier, ResourceKey<LootTable>> INJECTIONS = Map.of(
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

    private static Identifier vanilla(String path) {
        return Identifier.withDefaultNamespace(path);
    }

    private static ResourceKey<LootTable> injection(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, id("inject/" + path));
    }

    /**
     * The pool to add to the given loot table, if the mod adds anything to it. Loot tables refer to
     * each other through holders, so this needs the loot tables being loaded alongside it.
     */
    public static Optional<LootPool.Builder> poolFor(Identifier lootTableId, HolderGetter<LootTable> lootTables) {
        ResourceKey<LootTable> injection = INJECTIONS.get(lootTableId);
        if (injection == null) {
            return Optional.empty();
        }
        return Optional.of(LootPool.lootPool()
                .setRolls(Holder.<ContextIntProvider>direct(new ConstantValue(1)))
                .add(NestedLootTable.lootTableReference(lootTables.getOrThrow(injection))));
    }

    /**
     * Rolls the mod's table for the given loot table into drops that were just rolled from it. For
     * loaders whose loot table event has no way to refer to other loot tables (Forge).
     */
    public static void addDrops(LootContext context, List<ItemStack> drops, ResourceKey<LootTable> lootTable) {
        ResourceKey<LootTable> injection = INJECTIONS.get(lootTable.identifier());
        if (injection != null) {
            context.getResolver().get(injection).ifPresent(table -> table.value().getRandomItemsRaw(context, drops::add));
        }
    }
}
