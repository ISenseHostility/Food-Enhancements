package com.isensehostility.food_enhancements.item;

import com.isensehostility.food_enhancements.recipe.Flavour;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Optional;

/**
 * Jelly and Ice Cream: food that gives an effect depending on its flavour, for as long as the food says.
 * The flavour is read from the stack when it is eaten, so what players already own works too. A stack
 * without a flavour gives nothing.
 */
public class FlavouredFoodItem extends Item {

    private final String variantKey;
    private final int duration;

    /**
     * @param variantKey where the stack stores its flavour, one of the keys in {@link FoodVariants}
     * @param duration how long the effect lasts, in ticks
     */
    public FlavouredFoodItem(Properties properties, String variantKey, int duration) {
        super(properties);
        this.variantKey = variantKey;
        this.duration = duration;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        // Read before eating, which can use the stack up.
        Optional<MobEffectInstance> effect = effect(stack);
        boolean settlesStomach = settlesStomach(stack);

        ItemStack remaining = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide) {
            effect.ifPresent(entity::addEffect);
            if (settlesStomach) {
                entity.removeEffect(MobEffects.CONFUSION);
                entity.removeEffect(MobEffects.HUNGER);
            }
        }
        return remaining;
    }

    /** The effect that eating the stack gives, if its flavour gives one. */
    public Optional<MobEffectInstance> effect(ItemStack stack) {
        return flavour(stack).map(flavour -> switch (flavour) {
            // Heals a lot for its length, so it lasts a third as long as the others.
            case RED -> effect(MobEffects.REGENERATION, duration / 3);
            case GREEN -> effect(MobEffects.JUMP, duration);
            case YELLOW -> effect(MobEffects.DIG_SPEED, duration);
            case ORANGE -> effect(MobEffects.MOVEMENT_SPEED, duration);
            case PURPLE -> effect(MobEffects.SLOW_FALLING, duration);
            case WHITE -> null;
            case BROWN -> effect(MobEffects.HEALTH_BOOST, duration);
            case FIERY -> effect(MobEffects.FIRE_RESISTANCE, duration);
        });
    }

    /** Whether eating the stack cures Nausea and Hunger, which the white flavour does instead of giving an effect. */
    public boolean settlesStomach(ItemStack stack) {
        return flavour(stack).filter(flavour -> flavour == Flavour.WHITE).isPresent();
    }

    private Optional<Flavour> flavour(ItemStack stack) {
        return Flavour.byVariant(FoodVariants.get(stack, variantKey));
    }

    private static MobEffectInstance effect(Holder<MobEffect> effect, int duration) {
        return new MobEffectInstance(effect, duration);
    }
}
