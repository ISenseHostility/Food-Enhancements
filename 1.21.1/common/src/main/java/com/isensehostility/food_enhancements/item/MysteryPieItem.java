package com.isensehostility.food_enhancements.item;

import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;

/** A pie with who knows what in it: gives one effect picked at random, as likely a good one as a bad one. */
public class MysteryPieItem extends Item {

    private record Outcome(Holder<MobEffect> effect, int duration) {
    }

    private static final List<Outcome> GOOD = List.of(
            new Outcome(MobEffects.MOVEMENT_SPEED, 600),
            new Outcome(MobEffects.DIG_SPEED, 600),
            new Outcome(MobEffects.DAMAGE_BOOST, 600),
            new Outcome(MobEffects.REGENERATION, 200),
            new Outcome(MobEffects.ABSORPTION, 1200));

    private static final List<Outcome> BAD = List.of(
            new Outcome(MobEffects.MOVEMENT_SLOWDOWN, 600),
            new Outcome(MobEffects.WEAKNESS, 600),
            new Outcome(MobEffects.CONFUSION, 200),
            new Outcome(MobEffects.POISON, 100),
            new Outcome(MobEffects.BLINDNESS, 100));

    public MysteryPieItem(Properties properties) {
        super(properties);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack remaining = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide) {
            List<Outcome> outcomes = entity.getRandom().nextBoolean() ? GOOD : BAD;
            Outcome outcome = outcomes.get(entity.getRandom().nextInt(outcomes.size()));
            entity.addEffect(new MobEffectInstance(outcome.effect(), outcome.duration()));
        }
        return remaining;
    }
}
