package com.isensehostility.food_enhancements;

import com.isensehostility.food_enhancements.client.FoodTooltips;
import com.isensehostility.food_enhancements.init.Compostables;
import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.item.AnimalFeeding;
import com.isensehostility.food_enhancements.item.BowlFilling;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.item.Milking;
import net.blay09.mods.balm.platform.event.callback.InteractionEventResult;
import net.blay09.mods.balm.platform.event.callback.ItemCallback;
import net.blay09.mods.balm.platform.event.callback.PlayerCallback;
import net.blay09.mods.balm.platform.module.BalmModule;
import net.blay09.mods.balm.world.item.BalmCreativeModeTabRegistrar;
import net.blay09.mods.balm.world.item.BalmItemRegistrar;
import net.blay09.mods.balm.world.item.crafting.BalmRecipeTypeRegistrar;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.BiConsumer;

/**
 * Loader-independent entry point. Each loader hands an instance to Balm, which calls the
 * {@code register...} methods when it is time to register each kind of content.
 */
public class FoodEnhancements implements BalmModule {

    public static final String MOD_ID = "food_enhancements";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public Identifier getId() {
        return id("common");
    }

    @Override
    public void registerItems(BalmItemRegistrar items) {
        ItemRegistry.initialize(items);
    }

    @Override
    public void registerRecipeTypes(BalmRecipeTypeRegistrar recipeTypes) {
        RecipeRegistry.initialize(recipeTypes);
    }

    @Override
    public void registerCreativeModeTabs(BalmCreativeModeTabRegistrar creativeModeTabs) {
        creativeModeTabs.register(MOD_ID, builder -> builder
                .title(Component.translatable("itemGroup." + MOD_ID + "." + MOD_ID))
                .icon(() -> new ItemStack(ItemRegistry.SQUID_TENTACLE.value()))
                // Caramel Apples, Jelly and Ice Cream are listed once per variant, so recipe viewers show every colour.
                .displayItems((parameters, output) -> ItemRegistry.all().forEach(
                        item -> output.acceptAll(FoodVariants.creativeTabStacks(item.value())))));
    }

    @Override
    public void initialize() {
        ItemCallback.Use.EVENT.register((player, level, hand) ->
                BowlFilling.use(player, level, hand) ? InteractionEventResult.SUCCESS : InteractionEventResult.DEFAULT);
        PlayerCallback.InteractWithEntity.Before.EVENT.register((player, level, hand, entity) ->
                AnimalFeeding.feed(player, hand, entity) || Milking.milk(player, hand, entity) ? InteractionEventResult.SUCCESS : InteractionEventResult.DEFAULT);
        // Only ever fired on the client; the handler touches no client-only classes.
        ItemCallback.Tooltip.EVENT.register((stack, lines, flag) -> FoodTooltips.addTo(stack, lines));
    }

    /**
     * Hands each item a composter accepts, with its chance to add a layer, to the loader's
     * composter registry. Call once the items are registered.
     */
    public static void forEachCompostable(BiConsumer<Item, Float> registrar) {
        Compostables.CHANCES.forEach((name, chance) -> registrar.accept(
                BuiltInRegistries.ITEM.getOptional(id(name))
                        .orElseThrow(() -> new IllegalStateException("Compostable item " + id(name) + " is not registered")),
                chance));
    }
}
