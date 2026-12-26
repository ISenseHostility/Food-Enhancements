package com.isensehostility.food_enhancements.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** A hot drink, which thaws whoever drinks it after they've been in powder snow. */
public class HotDrinkItem extends ContainerFoodItem {

    public HotDrinkItem(Properties properties, Item container) {
        super(properties, container, true);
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
