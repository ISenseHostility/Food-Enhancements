package com.isensehostility.food_enhancements.client;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.item.ChorusFoodItem;
import com.isensehostility.food_enhancements.item.MilkBottleItem;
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
 * each effect with its level and duration, the chance when it is not certain, and the chorus
 * teleport and milk cure.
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
