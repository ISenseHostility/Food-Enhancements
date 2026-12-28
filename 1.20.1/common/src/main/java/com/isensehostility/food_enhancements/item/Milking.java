package com.isensehostility.food_enhancements.item;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import com.isensehostility.food_enhancements.tag.ModTags;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;

/**
 * Milks an animal into a glass bottle, the way a bucket does. The animals that give milk are in the
 * {@code food_enhancements:gives_milk} entity tag, so data packs and other mods can add theirs.
 */
public final class Milking {

    private Milking() {
    }

    /**
     * Fills one of the glass bottles the player holds if they click a grown animal that gives milk.
     *
     * @return whether the player filled a bottle, so nothing else should happen with the click
     */
    public static boolean milk(Player player, InteractionHand hand, Entity entity) {
        ItemStack bottles = player.getItemInHand(hand);
        if (!bottles.is(Items.GLASS_BOTTLE) || player.isSpectator() || !entity.getType().is(ModTags.GIVES_MILK)
                || !(entity instanceof LivingEntity animal) || !animal.isAlive() || animal.isBaby()) {
            return false;
        }

        player.playSound(milkingSound(animal), 1.0F, 1.0F);
        player.awardStat(Stats.ITEM_USED.get(Items.GLASS_BOTTLE));
        // The client gets the filled bottle from the server.
        if (!player.level().isClientSide) {
            player.setItemInHand(hand, ItemUtils.createFilledResult(bottles, player, new ItemStack(ItemRegistry.MILK_BOTTLE.get())));
        }
        return true;
    }

    private static SoundEvent milkingSound(LivingEntity animal) {
        if (animal instanceof Goat goat) {
            return goat.isScreamingGoat() ? SoundEvents.GOAT_SCREAMING_MILK : SoundEvents.GOAT_MILK;
        }
        return SoundEvents.COW_MILK;
    }
}
