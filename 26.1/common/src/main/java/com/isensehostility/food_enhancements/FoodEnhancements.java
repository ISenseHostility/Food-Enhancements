package com.isensehostility.food_enhancements;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.init.RecipeRegistry;
import net.blay09.mods.balm.platform.module.BalmModule;
import net.blay09.mods.balm.world.item.BalmCreativeModeTabRegistrar;
import net.blay09.mods.balm.world.item.BalmItemRegistrar;
import net.blay09.mods.balm.world.item.crafting.BalmRecipeTypeRegistrar;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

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
                .displayItems((parameters, output) -> ItemRegistry.all().forEach(item -> output.accept(item.value()))));
    }
}
