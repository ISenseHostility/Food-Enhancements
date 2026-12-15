package com.isensehostility.food_enhancements.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

/**
 * Food that leaves its container behind once eaten: soups and salads give back a bowl,
 * drinks a glass bottle and skewers their stick.
 */
public class ContainerFoodItem extends Item {

    private final Item container;
    private final boolean drink;

    public ContainerFoodItem(Properties properties, Item container, boolean drink) {
        super(properties);
        this.container = container;
        this.drink = drink;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack remaining = super.finishUsingItem(stack, level, entity);
        return returnContainer(remaining, entity, container);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return drink ? UseAnim.DRINK : UseAnim.EAT;
    }

    @Override
    public SoundEvent getEatingSound() {
        return drink ? SoundEvents.GENERIC_DRINK : super.getEatingSound();
    }

    /**
     * Hands the empty container back after eating, the way honey bottles do: it replaces the
     * last item of the stack, goes into the inventory, or is dropped if the inventory is full.
     */
    public static ItemStack returnContainer(ItemStack remaining, LivingEntity entity, Item container) {
        if (entity instanceof Player player && player.getAbilities().instabuild) {
            return remaining;
        }

        ItemStack empty = new ItemStack(container);
        if (remaining.isEmpty()) {
            return empty;
        }

        if (entity instanceof Player player && !player.getInventory().add(empty)) {
            player.drop(empty, false);
        }
        return remaining;
    }
}
