package com.isensehostility.food_enhancements.item;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Parrot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Lets animals eat the mod's food that is made of what they like: green apples for horses, fish fillets for
 * cats and ocelots, roasted beetroot for pigs, grated carrot for pigs and rabbits, and roasted pumpkin seeds for
 * chickens and parrots. Minecraft 1.20.1 keeps what animals eat in code instead of in item tags, so the animal
 * is given the vanilla item to eat, and what it eats is taken from the player's stack.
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
        // Seeds tame parrots but don't breed them, so the game doesn't count them as a parrot's food.
        if (!animal.isFood(standIn) && !(animal instanceof Parrot && vanillaFood == Items.PUMPKIN_SEEDS)) {
            return false;
        }

        boolean fed;
        player.setItemInHand(hand, standIn);
        try {
            fed = animal.interact(player, hand).consumesAction();
        } finally {
            player.setItemInHand(hand, held);
        }
        // The client gets the new count from the server.
        if (fed && !player.level().isClientSide) {
            held.setCount(standIn.getCount());
        }
        return fed;
    }

    /** The vanilla item that animals should treat the food as, or air if it isn't one of these foods. */
    private static Item vanillaFood(ItemStack food) {
        if (food.is(ItemRegistry.GREEN_APPLE.get())) {
            return Items.APPLE;
        }
        if (food.is(ItemRegistry.FISH_FILLET.get())) {
            return Items.COD;
        }
        if (food.is(ItemRegistry.ROASTED_BEETROOT.get())) {
            return Items.BEETROOT;
        }
        if (food.is(ItemRegistry.GRATED_CARROT.get())) {
            return Items.CARROT;
        }
        if (food.is(ItemRegistry.ROASTED_PUMPKIN_SEEDS.get())) {
            return Items.PUMPKIN_SEEDS;
        }
        return Items.AIR;
    }
}
