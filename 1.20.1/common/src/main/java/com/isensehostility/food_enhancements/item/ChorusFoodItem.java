package com.isensehostility.food_enhancements.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ChorusFruitItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

/**
 * Chorus-based food that teleports you like a chorus fruit. Extending the vanilla item keeps the
 * teleport (and each loader's chorus teleport event) exactly as the game does it, and eats the
 * item only once.
 */
public class ChorusFoodItem extends ChorusFruitItem {

    @Nullable
    private final Item container;

    public ChorusFoodItem(Properties properties, @Nullable Item container) {
        super(properties);
        this.container = container;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack remaining = super.finishUsingItem(stack, level, entity);
        return container != null ? ContainerFoodItem.returnContainer(remaining, entity, container) : remaining;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return container != null ? UseAnim.DRINK : UseAnim.EAT;
    }

    @Override
    public SoundEvent getEatingSound() {
        return container != null ? SoundEvents.GENERIC_DRINK : super.getEatingSound();
    }
}
