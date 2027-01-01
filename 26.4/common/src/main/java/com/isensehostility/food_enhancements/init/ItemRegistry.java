package com.isensehostility.food_enhancements.init;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.item.FlavouredFoodItem;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.item.HotFoodItem;
import com.isensehostility.food_enhancements.item.MysteryPieItem;
import net.blay09.mods.balm.core.BalmRegistrar;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ClearAllStatusEffectsConsumeEffect;
import net.minecraft.world.item.consume_effects.ConsumeEffect;
import net.minecraft.world.item.consume_effects.TeleportRandomlyConsumeEffect;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProvider;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ItemRegistry {

    // Regular food
    public static Supplier<Item> BOILED_EGG;
    public static Supplier<Item> ROASTED_PUMPKIN_SEEDS;
    public static Supplier<Item> PUMPKIN_SLICE;
    public static Supplier<Item> APPLE_PIE;
    public static Supplier<Item> SWEET_BERRY_PIE;
    public static Supplier<Item> GREEN_APPLE;
    public static Supplier<Item> GRATED_CARROT;
    public static Supplier<Item> HONEY_ROASTED_CHICKEN;
    public static Supplier<Item> HONEY_TOAST;
    public static Supplier<Item> SEASONED_PORK;
    public static Supplier<Item> TOAST;
    public static Supplier<Item> MILK_AND_HONEY_BREAD;
    public static Supplier<Item> SPIDER_LEG;
    public static Supplier<Item> COOKED_SPIDER_LEG;
    public static Supplier<Item> CAVE_SPIDER_LEG;
    public static Supplier<Item> COOKED_CAVE_SPIDER_LEG;
    public static Supplier<Item> GOLDEN_BERRIES;
    public static Supplier<Item> CAKE_SLICE;
    public static Supplier<Item> COOKIE_CRUMBS;
    public static Supplier<Item> COOKED_MUSHROOM;
    public static Supplier<Item> ROASTED_BEETROOT;
    public static Supplier<Item> BAKED_APPLE;
    public static Supplier<Item> SQUID_TENTACLE;
    public static Supplier<Item> COOKED_SQUID_TENTACLE;
    public static Supplier<Item> GLOW_SQUID_TENTACLE;
    public static Supplier<Item> COOKED_GLOW_SQUID_TENTACLE;
    public static Supplier<Item> GELATIN;
    public static Supplier<Item> ILLAGER_FLESH;
    public static Supplier<Item> FISH_FILLET;
    public static Supplier<Item> SUSHI_ROLL;
    public static Supplier<Item> FRIED_EGG;
    public static Supplier<Item> COOKED_FISH_FILLET;
    public static Supplier<Item> BAT_WING;
    public static Supplier<Item> COOKED_BAT_WING;
    public static Supplier<Item> JERKY;
    public static Supplier<Item> BACON;
    public static Supplier<Item> COOKED_BACON;
    public static Supplier<Item> MUSHROOM_OMELETTE;
    public static Supplier<Item> PANCAKES;
    public static Supplier<Item> FRENCH_TOAST;
    public static Supplier<Item> LOADED_POTATO;
    public static Supplier<Item> FISH_AND_CHIPS;
    public static Supplier<Item> FULL_BREAKFAST;
    public static Supplier<Item> GRATED_GOLDEN_CARROT;
    public static Supplier<Item> GOLDEN_BERRY_PIE;
    public static Supplier<Item> CREAMY_HONEY_TOAST;
    public static Supplier<Item> GLOW_BERRY_PIE;
    public static Supplier<Item> MYSTERY_PIE;
    public static Supplier<Item> CARROT_CAKE;
    public static Supplier<Item> MARSHMALLOW;
    public static Supplier<Item> BURNT_MARSHMALLOW;
    public static Supplier<Item> CARAMEL;
    public static Supplier<Item> CARAMEL_APPLE;
    public static Supplier<Item> JELLY;
    public static Supplier<Item> ICE_CREAM;
    public static Supplier<Item> SMORE;
    public static Supplier<Item> CARAMEL_MELON;
    public static Supplier<Item> CARAMEL_CHORUS;
    public static Supplier<Item> CARAMEL_PUMPKIN;
    public static Supplier<Item> CARAMEL_CHOCOLATE;
    public static Supplier<Item> CARAMEL_GLOW_BERRIES;
    public static Supplier<Item> CARAMEL_SWEET_BERRIES;

    // Bowl food
    public static Supplier<Item> FRUIT_BOWL;
    public static Supplier<Item> GLISTERING_FRUIT_BOWL;
    public static Supplier<Item> PUMPKIN_SOUP;
    public static Supplier<Item> CARROT_SALAD;
    public static Supplier<Item> MASHED_POTATOES;
    public static Supplier<Item> SPIDER_SOUP;
    public static Supplier<Item> FISH_SOUP;
    public static Supplier<Item> FISH_STOCK;
    public static Supplier<Item> BAT_SOUP;
    public static Supplier<Item> FIERY_STEW;
    public static Supplier<Item> FUNGI_STEW;
    public static Supplier<Item> GOLDEN_CARROT_SALAD;
    public static Supplier<Item> BEETROOT_SALAD;

    // Drinks
    public static Supplier<Item> SWEET_BERRY_WINE;
    public static Supplier<Item> CACTUS_SAP;
    public static Supplier<Item> CHORUS_JUICE;
    public static Supplier<Item> APPLE_CIDER;
    public static Supplier<Item> GOLDEN_APPLE_CIDER;
    public static Supplier<Item> SUSPICIOUS_SUBSTANCE;
    public static Supplier<Item> MELON_JUICE;
    public static Supplier<Item> GLISTERING_MELON_JUICE;
    public static Supplier<Item> MILK_BOTTLE;
    public static Supplier<Item> CHOCOLATE_MILK_BOTTLE;
    public static Supplier<Item> HOT_COCOA;
    public static Supplier<Item> MULLED_CIDER;
    public static Supplier<Item> PUMPKIN_JUICE;
    public static Supplier<Item> GOLDEN_BERRY_WINE;
    public static Supplier<Item> GLOW_BERRY_WINE;

    // Food on a stick
    public static Supplier<Item> MARSHMALLOW_ON_A_STICK;
    public static Supplier<Item> BURNT_MARSHMALLOW_ON_A_STICK;
    public static Supplier<Item> SMOLDERING_MARSHMALLOW;
    public static Supplier<Item> COOKED_CHICKEN_SKEWER;
    public static Supplier<Item> COOKED_PORKCHOP_SKEWER;
    public static Supplier<Item> COOKED_MUTTON_SKEWER;
    public static Supplier<Item> STEAK_SKEWER;
    public static Supplier<Item> COOKED_RABBIT_SKEWER;
    public static Supplier<Item> HONEY_ROASTED_CHICKEN_SKEWER;
    public static Supplier<Item> MIXED_GRILL_SKEWER;
    public static Supplier<Item> SEASONED_PORK_SKEWER;
    public static Supplier<Item> SQUID_TENTACLE_SKEWER;
    public static Supplier<Item> GLOW_SQUID_TENTACLE_SKEWER;
    public static Supplier<Item> FISH_SKEWER;
    public static Supplier<Item> SPIDER_LEG_SKEWER;
    public static Supplier<Item> CAVE_SPIDER_LEG_SKEWER;

    // Ingredients
    public static Supplier<Item> HONEYED_WHEAT;
    public static Supplier<Item> FISH_BONES;
    public static Supplier<Item> BOWL_OF_WATER;
    public static Supplier<Item> BOWL_OF_FISH_BONES;

    private static final List<Supplier<Item>> ALL = new ArrayList<>();
    private static final Set<String> NAMES = new HashSet<>();
    private static BalmRegistrar.Scoped<Item> items;

    /** Every item of the mod, in the order the creative tab lists them. */
    public static List<Supplier<Item>> all() {
        return Collections.unmodifiableList(ALL);
    }

    public static void initialize(BalmRegistrar registrar) {
        items = registrar.scoped(Registries.ITEM, FoodEnhancements.MOD_ID);

        // Regular food
        BOILED_EGG = food("boiled_egg", food(3, 0.6F), 16);
        ROASTED_PUMPKIN_SEEDS = food("roasted_pumpkin_seeds", food(2, 0.5F));
        PUMPKIN_SLICE = food("pumpkin_slice", food(2, 0.5F));
        // As filling as vanilla's pumpkin pie.
        APPLE_PIE = food("apple_pie", food(8, 0.3F));
        SWEET_BERRY_PIE = food("sweet_berry_pie", food(7, 0.3F));
        GREEN_APPLE = food("green_apple", food(4, 0.3F));
        GRATED_CARROT = food("grated_carrot", food(2, 0.5F));
        HONEY_ROASTED_CHICKEN = food("honey_roasted_chicken", food(10, 0.65F));
        HONEY_TOAST = food("honey_toast", food(8, 0.8F));
        SEASONED_PORK = food("seasoned_pork", food(9, 0.8F));
        TOAST = food("toast", food(6, 0.6F));
        MILK_AND_HONEY_BREAD = food("milk_and_honey_bread", food(8, 0.8F));
        SPIDER_LEG = food("spider_leg", food(2, 0.25F)
                .effect(MobEffects.POISON, 200, 0, 1.0F));
        COOKED_SPIDER_LEG = food("cooked_spider_leg", food(5, 0.6F));
        CAVE_SPIDER_LEG = food("cave_spider_leg", food(2, 0.25F)
                .effect(MobEffects.POISON, 200, 1, 1.0F)
                .effect(MobEffects.NAUSEA, 400, 0, 1.0F));
        COOKED_CAVE_SPIDER_LEG = food("cooked_cave_spider_leg", food(5, 0.6F));
        GOLDEN_BERRIES = food("golden_berries", food(2, 1.0F)
                .effect(MobEffects.HASTE, 200, 0, 1.0F));
        // A cake cuts into 7 slices, one per bite of a placed cake, and each fills you up as much as a bite.
        CAKE_SLICE = food("cake_slice", food(2, 0.1F), 16);
        COOKIE_CRUMBS = food("cookie_crumbs", food(1, 0.1F));
        COOKED_MUSHROOM = food("cooked_mushroom", food(2, 0.5F));
        ROASTED_BEETROOT = food("roasted_beetroot", food(3, 0.6F));
        BAKED_APPLE = food("baked_apple", food(6, 0.4F));
        SQUID_TENTACLE = food("squid_tentacle", food(3, 0.83F)
                .effect(MobEffects.BLINDNESS, 100, 1, 1.0F));
        COOKED_SQUID_TENTACLE = food("cooked_squid_tentacle", food(6, 0.66F));
        GLOW_SQUID_TENTACLE = food("glow_squid_tentacle", food(3, 0.83F)
                .effect(MobEffects.GLOWING, 200, 0, 1.0F));
        COOKED_GLOW_SQUID_TENTACLE = food("cooked_glow_squid_tentacle", food(6, 0.66F)
                .effect(MobEffects.NIGHT_VISION, 600, 0, 1.0F));
        GELATIN = food("gelatin", food(2, 0.5F));
        ILLAGER_FLESH = food("illager_flesh", food(4, 0.37F)
                .effect(MobEffects.HUNGER, 300, 0, 0.7F));
        FISH_FILLET = food("fish_fillet", food(2, 0.5F));
        // Eaten as fast as dried kelp.
        SUSHI_ROLL = register("sushi_roll", properties -> food(4, 0.35F)
                .apply(properties, Consumables.defaultFood().consumeSeconds(0.8F)));
        FRIED_EGG = food("fried_egg", food(4, 0.6F));
        COOKED_FISH_FILLET = food("cooked_fish_fillet", food(6, 0.66F));
        BAT_WING = food("bat_wing", food(2, 0.25F)
                .effect(MobEffects.NAUSEA, 200, 0, 0.7F)
                .effect(MobEffects.POISON, 200, 0, 0.4F));
        COOKED_BAT_WING = food("cooked_bat_wing", food(5, 0.6F)
                .effect(MobEffects.NAUSEA, 200, 0, 0.3F));
        // Rotten flesh dried on a campfire or in a smoker, which takes the food poisoning out of it.
        JERKY = food("jerky", food(5, 0.5F));
        // A porkchop cuts into 2 rashers.
        BACON = food("bacon", food(2, 0.3F));
        COOKED_BACON = food("cooked_bacon", food(4, 0.8F));
        MUSHROOM_OMELETTE = food("mushroom_omelette", food(10, 0.6F));
        PANCAKES = food("pancakes", food(8, 0.6F));
        FRENCH_TOAST = food("french_toast", food(10, 0.6F));
        LOADED_POTATO = food("loaded_potato", food(10, 0.65F));
        FISH_AND_CHIPS = food("fish_and_chips", food(12, 0.6F));
        FULL_BREAKFAST = food("full_breakfast", food(16, 0.625F), 16);
        GRATED_GOLDEN_CARROT = food("grated_golden_carrot", food(3, 0.5F)
                .effect(MobEffects.NIGHT_VISION, 400, 0, 1.0F));
        GOLDEN_BERRY_PIE = food("golden_berry_pie", food(7, 0.6F)
                .effect(MobEffects.ABSORPTION, 600, 1, 1.0F));
        CREAMY_HONEY_TOAST = food("creamy_honey_toast", food(9, 0.85F));
        GLOW_BERRY_PIE = food("glow_berry_pie", food(7, 0.3F)
                .effect(MobEffects.GLOWING, 600, 0, 1.0F));
        MYSTERY_PIE = register("mystery_pie", MysteryPieItem::new, properties -> food(7, 0.3F).apply(properties, Consumables.defaultFood()));
        CARROT_CAKE = food("carrot_cake", food(9, 0.4F));
        MARSHMALLOW = food("marshmallow", food(3, 0.6F));
        BURNT_MARSHMALLOW = food("burnt_marshmallow", food(1, 0.33F)
                .effect(MobEffects.BLINDNESS, 100, 0, 1.0F));
        CARAMEL = food("caramel", food(2, 0.66F));
        CARAMEL_APPLE = food("caramel_apple", food(6, 0.66F));
        // Both give an effect depending on their flavour: jelly is more filling, ice cream's effect lasts longer.
        JELLY = flavoured("jelly", food(7, 0.66F), FoodVariants.JELLY_TYPE, 300);
        ICE_CREAM = flavoured("ice_cream", food(6, 0.35F), FoodVariants.ICE_CREAM_TYPE, 600);
        SMORE = food("smore", food(7, 0.5F));
        CARAMEL_MELON = food("caramel_melon", food(4, 0.66F));
        // Teleports like a chorus fruit, with the same cooldown.
        CARAMEL_CHORUS = register("caramel_chorus", properties -> food(6, 0.66F).teleport()
                .apply(properties, Consumables.defaultFood())
                .useCooldown(1.0F));
        CARAMEL_PUMPKIN = food("caramel_pumpkin", food(4, 0.66F));
        CARAMEL_CHOCOLATE = food("caramel_chocolate", food(4, 0.66F));
        CARAMEL_GLOW_BERRIES = food("caramel_glow_berries", food(4, 0.66F));
        CARAMEL_SWEET_BERRIES = food("caramel_sweet_berries", food(4, 0.66F));

        // Bowl food: hands the bowl back when eaten
        FRUIT_BOWL = bowl("fruit_bowl", food(7, 1.0F));
        GLISTERING_FRUIT_BOWL = bowl("glistering_fruit_bowl", food(7, 1.0F)
                .effect(MobEffects.ABSORPTION, 2400, 0, 1.0F)
                .effect(MobEffects.REGENERATION, 400, 1, 1.0F)
                .effect(MobEffects.RESISTANCE, 400, 1, 1.0F));
        PUMPKIN_SOUP = hotBowl("pumpkin_soup", food(5, 0.5F));
        CARROT_SALAD = bowl("carrot_salad", food(9, 0.66F));
        MASHED_POTATOES = bowl("mashed_potatoes", food(10, 0.75F));
        SPIDER_SOUP = hotBowl("spider_soup", food(11, 0.9F)
                .effect(MobEffects.HUNGER, 300, 0, 1.0F)
                .effect(MobEffects.WEAKNESS, 200, 0, 0.2F));
        FISH_SOUP = hotBowl("fish_soup", food(9, 0.8F));
        FISH_STOCK = hotBowl("fish_stock", food(2, 1.0F));
        BAT_SOUP = hotBowl("bat_soup", food(8, 0.6F)
                .effect(MobEffects.NAUSEA, 200, 0, 0.3F)
                .effect(MobEffects.POISON, 200, 0, 0.1F));
        FIERY_STEW = hotBowl("fiery_stew", food(6, 1.2F)
                .effect(MobEffects.FIRE_RESISTANCE, 1200, 0, 0.7F));
        // Made like mushroom stew, from the Nether's fungi, and just as filling.
        FUNGI_STEW = hotBowl("fungi_stew", food(6, 0.6F));
        GOLDEN_CARROT_SALAD = bowl("golden_carrot_salad", food(9, 0.66F)
                .effect(MobEffects.NIGHT_VISION, 2400, 0, 1.0F));
        BEETROOT_SALAD = bowl("beetroot_salad", food(7, 0.66F));

        // Drinks: hand the glass bottle back when drunk
        SWEET_BERRY_WINE = drink("sweet_berry_wine", food(3, 0.33F)
                .effect(MobEffects.NAUSEA, 200, 1, 1.0F));
        CACTUS_SAP = drink("cactus_sap", food(3, 0.33F));
        CHORUS_JUICE = register("chorus_juice", properties -> drink(properties, food(2, 0.5F).teleport())
                .useCooldown(1.0F)
                .rarity(Rarity.UNCOMMON));
        APPLE_CIDER = drink("apple_cider", food(3, 0.33F));
        GOLDEN_APPLE_CIDER = drink("golden_apple_cider", food(3, 0.33F)
                .effect(MobEffects.ABSORPTION, 1200, 0, 1.0F)
                .effect(MobEffects.REGENERATION, 200, 0, 1.0F));
        SUSPICIOUS_SUBSTANCE = drink("suspicious_substance", food(4, 0.5F)
                .effect(MobEffects.ABSORPTION, 600, 0, 0.4F)
                .effect(MobEffects.WEAKNESS, 400, 0, 0.3F));
        MELON_JUICE = drink("melon_juice", food(3, 0.33F));
        GLISTERING_MELON_JUICE = drink("glistering_melon_juice", food(4, 0.25F)
                .effect(MobEffects.ABSORPTION, 400, 0, 0.7F));
        // Clears status effects, like a bucket of milk.
        MILK_BOTTLE = drink("milk_bottle", food(2, 0.5F).clearEffects());
        CHOCOLATE_MILK_BOTTLE = drink("chocolate_milk_bottle", food(3, 0.5F)
                .effect(MobEffects.REGENERATION, 100, 0, 1.0F)
                .effect(MobEffects.HEALTH_BOOST, 400, 0, 1.0F));
        HOT_COCOA = register("hot_cocoa", HotFoodItem::new, properties -> drink(properties, food(4, 0.5F)
                .effect(MobEffects.REGENERATION, 200, 0, 1.0F)
                .effect(MobEffects.HEALTH_BOOST, 600, 0, 1.0F)));
        MULLED_CIDER = register("mulled_cider", HotFoodItem::new, properties -> drink(properties, food(4, 0.5F)
                .effect(MobEffects.SPEED, 400, 0, 1.0F)));
        PUMPKIN_JUICE = drink("pumpkin_juice", food(3, 0.33F));
        GOLDEN_BERRY_WINE = drink("golden_berry_wine", food(3, 0.33F)
                .effect(MobEffects.NAUSEA, 200, 1, 1.0F)
                .effect(MobEffects.ABSORPTION, 400, 1, 1.0F));
        GLOW_BERRY_WINE = drink("glow_berry_wine", food(3, 0.33F)
                .effect(MobEffects.NAUSEA, 200, 1, 1.0F)
                .effect(MobEffects.GLOWING, 800, 0, 1.0F));

        // Food on a stick: hands the stick back when eaten. A skewer fills you up at least as much as its
        // two pieces eaten on their own, up to the 20 points of saturation a player can hold.
        MARSHMALLOW_ON_A_STICK = stick("marshmallow_on_a_stick", food(3, 0.6F));
        BURNT_MARSHMALLOW_ON_A_STICK = stick("burnt_marshmallow_on_a_stick", food(1, 0.33F)
                .effect(MobEffects.BLINDNESS, 100, 0, 1.0F));
        // Leaves its stick in the crafting grid, as a s'more has none.
        SMOLDERING_MARSHMALLOW = register("smoldering_marshmallow", properties -> stick(properties, food(5, 0.4F)).craftRemainder(Items.STICK));
        COOKED_CHICKEN_SKEWER = stick("cooked_chicken_skewer", food(13, 0.65F));
        COOKED_PORKCHOP_SKEWER = stick("cooked_porkchop_skewer", food(17, 0.588F));
        COOKED_MUTTON_SKEWER = stick("cooked_mutton_skewer", food(13, 0.769F));
        STEAK_SKEWER = stick("steak_skewer", food(17, 0.588F));
        COOKED_RABBIT_SKEWER = stick("cooked_rabbit_skewer", food(11, 0.65F));
        HONEY_ROASTED_CHICKEN_SKEWER = stick("honey_roasted_chicken_skewer", food(20, 0.5F)
                .effect(MobEffects.HEALTH_BOOST, 600, 0, 1.0F));
        MIXED_GRILL_SKEWER = stick("mixed_grill_skewer", food(17, 0.588F));
        SEASONED_PORK_SKEWER = stick("seasoned_pork_skewer", food(19, 0.526F));
        SQUID_TENTACLE_SKEWER = stick("squid_tentacle_skewer", food(13, 0.7F));
        GLOW_SQUID_TENTACLE_SKEWER = stick("glow_squid_tentacle_skewer", food(13, 0.7F)
                .effect(MobEffects.NIGHT_VISION, 1200, 0, 1.0F));
        FISH_SKEWER = stick("fish_skewer", food(13, 0.65F));
        SPIDER_LEG_SKEWER = stick("spider_leg_skewer", food(11, 0.65F));
        CAVE_SPIDER_LEG_SKEWER = stick("cave_spider_leg_skewer", food(11, 0.65F));

        // Ingredients
        HONEYED_WHEAT = register("honeyed_wheat", properties -> properties);
        FISH_BONES = register("fish_bones", properties -> properties);
        BOWL_OF_WATER = register("bowl_of_water", properties -> properties.stacksTo(16));
        BOWL_OF_FISH_BONES = register("bowl_of_fish_bones", properties -> properties.stacksTo(16));

        if (!NAMES.containsAll(Compostables.CHANCES.keySet())) {
            throw new IllegalStateException("Compostable items that are not registered: " + Compostables.CHANCES.keySet().stream()
                    .filter(name -> !NAMES.contains(name)).toList());
        }
    }

    /**
     * Registers through Balm's plain registrar and hands out a supplier that is only read once the
     * item exists: on Forge that is after Forge's registry event, and Balm's item registrar (which
     * asks for the item's holder straight away) crashes there on Minecraft 26.3 and 26.4.
     */
    private static Supplier<Item> register(String name, Function<Item.Properties, Item> factory, UnaryOperator<Item.Properties> properties) {
        Supplier<Item> item = items.register(name, id -> factory.apply(compostable(name,
                properties.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)))))).asSupplier();
        ALL.add(item);
        NAMES.add(name);
        return item;
    }

    private static Supplier<Item> register(String name, UnaryOperator<Item.Properties> properties) {
        return register(name, Item::new, properties);
    }

    /** Lets a composter take the item, with the chance shared/data/compostables.json gives it. */
    private static Item.Properties compostable(String name, Item.Properties properties) {
        Float chance = Compostables.CHANCES.get(name);
        return chance == null ? properties : properties.compostable(compostChance(name, chance));
    }

    /** The game's composter chances are presets; tools/generate_data.py only allows these. */
    private static ResourceKey<ContextIntProvider> compostChance(String name, float chance) {
        return switch (Math.round(chance * 100.0F)) {
            case 30 -> ContextIntProviders.COMPOSTABLE_LOW;
            case 50 -> ContextIntProviders.COMPOSTABLE_LOW_MEDIUM;
            case 65 -> ContextIntProviders.COMPOSTABLE_MEDIUM;
            case 85 -> ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH;
            case 100 -> ContextIntProviders.COMPOSTABLE_ALWAYS_ADD_ONE;
            default -> throw new IllegalArgumentException("No composter preset for " + name + "'s chance " + chance);
        };
    }

    private static Supplier<Item> food(String name, Food food) {
        return register(name, properties -> food.apply(properties, Consumables.defaultFood()));
    }

    private static Supplier<Item> food(String name, Food food, int maxStackSize) {
        return register(name, properties -> food.apply(properties, Consumables.defaultFood()).stacksTo(maxStackSize));
    }

    /** Food whose flavour, stored under {@code variantKey}, gives an effect for {@code duration} ticks. */
    private static Supplier<Item> flavoured(String name, Food food, String variantKey, int duration) {
        return register(name, properties -> new FlavouredFoodItem(properties, variantKey, duration),
                properties -> food.apply(properties, Consumables.defaultFood()));
    }

    /**
     * Bowl food has no crafting remainder on purpose: recipes that use it (such as the fish soup)
     * keep the bowl in their result, so giving one back in the grid would duplicate bowls.
     */
    private static Supplier<Item> bowl(String name, Food food) {
        return register(name, properties -> bowl(properties, food));
    }

    /** A soup or stew, which thaws whoever eats it. */
    private static Supplier<Item> hotBowl(String name, Food food) {
        return register(name, HotFoodItem::new, properties -> bowl(properties, food));
    }

    private static Item.Properties bowl(Item.Properties properties, Food food) {
        return food.apply(properties, Consumables.defaultFood())
                .stacksTo(16)
                .usingConvertsTo(Items.BOWL);
    }

    private static Supplier<Item> drink(String name, Food food) {
        return register(name, properties -> drink(properties, food));
    }

    private static Item.Properties drink(Item.Properties properties, Food food) {
        return food.alwaysEdible().apply(properties, Consumables.defaultDrink())
                .stacksTo(16)
                .craftRemainder(Items.GLASS_BOTTLE)
                .usingConvertsTo(Items.GLASS_BOTTLE);
    }

    private static Supplier<Item> stick(String name, Food food) {
        return register(name, properties -> stick(properties, food));
    }

    private static Item.Properties stick(Item.Properties properties, Food food) {
        return food.apply(properties, Consumables.defaultFood())
                .stacksTo(16)
                .usingConvertsTo(Items.STICK);
    }

    private static Food food(int nutrition, float saturation) {
        return new Food(nutrition, saturation);
    }

    /**
     * How filling a food is and what eating it does. The game keeps the two apart: hunger and saturation
     * in the food component, effects (each with its own chance) in the consumable component.
     */
    private static final class Food {

        private final FoodProperties.Builder food;
        private final List<ConsumeEffect> effects = new ArrayList<>();

        private Food(int nutrition, float saturation) {
            this.food = new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation);
        }

        private Food effect(Holder<MobEffect> effect, int duration, int amplifier, float probability) {
            effects.add(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(effect, duration, amplifier), probability));
            return this;
        }

        private Food alwaysEdible() {
            food.alwaysEdible();
            return this;
        }

        /** Clears the status effects of whoever drinks it, like a bucket of milk. */
        private Food clearEffects() {
            effects.add(ClearAllStatusEffectsConsumeEffect.INSTANCE);
            return this;
        }

        /** Teleports whoever eats it, like a chorus fruit. */
        private Food teleport() {
            effects.add(new TeleportRandomlyConsumeEffect());
            return this;
        }

        private Item.Properties apply(Item.Properties properties, Consumable.Builder consumable) {
            effects.forEach(consumable::onConsume);
            return properties.food(food.build(), consumable.build());
        }
    }
}
