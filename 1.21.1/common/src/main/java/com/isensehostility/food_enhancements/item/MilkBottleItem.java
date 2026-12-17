package com.isensehostility.food_enhancements.item;

import net.blay09.mods.balm.api.Balm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * A bottle of milk: food, and like a bucket of milk it clears the drinker's status effects.
 * The effects are cured the way the loader cures them for a milk bucket, so effects that other
 * mods make immune to milk stay.
 */
public class MilkBottleItem extends ContainerFoodItem {

    public MilkBottleItem(Properties properties, Item container) {
        super(properties, container, true);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack remaining = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide) {
            Balm.getHooks().curePotionEffects(entity, new ItemStack(Items.MILK_BUCKET));
        }
        return remaining;
    }
}
