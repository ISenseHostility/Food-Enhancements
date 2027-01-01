package com.isensehostility.food_enhancements.smoke;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.recipe.Flavour;
import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import io.netty.channel.embedded.EmbeddedChannel;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Parrot;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.slf4j.Logger;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/**
 * The checks of tools/smoke_test_server.sh that commands can't do on Minecraft 1.20.1, which has no crafter
 * block: crafting, and what the mod's food and an empty bowl do in a player's hands. They run when the test
 * server has started and log a "SMOKE OK" or "SMOKE FAIL" line each, which the script reads.
 * <p>
 * This is a mod of its own (the "smoke" source set) that only the smoke test's run loads. It isn't in the
 * mod's jars.
 */
public final class SmokeChecks {

    private static final Logger LOGGER = LogUtils.getLogger();

    private final MinecraftServer server;
    private final ServerLevel level;
    /** The block the last bowl was used on, as it was afterwards. */
    private BlockState blockAfterUse;

    private SmokeChecks(MinecraftServer server) {
        this.server = server;
        this.level = server.overworld();
    }

    public static void run(MinecraftServer server) {
        SmokeChecks checks = new SmokeChecks(server);
        checks.crafting();
        checks.everyCraftingRecipe();
        checks.tags();
        checks.player();
        // The script fails if this line is missing, for example because the checks threw an exception.
        LOGGER.info("SMOKE MOD DONE");
    }

    private static void check(boolean passed, String description) {
        LOGGER.info("SMOKE {}: {}", passed ? "OK" : "FAIL", description);
    }

    // Crafting

    private void crafting() {
        ItemStack water = PotionUtils.setPotion(new ItemStack(Items.POTION), Potions.WATER);
        ItemStack healing = PotionUtils.setPotion(new ItemStack(Items.POTION), Potions.HEALING);
        ItemStack wornShears = item("shears");
        wornShears.setDamageValue(wornShears.getMaxDamage() - 1);
        ItemStack unbreakableShears = item("shears");
        unbreakableShears.getOrCreateTag().putBoolean("Unbreakable", true);

        crafts("9 pumpkin_slice, leaves shears{Damage:1}", item("pumpkin"), item("shears"));
        crafts("9 pumpkin_slice", item("pumpkin"), wornShears);
        crafts("9 pumpkin_slice, leaves shears{Damage:0,Unbreakable:1b}", item("pumpkin"), unbreakableShears);
        crafts("4 pumpkin_seeds", item("pumpkin"));
        crafts("7 cake_slice", item("cake"));
        crafts("nothing", food("suspicious_substance"));
        crafts("1 bowl_of_water, leaves glass_bottle", item("bowl"), water);
        crafts("nothing", item("bowl"), healing);
        crafts("2 bacon, leaves shears{Damage:1}", item("porkchop"), item("shears"));
        crafts("1 sushi_roll", item("dried_kelp"), food("fish_fillet"));
        crafts("1 full_breakfast", food("fried_egg"), food("toast"), food("cooked_bacon"));
        crafts("1 smore, leaves stick", food("smoldering_marshmallow"), item("cookie"), item("cocoa_beans"));
        crafts("1 mushroom_omelette", item("egg"), item("egg"), food("cooked_mushroom"));
        crafts("1 mystery_pie", food("illager_flesh"), item("red_mushroom"), item("wheat"));
        crafts("1 pancakes, leaves glass_bottle", item("wheat"), item("wheat"), item("egg"), food("milk_bottle"));
        crafts("1 apple_pie", item("apple"), item("egg"), item("sugar"));
        crafts("1 apple_pie", food("green_apple"), item("egg"), item("sugar"));

        crafts("1 loaded_potato", item("baked_potato"), food("cooked_bacon"));
        crafts("1 fish_and_chips", food("cooked_fish_fillet"), item("baked_potato"));
        crafts("1 french_toast, leaves glass_bottle", item("bread"), item("egg"), food("milk_bottle"));
        crafts("1 carrot_cake", food("grated_carrot"), food("grated_carrot"), item("wheat"), item("egg"), item("sugar"));
        crafts("1 cake, leaves glass_bottle, leaves glass_bottle, leaves glass_bottle", food("milk_bottle"), food("milk_bottle"), food("milk_bottle"),
                item("sugar"), item("egg"), item("sugar"), item("wheat"), item("wheat"), item("wheat"));
        crafts("1 milk_and_honey_bread, leaves glass_bottle, leaves glass_bottle, leaves glass_bottle", food("milk_bottle"), food("milk_bottle"), food("milk_bottle"),
                food("honeyed_wheat"), food("honeyed_wheat"), food("honeyed_wheat"));
        crafts("1 fish_skewer", ItemStack.EMPTY, ItemStack.EMPTY, food("cooked_fish_fillet"), ItemStack.EMPTY,
                food("cooked_fish_fillet"), ItemStack.EMPTY, item("stick"));

        // Jelly, ice cream and caramel apples take their colour from the ingredients, whatever order they are
        // in. The script's data pack adds beetroot to the red flavours and potatoes to the green apples.
        crafts("1 ice_cream{ice_cream_type:3}, leaves glass_bottle", food("milk_bottle"), item("snowball"), item("sugar"), food("golden_berries"));
        crafts("1 ice_cream{ice_cream_type:3}, leaves glass_bottle", food("golden_berries"), item("snowball"), item("sugar"), food("milk_bottle"));
        crafts("1 ice_cream{ice_cream_type:6}, leaves glass_bottle", food("marshmallow"), item("snowball"), item("sugar"), food("milk_bottle"));
        crafts("1 jelly{jelly_type:1}", item("sugar"), food("gelatin"), food("gelatin"), item("beetroot"));
        crafts("1 caramel_apple{apple_type:1}", item("apple"), food("caramel"));
        crafts("1 caramel_apple{apple_type:2}", item("potato"), food("caramel"));

        check(!food("bowl_of_water").isEdible(), "a bowl of water isn't food");
    }

    /** Checks what the ingredients, laid out in rows of three, craft into and leave in the grid. */
    private void crafts(String expected, ItemStack... ingredients) {
        TransientCraftingContainer grid = grid(List.of(ingredients), 3);
        String actual = server.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, grid, level).map(recipe -> {
            StringBuilder text = new StringBuilder(describe(recipe.assemble(grid, level.registryAccess()), true));
            for (ItemStack remainder : recipe.getRemainingItems(grid)) {
                if (!remainder.isEmpty()) {
                    text.append(", leaves ").append(describe(remainder, false));
                }
            }
            return text.toString();
        }).orElse("nothing");

        List<String> names = new ArrayList<>();
        for (ItemStack ingredient : ingredients) {
            if (!ingredient.isEmpty()) {
                names.add(describe(ingredient, false));
            }
        }
        String description = String.join(" + ", names) + " crafts into " + expected;
        check(actual.equals(expected), actual.equals(expected) ? description : description + ", but it was " + actual);
    }

    /** Lays out the ingredients of each of the mod's crafting recipes and checks that they craft into its result. */
    private void everyCraftingRecipe() {
        int recipes = 0;
        List<String> broken = new ArrayList<>();
        for (CraftingRecipe recipe : server.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)) {
            if (!recipe.getId().getNamespace().equals(FoodEnhancements.MOD_ID)) {
                continue;
            }
            recipes++;
            List<ItemStack> stacks = new ArrayList<>();
            for (Ingredient ingredient : recipe.getIngredients()) {
                stacks.add(ingredient.isEmpty() ? ItemStack.EMPTY : ingredient.getItems()[0].copy());
            }
            TransientCraftingContainer grid = grid(stacks, recipe instanceof ShapedRecipe shaped ? shaped.getWidth() : 3);
            // Also catches recipes that share their ingredients with another one, which then wins.
            CraftingRecipe found = server.getRecipeManager().getRecipeFor(RecipeType.CRAFTING, grid, level).orElse(null);
            if (found == null || !found.getId().equals(recipe.getId())
                    || !found.assemble(grid, level.registryAccess()).is(recipe.getResultItem(level.registryAccess()).getItem())) {
                broken.add(recipe.getId() + " (made by " + (found == null ? "nothing" : found.getId()) + ")");
            }
        }
        check(recipes > 0 && broken.isEmpty(), "each of the mod's " + recipes + " crafting recipes works" + (broken.isEmpty() ? "" : ", except " + broken));
    }

    private static TransientCraftingContainer grid(List<ItemStack> stacks, int width) {
        NonNullList<ItemStack> slots = NonNullList.withSize(9, ItemStack.EMPTY);
        for (int i = 0; i < stacks.size(); i++) {
            slots.set(i / width * 3 + i % width, stacks.get(i));
        }
        return new TransientCraftingContainer(null, 3, 3, slots);
    }

    private static String describe(ItemStack stack, boolean count) {
        return (count ? stack.getCount() + " " : "") + BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath() + (stack.hasTag() && !stack.is(Items.POTION) ? stack.getTag() : "");
    }

    // Tags other mods read

    private void tags() {
        tagged(food("golden_berries"), "minecraft:piglin_loved");
        tagged(food("spider_leg"), "diet:proteins");
        tagged(food("apple_cider"), "toughasnails:thirst/8_thirst_drinks");
        tagged(food("hot_cocoa"), "toughasnails:thirst/2_thirst_drinks");
        tagged(food("mulled_cider"), "toughasnails:thirst/8_thirst_drinks");
        tagged(food("mulled_cider"), "toughasnails:hydration/70_hydration_drinks");
        tagged(food("mulled_cider"), "toughasnails:heating_consumed_items");
        tagged(food("hot_cocoa"), "toughasnails:heating_consumed_items");
        tagged(food("fiery_stew"), "toughasnails:heating_consumed_items");
        tagged(food("pumpkin_soup"), "toughasnails:heating_consumed_items");
        tagged(food("fish_stock"), "toughasnails:heating_consumed_items");
        tagged(food("ice_cream"), "toughasnails:cooling_consumed_items");
        tagged(food("cooked_bacon"), "forge:cooked_bacon");
        tagged(food("mulled_cider"), "c:foods");
        tagged(food("hot_cocoa"), "c:foods");
        tagged(food("smore"), "c:foods");
        tagged(food("pancakes"), "c:foods");
        tagged(food("apple_pie"), "c:foods");
        tagged(food("baked_apple"), "c:foods");
        tagged(food("fish_skewer"), "c:foods");
        tagged(food("loaded_potato"), "c:foods");
        tagged(food("fish_and_chips"), "c:foods");
        tagged(food("french_toast"), "c:foods");
        tagged(food("carrot_cake"), "c:foods");
    }

    private void tagged(ItemStack stack, String tag) {
        check(stack.is(TagKey.create(Registries.ITEM, new ResourceLocation(tag))), describe(stack, false) + " is in #" + tag);
    }

    // What a player does with the items

    private void player() {
        // Joins the way vanilla's game tests have a player join: with a connection nobody is at the other end of.
        ServerPlayer player = new ServerPlayer(server, level, new GameProfile(
                UUID.nameUUIDFromBytes("smoke".getBytes(StandardCharsets.UTF_8)), "SmokeTester"));
        Connection connection = new Connection(PacketFlow.SERVERBOUND);
        new EmbeddedChannel(connection);
        server.getPlayerList().placeNewPlayer(connection, player);
        player.setGameMode(GameType.SURVIVAL);

        flavours(player);
        foodsWithTheirOwnEffects(player);
        bowlOnWater(player);
        bowlAtCauldron(player);
        feeding(player);
        milking(player);
        advancements(player);

        server.getPlayerList().remove(player);
    }

    private void flavours(ServerPlayer player) {
        for (Flavour flavour : Flavour.values()) {
            for (boolean jelly : new boolean[]{true, false}) {
                ItemStack stack = food(jelly ? "jelly" : "ice_cream");
                FoodVariants.set(stack, jelly ? FoodVariants.JELLY_TYPE : FoodVariants.ICE_CREAM_TYPE, flavour.variant());
                String name = flavour.name().toLowerCase(Locale.ROOT) + (jelly ? " jelly" : " ice cream");
                int duration = jelly ? 300 : 600;

                player.removeAllEffects();
                if (flavour == Flavour.WHITE) {
                    for (MobEffect effect : List.of(MobEffects.CONFUSION, MobEffects.HUNGER, MobEffects.LUCK)) {
                        player.addEffect(new MobEffectInstance(effect, 1000));
                    }
                    stack.finishUsingItem(level, player);
                    check(!player.hasEffect(MobEffects.CONFUSION) && !player.hasEffect(MobEffects.HUNGER) && player.hasEffect(MobEffects.LUCK),
                            name + " cures nausea and hunger and nothing else");
                    continue;
                }
                stack.finishUsingItem(level, player);
                MobEffect expected = switch (flavour) {
                    case RED -> MobEffects.REGENERATION;
                    case GREEN -> MobEffects.JUMP;
                    case YELLOW -> MobEffects.DIG_SPEED;
                    case ORANGE -> MobEffects.MOVEMENT_SPEED;
                    case PURPLE -> MobEffects.SLOW_FALLING;
                    case BROWN -> MobEffects.HEALTH_BOOST;
                    case FIERY -> MobEffects.FIRE_RESISTANCE;
                    case WHITE -> throw new IllegalStateException();
                };
                int ticks = flavour == Flavour.RED ? duration / 3 : duration;
                MobEffectInstance effect = player.getEffect(expected);
                check(player.getActiveEffects().size() == 1 && effect != null && effect.getDuration() == ticks && effect.getAmplifier() == 0,
                        name + " gives " + expected.getDescriptionId() + " for " + ticks + " ticks");
            }
        }
        player.removeAllEffects();
        food("jelly").finishUsingItem(level, player);
        check(player.getActiveEffects().isEmpty(), "jelly without a colour gives no effect");
    }

    private void foodsWithTheirOwnEffects(ServerPlayer player) {
        player.setTicksFrozen(player.getTicksRequiredToFreeze());
        ItemStack left = food("hot_cocoa").finishUsingItem(level, player);
        check(player.getTicksFrozen() == 0, "hot cocoa thaws whoever drinks it");
        check(left.is(Items.GLASS_BOTTLE), "hot cocoa leaves a glass bottle");

        player.removeAllEffects();
        player.setTicksFrozen(player.getTicksRequiredToFreeze());
        left = food("mulled_cider").finishUsingItem(level, player);
        MobEffectInstance speed = player.getEffect(MobEffects.MOVEMENT_SPEED);
        check(player.getTicksFrozen() == 0, "mulled cider thaws whoever drinks it");
        check(player.getActiveEffects().size() == 1 && speed != null && speed.getDuration() == 400 && speed.getAmplifier() == 0,
                "mulled cider gives speed for 400 ticks");
        check(left.is(Items.GLASS_BOTTLE), "mulled cider leaves a glass bottle");

        for (String soup : List.of("pumpkin_soup", "fish_soup", "spider_soup", "bat_soup", "fiery_stew", "fungi_stew", "fish_stock")) {
            player.setTicksFrozen(player.getTicksRequiredToFreeze());
            left = food(soup).finishUsingItem(level, player);
            check(player.getTicksFrozen() == 0, soup + " thaws whoever eats it");
            check(left.is(Items.BOWL), soup + " leaves a bowl");
        }
        check(food("pumpkin_soup").getUseAnimation() == UseAnim.EAT && food("hot_cocoa").getUseAnimation() == UseAnim.DRINK,
                "soup is eaten and hot cocoa is drunk");
        player.setTicksFrozen(player.getTicksRequiredToFreeze());
        food("apple_cider").finishUsingItem(level, player);
        check(player.getTicksFrozen() > 0, "apple cider doesn't thaw whoever drinks it");
        player.setTicksFrozen(0);

        Set<MobEffectCategory> kinds = EnumSet.noneOf(MobEffectCategory.class);
        boolean always = true;
        for (int i = 0; i < 200; i++) {
            player.removeAllEffects();
            food("mystery_pie").finishUsingItem(level, player);
            always &= player.getActiveEffects().size() == 1;
            player.getActiveEffects().forEach(effect -> kinds.add(effect.getEffect().getCategory()));
        }
        check(always && kinds.equals(EnumSet.of(MobEffectCategory.BENEFICIAL, MobEffectCategory.HARMFUL)),
                "mystery pie gives one effect, sometimes a good one and sometimes a bad one");
    }

    private void bowlOnWater(ServerPlayer player) {
        BlockPos pos = new BlockPos(100, 0, 100);
        BlockState source = Blocks.WATER.defaultBlockState();

        InteractionResult filled = useBowls(player, pos, source, 90.0F, 3);
        check(player.getMainHandItem().is(Items.BOWL) && player.getMainHandItem().getCount() == 2
                && player.getInventory().countItem(ItemRegistry.BOWL_OF_WATER.get()) == 1, "an empty bowl used on water fills");
        // A client only tells the server about a click that did something.
        check(filled.consumesAction(), "filling a bowl counts as a use of the item");
        useBowls(player, pos, source, 90.0F, 1);
        check(player.getMainHandItem().is(ItemRegistry.BOWL_OF_WATER.get()), "the last bowl fills in the player's hand");
        useBowls(player, pos, source, -90.0F, 1);
        check(player.getMainHandItem().is(Items.BOWL), "a bowl used away from water stays empty");
        useBowls(player, pos, source.setValue(LiquidBlock.LEVEL, 1), 90.0F, 1);
        check(player.getMainHandItem().is(Items.BOWL), "a bowl used on flowing water stays empty");
        useBowls(player, pos, Blocks.LAVA.defaultBlockState(), 90.0F, 1);
        check(player.getMainHandItem().is(Items.BOWL), "a bowl used on lava stays empty");
    }

    private InteractionResult useBowls(ServerPlayer player, BlockPos pos, BlockState fluid, float pitch, int bowls) {
        level.setBlockAndUpdate(pos.below(), Blocks.STONE.defaultBlockState());
        level.setBlockAndUpdate(pos, fluid);
        player.moveTo(pos.getX() + 0.5D, pos.getY() + 1.0D, pos.getZ() + 0.5D, 0.0F, pitch);
        player.getInventory().clearContent();
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.BOWL, bowls));
        InteractionResult result = player.gameMode.useItem(player, level, player.getMainHandItem(), InteractionHand.MAIN_HAND);
        blockAfterUse = level.getBlockState(pos);
        level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
        return result;
    }

    private void bowlAtCauldron(ServerPlayer player) {
        BlockPos pos = new BlockPos(100, 0, 100);
        BlockState full = Blocks.WATER_CAULDRON.defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, 3);

        useBowls(player, pos, full, 90.0F, 1);
        check(player.getMainHandItem().is(ItemRegistry.BOWL_OF_WATER.get()) && blockAfterUse.is(Blocks.WATER_CAULDRON)
                && blockAfterUse.getValue(LayeredCauldronBlock.LEVEL) == 2, "a bowl fills from a cauldron, which loses a third of its water");
        useBowls(player, pos, full.setValue(LayeredCauldronBlock.LEVEL, 1), 90.0F, 1);
        check(player.getMainHandItem().is(ItemRegistry.BOWL_OF_WATER.get()) && blockAfterUse.is(Blocks.CAULDRON),
                "a bowl takes the last water out of a cauldron");
        for (BlockState other : List.of(Blocks.CAULDRON.defaultBlockState(), Blocks.LAVA_CAULDRON.defaultBlockState(),
                Blocks.POWDER_SNOW_CAULDRON.defaultBlockState())) {
            useBowls(player, pos, other, 90.0F, 1);
            check(player.getMainHandItem().is(Items.BOWL) && blockAfterUse == other, "a bowl stays empty at " + other);
        }
    }

    // Feeding animals

    private void feeding(ServerPlayer player) {
        Horse horse = animal(EntityType.HORSE);
        horse.setTamed(true);
        horse.setHealth(1.0F);
        feeds(player, horse, "green_apple", true, "a hurt horse eats a green apple");
        check(horse.getHealth() == 4.0F, "a green apple heals a horse as much as an apple");
        check(player.getVehicle() == null, "feeding a horse doesn't mount it");
        horse.discard();

        Horse wild = animal(EntityType.HORSE);
        feeds(player, wild, "green_apple", true, "a wild horse eats a green apple");
        check(wild.getTemper() == 3, "a green apple calms a wild horse as much as an apple");
        wild.discard();

        Pig pig = animal(EntityType.PIG);
        feeds(player, pig, "green_apple", false, "a pig doesn't eat a green apple");
        feeds(player, pig, "roasted_beetroot", true, "a pig eats roasted beetroot");
        check(pig.isInLove(), "roasted beetroot breeds pigs");
        feeds(player, pig, "roasted_beetroot", false, "a pig in love eats no more roasted beetroot");
        pig.discard();

        Cat cat = animal(EntityType.CAT);
        for (int i = 0; i < 100 && !cat.isTame(); i++) {
            click(player, cat, food("fish_fillet"));
        }
        check(cat.isTame(), "fish fillets tame a cat");
        cat.discard();

        for (EntityType<? extends Animal> type : List.of(EntityType.PIG, EntityType.RABBIT, EntityType.CHICKEN)) {
            Animal animal = animal(type);
            String name = BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
            String food = type == EntityType.CHICKEN ? "roasted_pumpkin_seeds" : "grated_carrot";
            feeds(player, animal, food, true, "a " + name + " eats " + food);
            check(animal.isInLove(), food + " breeds a " + name);
            feeds(player, animal, food, false, "a " + name + " in love eats no more " + food);
            animal.discard();
        }

        Parrot parrot = animal(EntityType.PARROT);
        feeds(player, parrot, "grated_carrot", false, "a parrot doesn't eat grated carrot");
        feeds(player, parrot, "roasted_pumpkin_seeds", true, "a parrot eats roasted pumpkin seeds");
        for (int i = 0; i < 200 && !parrot.isTame(); i++) {
            click(player, parrot, food("roasted_pumpkin_seeds"));
        }
        check(parrot.isTame(), "roasted pumpkin seeds tame a parrot");
        feeds(player, parrot, "roasted_pumpkin_seeds", false, "a tame parrot eats no roasted pumpkin seeds");
        parrot.discard();
    }

    // Milking animals

    private void milking(ServerPlayer player) {
        for (EntityType<? extends Mob> type : List.of(EntityType.COW, EntityType.MOOSHROOM, EntityType.GOAT)) {
            Mob animal = animal(type);
            String name = BuiltInRegistries.ENTITY_TYPE.getKey(type).getPath();
            click(player, animal, item("glass_bottle", 3));
            check(player.getMainHandItem().is(Items.GLASS_BOTTLE) && player.getMainHandItem().getCount() == 2
                    && player.getInventory().countItem(ItemRegistry.MILK_BOTTLE.get()) == 1, "a glass bottle used on a " + name + " fills with milk");
            click(player, animal, item("glass_bottle"));
            check(player.getMainHandItem().is(ItemRegistry.MILK_BOTTLE.get()), "the last bottle fills with " + name + " milk in the player's hand");
            click(player, animal, item("bucket"));
            check(player.getMainHandItem().is(Items.MILK_BUCKET), "a bucket still milks a " + name);
            animal.setBaby(true);
            click(player, animal, item("glass_bottle"));
            check(player.getMainHandItem().is(Items.GLASS_BOTTLE), "a baby " + name + " gives no milk");
            animal.discard();
        }
        Pig pig = animal(EntityType.PIG);
        click(player, pig, item("glass_bottle"));
        check(player.getMainHandItem().is(Items.GLASS_BOTTLE), "a pig gives no milk");
        pig.discard();
    }

    private <T extends Mob> T animal(EntityType<T> type) {
        T animal = type.create(level);
        animal.moveTo(100.5D, 1.0D, 100.5D);
        level.addFreshEntity(animal);
        return animal;
    }

    private void feeds(ServerPlayer player, Mob animal, String food, boolean eats, String description) {
        ItemStack stack = new ItemStack(food(food).getItem(), 3);
        click(player, animal, stack);
        ItemStack left = player.getMainHandItem();
        check(left.is(stack.getItem()) && left.getCount() == (eats ? 2 : 3), description);
    }

    /** Clicks the animal the way the game does when a client says the player did. */
    private void click(ServerPlayer player, Mob animal, ItemStack stack) {
        player.moveTo(100.5D, 1.0D, 100.5D);
        player.getInventory().clearContent();
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        player.connection.handleInteract(ServerboundInteractPacket.createInteractionPacket(animal, false, InteractionHand.MAIN_HAND));
    }

    /** Eats everything the mod adds, in every variant, which has to complete the mod's whole advancement tab. */
    private void advancements(ServerPlayer player) {
        for (Item item : BuiltInRegistries.ITEM) {
            if (BuiltInRegistries.ITEM.getKey(item).getNamespace().equals(FoodEnhancements.MOD_ID) && item.isEdible()) {
                for (ItemStack stack : FoodVariants.creativeTabStacks(item)) {
                    stack.finishUsingItem(level, player);
                }
            }
        }
        int count = 0;
        List<String> missing = new ArrayList<>();
        for (Advancement advancement : server.getAdvancements().getAllAdvancements()) {
            ResourceLocation id = advancement.getId();
            if (id.getNamespace().equals(FoodEnhancements.MOD_ID) && !id.getPath().startsWith("recipes/")) {
                count++;
                if (!player.getAdvancements().getOrStartProgress(advancement).isDone()) {
                    missing.add(id.getPath());
                }
            }
        }
        check(count >= 10 && missing.isEmpty(), "eating everything completes all " + count + " advancements" + (missing.isEmpty() ? "" : ", except " + missing));
    }

    private static ItemStack food(String name) {
        return stack(FoodEnhancements.id(name));
    }

    private static ItemStack item(String name) {
        return stack(new ResourceLocation(name));
    }

    private static ItemStack item(String name, int count) {
        return item(name).copyWithCount(count);
    }

    private static ItemStack stack(ResourceLocation id) {
        return new ItemStack(BuiltInRegistries.ITEM.getOptional(id).orElseThrow(() -> new IllegalArgumentException("No item " + id)));
    }
}
