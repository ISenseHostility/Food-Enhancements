package com.isensehostility.food_enhancements;

import com.isensehostility.food_enhancements.client.FoodTooltips;
import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.init.RecipeRegistry;
import com.isensehostility.food_enhancements.item.AnimalFeeding;
import com.isensehostility.food_enhancements.item.BowlFilling;
import com.isensehostility.food_enhancements.item.FoodVariants;
import com.isensehostility.food_enhancements.item.Milking;
import net.blay09.mods.balm.core.BalmRegistrar;
import net.blay09.mods.balm.platform.event.callback.InteractionEventResult;
import net.blay09.mods.balm.platform.event.callback.ItemCallback;
import net.blay09.mods.balm.platform.event.callback.PlayerCallback;
import net.blay09.mods.balm.platform.module.BalmModule;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

/**
 * Loader-independent entry point. Each loader hands an instance to Balm, which calls the
 * {@code register...} methods when it is time to register each kind of content.
 * <p>
 * Everything is registered through Balm's plain registrar: Balm's item and creative tab registrars
 * ask Forge for the new entry's holder before Forge has registered it, which crashes on Forge for
 * Minecraft 26.3 and 26.4. Its plain registrar doesn't, and works the same on every loader.
 */
public class FoodEnhancements implements BalmModule {

    public static final String MOD_ID = "food_enhancements";

    private final Supplier<CreativeModeTab.Builder> tabBuilder;

    /** @param tabBuilder makes a creative tab builder the way the loader wants one made */
    public FoodEnhancements(Supplier<CreativeModeTab.Builder> tabBuilder) {
        this.tabBuilder = tabBuilder;
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public Identifier getId() {
        return id("common");
    }

    @Override
    public void registerAdditional(BalmRegistrar registrar) {
        ItemRegistry.initialize(registrar);
        RecipeRegistry.initialize(registrar);
        registrar.scoped(Registries.CREATIVE_MODE_TAB, MOD_ID).register(MOD_ID, id -> tabBuilder.get()
                .title(Component.translatable("itemGroup." + MOD_ID + "." + MOD_ID))
                .icon(() -> new ItemStack(ItemRegistry.SQUID_TENTACLE.get()))
                // Caramel Apples, Jelly and Ice Cream are listed once per variant, so recipe viewers show every colour.
                .displayItems((parameters, output) -> ItemRegistry.all().forEach(
                        item -> output.acceptAll(FoodVariants.creativeTabStacks(item.get()))))
                .build());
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
}
