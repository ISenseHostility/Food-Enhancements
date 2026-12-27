package com.isensehostility.food_enhancements.item;

import com.isensehostility.food_enhancements.init.ItemRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Fills an empty bowl from a water source or a cauldron, the way a glass bottle is filled. */
public final class BowlFilling {

    /** How far a player reaches when using an item on water, as for a glass bottle. */
    private static final double REACH = 5.0D;

    private BowlFilling() {
    }

    /**
     * Fills one of the bowls the player holds if they look at water, or at a cauldron with water in it.
     *
     * @return whether the player filled a bowl, so nothing else should happen with the click
     */
    public static boolean use(Player player, Level level, InteractionHand hand) {
        ItemStack bowls = player.getItemInHand(hand);
        if (!bowls.is(Items.BOWL) || player.isSpectator()) {
            return false;
        }
        BlockHitResult hit = lookedAt(player, level);
        if (hit.getType() != HitResult.Type.BLOCK) {
            return false;
        }
        BlockPos pos = hit.getBlockPos();
        BlockState state = level.getBlockState(pos);
        boolean cauldron = state.is(Blocks.WATER_CAULDRON);
        if (!level.mayInteract(player, pos) || !cauldron && !state.getFluidState().is(FluidTags.WATER)) {
            return false;
        }

        level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BOTTLE_FILL, SoundSource.NEUTRAL, 1.0F, 1.0F);
        level.gameEvent(player, GameEvent.FLUID_PICKUP, pos);
        player.awardStat(Stats.ITEM_USED.get(Items.BOWL));
        // The client gets the filled bowl from the server.
        if (!level.isClientSide) {
            if (cauldron) {
                player.awardStat(Stats.USE_CAULDRON);
                LayeredCauldronBlock.lowerFillLevel(state, level, pos);
            }
            player.setItemInHand(hand, ItemUtils.createFilledResult(bowls, player, new ItemStack(ItemRegistry.BOWL_OF_WATER.get())));
        }
        return true;
    }

    /** The first block or water source in the player's reach. */
    private static BlockHitResult lookedAt(Player player, Level level) {
        Vec3 eyes = player.getEyePosition();
        Vec3 end = eyes.add(player.getLookAngle().scale(REACH));
        return level.clip(new ClipContext(eyes, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.SOURCE_ONLY, player));
    }
}
