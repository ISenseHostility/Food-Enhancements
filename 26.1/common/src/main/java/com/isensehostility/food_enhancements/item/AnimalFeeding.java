package com.isensehostility.food_enhancements.item;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/**
 * Lets horses eat green apples like red ones. The {@code minecraft:horse_food} item tag has green apples too, but
 * how much a food heals, tames and grows a horse is fixed in code for each vanilla item, so the animal is given
 * a red apple to eat, and what it eats is taken from the player's stack. Other animals only need the item tags.
 */
public final class AnimalFeeding {

    private AnimalFeeding() {
    }

    /**
     * Feeds the animal the player clicks with one of these foods in their hand.
     *
     * @return whether the animal reacted to the food, so nothing else should happen with the click
     */
    public static boolean feed(Player player, InteractionHand hand, Entity entity) {
        ItemStack held = player.getItemInHand(hand);
        Item vanillaFood = vanillaFood(held);
        if (vanillaFood == Items.AIR || player.isSpectator() || !(entity instanceof Animal animal)) {
            return false;
        }
        ItemStack standIn = new ItemStack(vanillaFood, held.getCount());
        if (!animal.isFood(standIn)) {
            return false;
        }

        boolean fed;
        player.setItemInHand(hand, standIn);
        try {
            fed = animal.interact(player, hand, Vec3.ZERO).consumesAction();
        } finally {
            player.setItemInHand(hand, held);
        }
        // The client gets the new count from the server.
        if (fed && !player.level().isClientSide()) {
            held.setCount(standIn.getCount());
        }
        return fed;
    }

    /** The vanilla item that animals should treat the food as, or air if it isn't one of these foods. */
    private static Item vanillaFood(ItemStack food) {
        if (food.is(ItemRegistry.GREEN_APPLE.value())) {
            return Items.APPLE;
        }
        return Items.AIR;
    }
}
