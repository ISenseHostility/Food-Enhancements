package com.isensehostility.food_enhancements.init;

import com.isensehostility.food_enhancements.item.ChorusFoodItem;
import com.isensehostility.food_enhancements.item.ContainerFoodItem;
import com.isensehostility.food_enhancements.item.FlavouredFoodItem;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.item.HotFoodItem;
import com.isensehostility.food_enhancements.item.MilkBottleItem;
import com.isensehostility.food_enhancements.item.MysteryPieItem;
import net.blay09.mods.balm.api.DeferredObject;
import net.blay09.mods.balm.api.item.BalmItems;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;

import java.util.function.Supplier;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

public class ItemRegistry {

    // Regular food
    public static DeferredObject<Item> BOILED_EGG;
    public static DeferredObject<Item> ROASTED_PUMPKIN_SEEDS;
    public static DeferredObject<Item> PUMPKIN_SLICE;
    public static DeferredObject<Item> APPLE_PIE;
    public static DeferredObject<Item> SWEET_BERRY_PIE;
    public static DeferredObject<Item> GREEN_APPLE;
    public static DeferredObject<Item> GRATED_CARROT;
    public static DeferredObject<Item> HONEY_ROASTED_CHICKEN;
    public static DeferredObject<Item> HONEY_TOAST;
    public static DeferredObject<Item> SEASONED_PORK;
    public static DeferredObject<Item> TOAST;
    public static DeferredObject<Item> MILK_AND_HONEY_BREAD;
    public static DeferredObject<Item> SPIDER_LEG;
    public static DeferredObject<Item> COOKED_SPIDER_LEG;
    public static DeferredObject<Item> CAVE_SPIDER_LEG;
    public static DeferredObject<Item> COOKED_CAVE_SPIDER_LEG;
    public static DeferredObject<Item> GOLDEN_BERRIES;
    public static DeferredObject<Item> CAKE_SLICE;
    public static DeferredObject<Item> COOKIE_CRUMBS;
    public static DeferredObject<Item> COOKED_MUSHROOM;
    public static DeferredObject<Item> ROASTED_BEETROOT;
    public static DeferredObject<Item> BAKED_APPLE;
    public static DeferredObject<Item> SQUID_TENTACLE;
    public static DeferredObject<Item> COOKED_SQUID_TENTACLE;
    public static DeferredObject<Item> GLOW_SQUID_TENTACLE;
    public static DeferredObject<Item> COOKED_GLOW_SQUID_TENTACLE;
    public static DeferredObject<Item> GELATIN;
    public static DeferredObject<Item> ILLAGER_FLESH;
    public static DeferredObject<Item> FISH_FILLET;
    public static DeferredObject<Item> SUSHI_ROLL;
    public static DeferredObject<Item> FRIED_EGG;
    public static DeferredObject<Item> COOKED_FISH_FILLET;
    public static DeferredObject<Item> BAT_WING;
    public static DeferredObject<Item> COOKED_BAT_WING;
    public static DeferredObject<Item> JERKY;
    public static DeferredObject<Item> BACON;
    public static DeferredObject<Item> COOKED_BACON;
    public static DeferredObject<Item> MUSHROOM_OMELETTE;
    public static DeferredObject<Item> PANCAKES;
    public static DeferredObject<Item> FRENCH_TOAST;
    public static DeferredObject<Item> LOADED_POTATO;
    public static DeferredObject<Item> FISH_AND_CHIPS;
    public static DeferredObject<Item> FULL_BREAKFAST;
    public static DeferredObject<Item> GRATED_GOLDEN_CARROT;
    public static DeferredObject<Item> GOLDEN_BERRY_PIE;
    public static DeferredObject<Item> CREAMY_HONEY_TOAST;
    public static DeferredObject<Item> GLOW_BERRY_PIE;
    public static DeferredObject<Item> MYSTERY_PIE;
    public static DeferredObject<Item> CARROT_CAKE;
    public static DeferredObject<Item> MARSHMALLOW;
    public static DeferredObject<Item> BURNT_MARSHMALLOW;
    public static DeferredObject<Item> CARAMEL;
    public static DeferredObject<Item> CARAMEL_APPLE;
    public static DeferredObject<Item> JELLY;
    public static DeferredObject<Item> ICE_CREAM;
    public static DeferredObject<Item> SMORE;
    public static DeferredObject<Item> CARAMEL_MELON;
    public static DeferredObject<Item> CARAMEL_CHORUS;
    public static DeferredObject<Item> CARAMEL_PUMPKIN;
    public static DeferredObject<Item> CARAMEL_CHOCOLATE;
    public static DeferredObject<Item> CARAMEL_GLOW_BERRIES;
    public static DeferredObject<Item> CARAMEL_SWEET_BERRIES;

    // Bowl food
    public static DeferredObject<Item> FRUIT_BOWL;
    public static DeferredObject<Item> GLISTERING_FRUIT_BOWL;
    public static DeferredObject<Item> PUMPKIN_SOUP;
    public static DeferredObject<Item> CARROT_SALAD;
    public static DeferredObject<Item> MASHED_POTATOES;
    public static DeferredObject<Item> SPIDER_SOUP;
    public static DeferredObject<Item> FISH_SOUP;
    public static DeferredObject<Item> FISH_STOCK;
    public static DeferredObject<Item> BAT_SOUP;
    public static DeferredObject<Item> FIERY_STEW;
    public static DeferredObject<Item> FUNGI_STEW;
    public static DeferredObject<Item> GOLDEN_CARROT_SALAD;
    public static DeferredObject<Item> BEETROOT_SALAD;

    // Drinks
    public static DeferredObject<Item> SWEET_BERRY_WINE;
    public static DeferredObject<Item> CACTUS_SAP;
    public static DeferredObject<Item> CHORUS_JUICE;
    public static DeferredObject<Item> APPLE_CIDER;
    public static DeferredObject<Item> GOLDEN_APPLE_CIDER;
    public static DeferredObject<Item> SUSPICIOUS_SUBSTANCE;
    public static DeferredObject<Item> MELON_JUICE;
    public static DeferredObject<Item> GLISTERING_MELON_JUICE;
    public static DeferredObject<Item> MILK_BOTTLE;
    public static DeferredObject<Item> CHOCOLATE_MILK_BOTTLE;
    public static DeferredObject<Item> HOT_COCOA;
    public static DeferredObject<Item> MULLED_CIDER;
    public static DeferredObject<Item> PUMPKIN_JUICE;
    public static DeferredObject<Item> GOLDEN_BERRY_WINE;
    public static DeferredObject<Item> GLOW_BERRY_WINE;

    // Food on a stick
    public static DeferredObject<Item> MARSHMALLOW_ON_A_STICK;
    public static DeferredObject<Item> BURNT_MARSHMALLOW_ON_A_STICK;
    public static DeferredObject<Item> SMOLDERING_MARSHMALLOW;
    public static DeferredObject<Item> COOKED_CHICKEN_SKEWER;
    public static DeferredObject<Item> COOKED_PORKCHOP_SKEWER;
    public static DeferredObject<Item> COOKED_MUTTON_SKEWER;
    public static DeferredObject<Item> STEAK_SKEWER;
    public static DeferredObject<Item> COOKED_RABBIT_SKEWER;
    public static DeferredObject<Item> HONEY_ROASTED_CHICKEN_SKEWER;
    public static DeferredObject<Item> MIXED_GRILL_SKEWER;
    public static DeferredObject<Item> SEASONED_PORK_SKEWER;
    public static DeferredObject<Item> SQUID_TENTACLE_SKEWER;
    public static DeferredObject<Item> GLOW_SQUID_TENTACLE_SKEWER;
    public static DeferredObject<Item> FISH_SKEWER;
    public static DeferredObject<Item> SPIDER_LEG_SKEWER;
    public static DeferredObject<Item> CAVE_SPIDER_LEG_SKEWER;

    // Ingredients
    public static DeferredObject<Item> HONEYED_WHEAT;
    public static DeferredObject<Item> FISH_BONES;
    public static DeferredObject<Item> BOWL_OF_WATER;
    public static DeferredObject<Item> BOWL_OF_FISH_BONES;

    private static BalmItems items;

    public static void initialize(BalmItems balmItems) {
        items = balmItems;

        // Regular food
        BOILED_EGG = food("boiled_egg", food(3, 0.6F), 16);
        ROASTED_PUMPKIN_SEEDS = food("roasted_pumpkin_seeds", food(2, 0.5F));
        PUMPKIN_SLICE = food("pumpkin_slice", food(2, 0.5F));
        // As filling as vanilla's pumpkin pie.
        APPLE_PIE = food("apple_pie", food(8, 0.3F));
        SWEET_BERRY_PIE = food("sweet_berry_pie", food(7, 0.3F));
        GREEN_APPLE = food("green_apple", food(4, 0.3F));
        GRATED_CARROT = food("grated_carrot", food(2, 0.5F));
        HONEY_ROASTED_CHICKEN = food("honey_roasted_chicken", food(10, 0.65F).meat());
        HONEY_TOAST = food("honey_toast", food(8, 0.8F));
        SEASONED_PORK = food("seasoned_pork", food(9, 0.8F).meat());
        TOAST = food("toast", food(6, 0.6F));
        MILK_AND_HONEY_BREAD = food("milk_and_honey_bread", food(8, 0.8F));
        SPIDER_LEG = food("spider_leg", food(2, 0.25F).meat()
                .effect(effect(MobEffects.POISON, 200, 0), 1.0F));
        COOKED_SPIDER_LEG = food("cooked_spider_leg", food(5, 0.6F).meat());
        CAVE_SPIDER_LEG = food("cave_spider_leg", food(2, 0.25F).meat()
                .effect(effect(MobEffects.POISON, 200, 1), 1.0F)
                .effect(effect(MobEffects.CONFUSION, 400, 0), 1.0F));
        COOKED_CAVE_SPIDER_LEG = food("cooked_cave_spider_leg", food(5, 0.6F).meat());
        GOLDEN_BERRIES = food("golden_berries", food(2, 1.0F)
                .effect(effect(MobEffects.DIG_SPEED, 200, 0), 1.0F));
        // A cake cuts into 7 slices, one per bite of a placed cake, and each fills you up as much as a bite.
        CAKE_SLICE = food("cake_slice", food(2, 0.1F), 16);
        COOKIE_CRUMBS = food("cookie_crumbs", food(1, 0.1F));
        COOKED_MUSHROOM = food("cooked_mushroom", food(2, 0.5F));
        ROASTED_BEETROOT = food("roasted_beetroot", food(3, 0.6F));
        BAKED_APPLE = food("baked_apple", food(6, 0.4F));
        SQUID_TENTACLE = food("squid_tentacle", food(3, 0.83F).meat()
                .effect(effect(MobEffects.BLINDNESS, 100, 1), 1.0F));
        COOKED_SQUID_TENTACLE = food("cooked_squid_tentacle", food(6, 0.66F).meat());
        GLOW_SQUID_TENTACLE = food("glow_squid_tentacle", food(3, 0.83F).meat()
                .effect(effect(MobEffects.GLOWING, 200, 0), 1.0F));
        COOKED_GLOW_SQUID_TENTACLE = food("cooked_glow_squid_tentacle", food(6, 0.66F).meat()
                .effect(effect(MobEffects.NIGHT_VISION, 600, 0), 1.0F));
        GELATIN = food("gelatin", food(2, 0.5F));
        ILLAGER_FLESH = food("illager_flesh", food(4, 0.37F).meat()
                .effect(effect(MobEffects.HUNGER, 300, 0), 0.7F));
        FISH_FILLET = food("fish_fillet", food(2, 0.5F));
        // Eaten as fast as dried kelp.
        SUSHI_ROLL = food("sushi_roll", food(4, 0.35F).fast());
        FRIED_EGG = food("fried_egg", food(4, 0.6F));
        COOKED_FISH_FILLET = food("cooked_fish_fillet", food(6, 0.66F));
        BAT_WING = food("bat_wing", food(2, 0.25F).meat()
                .effect(effect(MobEffects.CONFUSION, 200, 0), 0.7F)
                .effect(effect(MobEffects.POISON, 200, 0), 0.4F));
        COOKED_BAT_WING = food("cooked_bat_wing", food(5, 0.6F).meat()
                .effect(effect(MobEffects.CONFUSION, 200, 0), 0.3F));
        // Rotten flesh dried on a campfire or in a smoker, which takes the food poisoning out of it.
        JERKY = food("jerky", food(5, 0.5F).meat());
        // A porkchop cuts into 2 rashers.
        BACON = food("bacon", food(2, 0.3F).meat());
        COOKED_BACON = food("cooked_bacon", food(4, 0.8F).meat());
        MUSHROOM_OMELETTE = food("mushroom_omelette", food(10, 0.6F));
        PANCAKES = food("pancakes", food(8, 0.6F));
        FRENCH_TOAST = food("french_toast", food(10, 0.6F));
        LOADED_POTATO = food("loaded_potato", food(10, 0.65F));
        FISH_AND_CHIPS = food("fish_and_chips", food(12, 0.6F));
        FULL_BREAKFAST = food("full_breakfast", food(16, 0.625F), 16);
        GRATED_GOLDEN_CARROT = food("grated_golden_carrot", food(3, 0.5F)
                .effect(effect(MobEffects.NIGHT_VISION, 400, 0), 1.0F));
        GOLDEN_BERRY_PIE = food("golden_berry_pie", food(7, 0.6F)
                .effect(effect(MobEffects.ABSORPTION, 600, 1), 1.0F));
        CREAMY_HONEY_TOAST = food("creamy_honey_toast", food(9, 0.85F));
        GLOW_BERRY_PIE = food("glow_berry_pie", food(7, 0.3F)
                .effect(effect(MobEffects.GLOWING, 600, 0), 1.0F));
        MYSTERY_PIE = register("mystery_pie", () -> new MysteryPieItem(new Item.Properties().food(food(7, 0.3F).build())));
        CARROT_CAKE = food("carrot_cake", food(9, 0.4F));
        MARSHMALLOW = food("marshmallow", food(3, 0.6F));
        BURNT_MARSHMALLOW = food("burnt_marshmallow", food(1, 0.33F)
                .effect(effect(MobEffects.BLINDNESS, 100, 0), 1.0F));
        CARAMEL = food("caramel", food(2, 0.66F));
        CARAMEL_APPLE = food("caramel_apple", food(6, 0.66F));
        // Both give an effect depending on their flavour: jelly is more filling, ice cream's effect lasts longer.
        JELLY = flavoured("jelly", food(7, 0.66F), FoodVariants.JELLY_TYPE, 300);
        ICE_CREAM = flavoured("ice_cream", food(6, 0.35F), FoodVariants.ICE_CREAM_TYPE, 600);
        SMORE = food("smore", food(7, 0.5F));
        CARAMEL_MELON = food("caramel_melon", food(4, 0.66F));
        CARAMEL_CHORUS = register("caramel_chorus", () -> new ChorusFoodItem(new Item.Properties()
                .food(food(6, 0.66F).build()), null));
        CARAMEL_PUMPKIN = food("caramel_pumpkin", food(4, 0.66F));
        CARAMEL_CHOCOLATE = food("caramel_chocolate", food(4, 0.66F));
        CARAMEL_GLOW_BERRIES = food("caramel_glow_berries", food(4, 0.66F));
        CARAMEL_SWEET_BERRIES = food("caramel_sweet_berries", food(4, 0.66F));

        // Bowl food: hands the bowl back when eaten
        FRUIT_BOWL = bowl("fruit_bowl", food(7, 1.0F));
        GLISTERING_FRUIT_BOWL = bowl("glistering_fruit_bowl", food(7, 1.0F)
                .effect(effect(MobEffects.ABSORPTION, 2400, 0), 1.0F)
                .effect(effect(MobEffects.REGENERATION, 400, 1), 1.0F)
                .effect(effect(MobEffects.DAMAGE_RESISTANCE, 400, 1), 1.0F));
        PUMPKIN_SOUP = hotBowl("pumpkin_soup", food(5, 0.5F));
        CARROT_SALAD = bowl("carrot_salad", food(9, 0.66F));
        MASHED_POTATOES = bowl("mashed_potatoes", food(10, 0.75F));
        SPIDER_SOUP = hotBowl("spider_soup", food(11, 0.9F)
                .effect(effect(MobEffects.HUNGER, 300, 0), 1.0F)
                .effect(effect(MobEffects.WEAKNESS, 200, 0), 0.2F));
        FISH_SOUP = hotBowl("fish_soup", food(9, 0.8F));
        FISH_STOCK = hotBowl("fish_stock", food(2, 1.0F));
        BAT_SOUP = hotBowl("bat_soup", food(8, 0.6F)
                .effect(effect(MobEffects.CONFUSION, 200, 0), 0.3F)
                .effect(effect(MobEffects.POISON, 200, 0), 0.1F));
        FIERY_STEW = hotBowl("fiery_stew", food(6, 1.2F)
                .effect(effect(MobEffects.FIRE_RESISTANCE, 1200, 0), 0.7F));
        // Made like mushroom stew, from the Nether's fungi, and just as filling.
        FUNGI_STEW = hotBowl("fungi_stew", food(6, 0.6F));
        GOLDEN_CARROT_SALAD = bowl("golden_carrot_salad", food(9, 0.66F)
                .effect(effect(MobEffects.NIGHT_VISION, 2400, 0), 1.0F));
        BEETROOT_SALAD = bowl("beetroot_salad", food(7, 0.66F));

        // Drinks: hand the glass bottle back when drunk
        SWEET_BERRY_WINE = drink("sweet_berry_wine", food(3, 0.33F)
                .effect(effect(MobEffects.CONFUSION, 200, 1), 1.0F));
        CACTUS_SAP = drink("cactus_sap", food(3, 0.33F));
        CHORUS_JUICE = register("chorus_juice", () -> new ChorusFoodItem(new Item.Properties()
                .food(food(2, 0.5F).alwaysEat().build())
                .stacksTo(16)
                .craftRemainder(Items.GLASS_BOTTLE)
                .rarity(Rarity.UNCOMMON), Items.GLASS_BOTTLE));
        APPLE_CIDER = drink("apple_cider", food(3, 0.33F));
        GOLDEN_APPLE_CIDER = drink("golden_apple_cider", food(3, 0.33F)
                .effect(effect(MobEffects.ABSORPTION, 1200, 0), 1.0F)
                .effect(effect(MobEffects.REGENERATION, 200, 0), 1.0F));
        SUSPICIOUS_SUBSTANCE = drink("suspicious_substance", food(4, 0.5F)
                .effect(effect(MobEffects.ABSORPTION, 600, 0), 0.4F)
                .effect(effect(MobEffects.WEAKNESS, 400, 0), 0.3F));
        MELON_JUICE = drink("melon_juice", food(3, 0.33F));
        GLISTERING_MELON_JUICE = drink("glistering_melon_juice", food(4, 0.25F)
                .effect(effect(MobEffects.ABSORPTION, 400, 0), 0.7F));
        MILK_BOTTLE = register("milk_bottle", () -> new MilkBottleItem(drinkProperties(food(2, 0.5F)), Items.GLASS_BOTTLE));
        CHOCOLATE_MILK_BOTTLE = drink("chocolate_milk_bottle", food(3, 0.5F)
                .effect(effect(MobEffects.REGENERATION, 100, 0), 1.0F)
                .effect(effect(MobEffects.HEALTH_BOOST, 400, 0), 1.0F));
        HOT_COCOA = register("hot_cocoa", () -> new HotFoodItem(drinkProperties(food(4, 0.5F)
                .effect(effect(MobEffects.REGENERATION, 200, 0), 1.0F)
                .effect(effect(MobEffects.HEALTH_BOOST, 600, 0), 1.0F)), Items.GLASS_BOTTLE, true));
        MULLED_CIDER = register("mulled_cider", () -> new HotFoodItem(drinkProperties(food(4, 0.5F)
                .effect(effect(MobEffects.MOVEMENT_SPEED, 400, 0), 1.0F)), Items.GLASS_BOTTLE, true));
        PUMPKIN_JUICE = drink("pumpkin_juice", food(3, 0.33F));
        GOLDEN_BERRY_WINE = drink("golden_berry_wine", food(3, 0.33F)
                .effect(effect(MobEffects.CONFUSION, 200, 1), 1.0F)
                .effect(effect(MobEffects.ABSORPTION, 400, 1), 1.0F));
        GLOW_BERRY_WINE = drink("glow_berry_wine", food(3, 0.33F)
                .effect(effect(MobEffects.CONFUSION, 200, 1), 1.0F)
                .effect(effect(MobEffects.GLOWING, 800, 0), 1.0F));

        // Food on a stick: hands the stick back when eaten. A skewer fills you up at least as much as its
        // two pieces eaten on their own, up to the 20 points of saturation a player can hold.
        MARSHMALLOW_ON_A_STICK = stick("marshmallow_on_a_stick", food(3, 0.6F));
        BURNT_MARSHMALLOW_ON_A_STICK = stick("burnt_marshmallow_on_a_stick", food(1, 0.33F)
                .effect(effect(MobEffects.BLINDNESS, 100, 0), 1.0F));
        // Leaves its stick in the crafting grid, as a s'more has none.
        SMOLDERING_MARSHMALLOW = register("smoldering_marshmallow", () -> new ContainerFoodItem(
                stickProperties(food(5, 0.4F)).craftRemainder(Items.STICK), Items.STICK, false));
        COOKED_CHICKEN_SKEWER = stick("cooked_chicken_skewer", food(13, 0.65F));
        COOKED_PORKCHOP_SKEWER = stick("cooked_porkchop_skewer", food(17, 0.588F));
        COOKED_MUTTON_SKEWER = stick("cooked_mutton_skewer", food(13, 0.769F));
        STEAK_SKEWER = stick("steak_skewer", food(17, 0.588F));
        COOKED_RABBIT_SKEWER = stick("cooked_rabbit_skewer", food(11, 0.65F));
        HONEY_ROASTED_CHICKEN_SKEWER = stick("honey_roasted_chicken_skewer", food(20, 0.5F)
                .effect(effect(MobEffects.HEALTH_BOOST, 600, 0), 1.0F));
        MIXED_GRILL_SKEWER = stick("mixed_grill_skewer", food(17, 0.588F));
        SEASONED_PORK_SKEWER = stick("seasoned_pork_skewer", food(19, 0.526F));
        SQUID_TENTACLE_SKEWER = stick("squid_tentacle_skewer", food(13, 0.7F));
        GLOW_SQUID_TENTACLE_SKEWER = stick("glow_squid_tentacle_skewer", food(13, 0.7F)
                .effect(effect(MobEffects.NIGHT_VISION, 1200, 0), 1.0F));
        FISH_SKEWER = stick("fish_skewer", food(13, 0.65F));
        SPIDER_LEG_SKEWER = stick("spider_leg_skewer", food(11, 0.65F));
        CAVE_SPIDER_LEG_SKEWER = stick("cave_spider_leg_skewer", food(11, 0.65F));

        // Ingredients
        HONEYED_WHEAT = register("honeyed_wheat", () -> new Item(new Item.Properties()));
        FISH_BONES = register("fish_bones", () -> new Item(new Item.Properties()));
        BOWL_OF_WATER = register("bowl_of_water", () -> new Item(new Item.Properties().stacksTo(16)));
        BOWL_OF_FISH_BONES = register("bowl_of_fish_bones", () -> new Item(new Item.Properties().stacksTo(16)));
    }

    private static DeferredObject<Item> register(String name, Supplier<Item> supplier) {
        return items.registerItem(identifier -> supplier.get(), id(name));
    }

    private static DeferredObject<Item> food(String name, FoodProperties.Builder food) {
        return register(name, () -> new Item(new Item.Properties().food(food.build())));
    }

    private static DeferredObject<Item> food(String name, FoodProperties.Builder food, int maxStackSize) {
        return register(name, () -> new Item(new Item.Properties().food(food.build()).stacksTo(maxStackSize)));
    }

    /** Food whose flavour, stored under {@code variantKey}, gives an effect for {@code duration} ticks. */
    private static DeferredObject<Item> flavoured(String name, FoodProperties.Builder food, String variantKey, int duration) {
        return register(name, () -> new FlavouredFoodItem(new Item.Properties().food(food.build()), variantKey, duration));
    }

    /**
     * Bowl food has no crafting remainder on purpose: recipes that use it (such as the fish soup)
     * keep the bowl in their result, so giving one back in the grid would duplicate bowls.
     */
    private static DeferredObject<Item> bowl(String name, FoodProperties.Builder food) {
        return register(name, () -> new ContainerFoodItem(new Item.Properties().food(food.build()).stacksTo(16), Items.BOWL, false));
    }

    /** A soup or stew, which thaws whoever eats it. */
    private static DeferredObject<Item> hotBowl(String name, FoodProperties.Builder food) {
        return register(name, () -> new HotFoodItem(new Item.Properties().food(food.build()).stacksTo(16), Items.BOWL, false));
    }

    private static DeferredObject<Item> drink(String name, FoodProperties.Builder food) {
        return register(name, () -> new ContainerFoodItem(drinkProperties(food), Items.GLASS_BOTTLE, true));
    }

    private static Item.Properties drinkProperties(FoodProperties.Builder food) {
        return new Item.Properties()
                .food(food.alwaysEat().build())
                .stacksTo(16)
                .craftRemainder(Items.GLASS_BOTTLE);
    }

    private static DeferredObject<Item> stick(String name, FoodProperties.Builder food) {
        return register(name, () -> new ContainerFoodItem(stickProperties(food), Items.STICK, false));
    }

    private static Item.Properties stickProperties(FoodProperties.Builder food) {
        return new Item.Properties().food(food.build()).stacksTo(16);
    }

    private static FoodProperties.Builder food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation);
    }

    private static MobEffectInstance effect(MobEffect effect, int duration, int amplifier) {
        return new MobEffectInstance(effect, duration, amplifier);
    }
}
