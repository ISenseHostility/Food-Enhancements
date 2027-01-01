package com.isensehostility.food_enhancements.init;

import com.isensehostility.food_enhancements.item.FlavouredFoodItem;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.item.HotFoodItem;
import com.isensehostility.food_enhancements.item.MysteryPieItem;
import net.blay09.mods.balm.world.item.BalmItemRegistrar;
import net.minecraft.core.Holder;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class ItemRegistry {

    // Regular food
    public static Holder<Item> BOILED_EGG;
    public static Holder<Item> ROASTED_PUMPKIN_SEEDS;
    public static Holder<Item> PUMPKIN_SLICE;
    public static Holder<Item> APPLE_PIE;
    public static Holder<Item> SWEET_BERRY_PIE;
    public static Holder<Item> GREEN_APPLE;
    public static Holder<Item> GRATED_CARROT;
    public static Holder<Item> HONEY_ROASTED_CHICKEN;
    public static Holder<Item> HONEY_TOAST;
    public static Holder<Item> SEASONED_PORK;
    public static Holder<Item> TOAST;
    public static Holder<Item> MILK_AND_HONEY_BREAD;
    public static Holder<Item> SPIDER_LEG;
    public static Holder<Item> COOKED_SPIDER_LEG;
    public static Holder<Item> CAVE_SPIDER_LEG;
    public static Holder<Item> COOKED_CAVE_SPIDER_LEG;
    public static Holder<Item> GOLDEN_BERRIES;
    public static Holder<Item> CAKE_SLICE;
    public static Holder<Item> COOKIE_CRUMBS;
    public static Holder<Item> COOKED_MUSHROOM;
    public static Holder<Item> ROASTED_BEETROOT;
    public static Holder<Item> BAKED_APPLE;
    public static Holder<Item> SQUID_TENTACLE;
    public static Holder<Item> COOKED_SQUID_TENTACLE;
    public static Holder<Item> GLOW_SQUID_TENTACLE;
    public static Holder<Item> COOKED_GLOW_SQUID_TENTACLE;
    public static Holder<Item> GELATIN;
    public static Holder<Item> ILLAGER_FLESH;
    public static Holder<Item> FISH_FILLET;
    public static Holder<Item> SUSHI_ROLL;
    public static Holder<Item> FRIED_EGG;
    public static Holder<Item> COOKED_FISH_FILLET;
    public static Holder<Item> BAT_WING;
    public static Holder<Item> COOKED_BAT_WING;
    public static Holder<Item> JERKY;
    public static Holder<Item> BACON;
    public static Holder<Item> COOKED_BACON;
    public static Holder<Item> MUSHROOM_OMELETTE;
    public static Holder<Item> PANCAKES;
    public static Holder<Item> FRENCH_TOAST;
    public static Holder<Item> LOADED_POTATO;
    public static Holder<Item> FISH_AND_CHIPS;
    public static Holder<Item> FULL_BREAKFAST;
    public static Holder<Item> GRATED_GOLDEN_CARROT;
    public static Holder<Item> GOLDEN_BERRY_PIE;
    public static Holder<Item> CREAMY_HONEY_TOAST;
    public static Holder<Item> GLOW_BERRY_PIE;
    public static Holder<Item> MYSTERY_PIE;
    public static Holder<Item> CARROT_CAKE;
    public static Holder<Item> MARSHMALLOW;
    public static Holder<Item> BURNT_MARSHMALLOW;
    public static Holder<Item> CARAMEL;
    public static Holder<Item> CARAMEL_APPLE;
    public static Holder<Item> JELLY;
    public static Holder<Item> ICE_CREAM;
    public static Holder<Item> SMORE;
    public static Holder<Item> CARAMEL_MELON;
    public static Holder<Item> CARAMEL_CHORUS;
    public static Holder<Item> CARAMEL_PUMPKIN;
    public static Holder<Item> CARAMEL_CHOCOLATE;
    public static Holder<Item> CARAMEL_GLOW_BERRIES;
    public static Holder<Item> CARAMEL_SWEET_BERRIES;

    // Bowl food
    public static Holder<Item> FRUIT_BOWL;
    public static Holder<Item> GLISTERING_FRUIT_BOWL;
    public static Holder<Item> PUMPKIN_SOUP;
    public static Holder<Item> CARROT_SALAD;
    public static Holder<Item> MASHED_POTATOES;
    public static Holder<Item> SPIDER_SOUP;
    public static Holder<Item> FISH_SOUP;
    public static Holder<Item> FISH_STOCK;
    public static Holder<Item> BAT_SOUP;
    public static Holder<Item> FIERY_STEW;
    public static Holder<Item> FUNGI_STEW;
    public static Holder<Item> GOLDEN_CARROT_SALAD;
    public static Holder<Item> BEETROOT_SALAD;

    // Drinks
    public static Holder<Item> SWEET_BERRY_WINE;
    public static Holder<Item> CACTUS_SAP;
    public static Holder<Item> CHORUS_JUICE;
    public static Holder<Item> APPLE_CIDER;
    public static Holder<Item> GOLDEN_APPLE_CIDER;
    public static Holder<Item> SUSPICIOUS_SUBSTANCE;
    public static Holder<Item> MELON_JUICE;
    public static Holder<Item> GLISTERING_MELON_JUICE;
    public static Holder<Item> MILK_BOTTLE;
    public static Holder<Item> CHOCOLATE_MILK_BOTTLE;
    public static Holder<Item> HOT_COCOA;
    public static Holder<Item> MULLED_CIDER;
    public static Holder<Item> PUMPKIN_JUICE;
    public static Holder<Item> GOLDEN_BERRY_WINE;
    public static Holder<Item> GLOW_BERRY_WINE;

    // Food on a stick
    public static Holder<Item> MARSHMALLOW_ON_A_STICK;
    public static Holder<Item> BURNT_MARSHMALLOW_ON_A_STICK;
    public static Holder<Item> SMOLDERING_MARSHMALLOW;
    public static Holder<Item> COOKED_CHICKEN_SKEWER;
    public static Holder<Item> COOKED_PORKCHOP_SKEWER;
    public static Holder<Item> COOKED_MUTTON_SKEWER;
    public static Holder<Item> STEAK_SKEWER;
    public static Holder<Item> COOKED_RABBIT_SKEWER;
    public static Holder<Item> HONEY_ROASTED_CHICKEN_SKEWER;
    public static Holder<Item> MIXED_GRILL_SKEWER;
    public static Holder<Item> SEASONED_PORK_SKEWER;
    public static Holder<Item> SQUID_TENTACLE_SKEWER;
    public static Holder<Item> GLOW_SQUID_TENTACLE_SKEWER;
    public static Holder<Item> FISH_SKEWER;
    public static Holder<Item> SPIDER_LEG_SKEWER;
    public static Holder<Item> CAVE_SPIDER_LEG_SKEWER;

    // Ingredients
    public static Holder<Item> HONEYED_WHEAT;
    public static Holder<Item> FISH_BONES;
    public static Holder<Item> BOWL_OF_WATER;
    public static Holder<Item> BOWL_OF_FISH_BONES;

    private static final List<Holder<Item>> ALL = new ArrayList<>();
    private static BalmItemRegistrar items;

    /** Every item of the mod, in the order the creative tab lists them. */
    public static List<Holder<Item>> all() {
        return Collections.unmodifiableList(ALL);
    }

    public static void initialize(BalmItemRegistrar registrar) {
        items = registrar;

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
    }

    private static Holder<Item> register(String name, UnaryOperator<Item.Properties> properties) {
        return register(name, Item::new, properties);
    }

    private static Holder<Item> register(String name, Function<Item.Properties, Item> factory, UnaryOperator<Item.Properties> properties) {
        Holder<Item> item = items.register(name, factory, properties).asHolder();
        ALL.add(item);
        return item;
    }

    private static Holder<Item> food(String name, Food food) {
        return register(name, properties -> food.apply(properties, Consumables.defaultFood()));
    }

    private static Holder<Item> food(String name, Food food, int maxStackSize) {
        return register(name, properties -> food.apply(properties, Consumables.defaultFood()).stacksTo(maxStackSize));
    }

    /** Food whose flavour, stored under {@code variantKey}, gives an effect for {@code duration} ticks. */
    private static Holder<Item> flavoured(String name, Food food, String variantKey, int duration) {
        return register(name, properties -> new FlavouredFoodItem(properties, variantKey, duration),
                properties -> food.apply(properties, Consumables.defaultFood()));
    }

    /**
     * Bowl food has no crafting remainder on purpose: recipes that use it (such as the fish soup)
     * keep the bowl in their result, so giving one back in the grid would duplicate bowls.
     */
    private static Holder<Item> bowl(String name, Food food) {
        return register(name, properties -> bowl(properties, food));
    }

    /** A soup or stew, which thaws whoever eats it. */
    private static Holder<Item> hotBowl(String name, Food food) {
        return register(name, HotFoodItem::new, properties -> bowl(properties, food));
    }

    private static Item.Properties bowl(Item.Properties properties, Food food) {
        return food.apply(properties, Consumables.defaultFood())
                .stacksTo(16)
                .usingConvertsTo(Items.BOWL);
    }

    private static Holder<Item> drink(String name, Food food) {
        return register(name, properties -> drink(properties, food));
    }

    private static Item.Properties drink(Item.Properties properties, Food food) {
        return food.alwaysEdible().apply(properties, Consumables.defaultDrink())
                .stacksTo(16)
                .craftRemainder(Items.GLASS_BOTTLE)
                .usingConvertsTo(Items.GLASS_BOTTLE);
    }

    private static Holder<Item> stick(String name, Food food) {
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
