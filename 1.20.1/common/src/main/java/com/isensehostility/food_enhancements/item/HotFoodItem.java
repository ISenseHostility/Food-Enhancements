package com.isensehostility.food_enhancements.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Hot soups, stews and drinks, which thaw whoever has one after they've been in powder snow. */
public class HotFoodItem extends ContainerFoodItem {

    public HotFoodItem(Properties properties, Item container, boolean drink) {
        super(properties, container, drink);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack remaining = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide) {
            entity.setTicksFrozen(0);
        }
        return remaining;
    }
}
