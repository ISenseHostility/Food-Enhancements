package com.isensehostility.food_enhancements.client;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.item.ChorusFoodItem;
import com.isensehostility.food_enhancements.item.FlavouredFoodItem;
import com.isensehostility.food_enhancements.item.HotDrinkItem;
import com.isensehostility.food_enhancements.item.MilkBottleItem;
import com.isensehostility.food_enhancements.item.MysteryPieItem;
import com.mojang.datafixers.util.Pair;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Lists what the mod's food does when eaten under its name, in the style of a potion tooltip:
 * each effect with its level and duration, the chance when it is not certain, what the flavour of
 * jelly and ice cream does, and the likes of the chorus teleport and milk cure.
 */
public final class FoodTooltips {

    private FoodTooltips() {
    }

    public static void addTo(ItemStack stack, List<Component> tooltip) {
        Item item = stack.getItem();
        if (tooltip.isEmpty() || !FoodEnhancements.MOD_ID.equals(BuiltInRegistries.ITEM.getKey(item).getNamespace())) {
            return;
        }

        List<Component> lines = new ArrayList<>();
        FoodProperties food = item.getFoodProperties();
        if (food != null) {
            for (Pair<MobEffectInstance, Float> effect : food.getEffects()) {
                lines.add(effectLine(effect.getFirst(), effect.getSecond()));
            }
        }
        if (item instanceof ChorusFoodItem) {
            lines.add(Component.translatable("tooltip.food_enhancements.teleports").withStyle(ChatFormatting.DARK_PURPLE));
        }
        if (item instanceof MilkBottleItem) {
            lines.add(Component.translatable("tooltip.food_enhancements.clears_effects").withStyle(ChatFormatting.BLUE));
        }
        if (item instanceof FlavouredFoodItem flavoured) {
            flavoured.effect(stack).ifPresent(effect -> lines.add(effectLine(effect, 1.0F)));
            if (flavoured.settlesStomach(stack)) {
                lines.add(Component.translatable("tooltip.food_enhancements.settles_stomach").withStyle(ChatFormatting.BLUE));
            }
        }
        if (item instanceof MysteryPieItem) {
            lines.add(Component.translatable("tooltip.food_enhancements.random_effect").withStyle(ChatFormatting.DARK_PURPLE));
        }
        if (item instanceof HotDrinkItem) {
            lines.add(Component.translatable("tooltip.food_enhancements.thaws").withStyle(ChatFormatting.BLUE));
        }
        tooltip.addAll(1, lines);
    }

    private static Component effectLine(MobEffectInstance instance, float probability) {
        MobEffect effect = instance.getEffect();
        MutableComponent line = Component.translatable(effect.getDescriptionId());
        if (instance.getAmplifier() > 0) {
            line = Component.translatable("potion.withAmplifier", line, Component.translatable("potion.potency." + instance.getAmplifier()));
        }
        if (!instance.endsWithin(20)) {
            line = Component.translatable("potion.withDuration", line, MobEffectUtil.formatDuration(instance, 1.0F));
        }
        if (probability < 1.0F) {
            line = Component.translatable("tooltip.food_enhancements.chance", line, Math.round(probability * 100.0F));
        }
        return line.withStyle(effect.getCategory().getTooltipFormatting());
    }
}
