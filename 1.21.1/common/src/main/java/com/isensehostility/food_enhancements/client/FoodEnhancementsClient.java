package com.isensehostility.food_enhancements.client;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.item.FoodVariants;
import net.blay09.mods.balm.api.Balm;
import net.blay09.mods.balm.api.event.client.ItemTooltipEvent;
import net.minecraft.client.renderer.item.ClampedItemPropertyFunction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import static com.isensehostility.food_enhancements.FoodEnhancements.id;

public class FoodEnhancementsClient {

    /** Each loader exposes vanilla's item property registration in its own way. */
    @FunctionalInterface
    public interface ItemPropertyRegistrar {
        void register(Item item, ResourceLocation name, ClampedItemPropertyFunction property);
    }

    public static void initialize() {
        Balm.getEvents().onEvent(ItemTooltipEvent.class,
                event -> FoodTooltips.addTo(event.getItemStack(), event.getPlayer(), event.getToolTip()));
    }

    /**
     * Registers the properties the Caramel Apple, Jelly and Ice Cream models switch textures on. Property
     * values are clamped to 0..1 by the game, so variant {@code n} is reported as {@code n / 10}
     * (plus a little slack against float rounding) and the models check for 0.1, 0.2, ...
     */
    public static void registerItemProperties(ItemPropertyRegistrar registrar) {
        registrar.register(ItemRegistry.CARAMEL_APPLE.get(), id(FoodVariants.APPLE_TYPE),
                (stack, level, entity, seed) -> variantValue(FoodVariants.get(stack, FoodVariants.APPLE_TYPE)));
        registrar.register(ItemRegistry.JELLY.get(), id(FoodVariants.JELLY_TYPE),
                (stack, level, entity, seed) -> variantValue(FoodVariants.get(stack, FoodVariants.JELLY_TYPE)));
        registrar.register(ItemRegistry.ICE_CREAM.get(), id(FoodVariants.ICE_CREAM_TYPE),
                (stack, level, entity, seed) -> variantValue(FoodVariants.get(stack, FoodVariants.ICE_CREAM_TYPE)));
    }

    private static float variantValue(int variant) {
        return variant <= 0 ? 0.0F : variant / 10.0F + 0.005F;
    }
}
