package com.morallenplay.vanillacookbook.event;

import com.morallenplay.vanillacookbook.registry.ItemRegistry;
import com.morallenplay.vanillacookbook.setup.Tags;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class ChocolateEggEvent {

    public static InteractionResult onEggUse(Level world, Player player, BlockPos pos, InteractionHand interactionHand) {
        Block block = world.getBlockState(pos).getBlock();
        ItemStack heldItemStack = player.getItemHeldByArm(interactionHand == InteractionHand.OFF_HAND ? HumanoidArm.LEFT : HumanoidArm.RIGHT);
        if (heldItemStack.is(Tags.EASTER_EGG_ITEMS) && block == Blocks.DRAGON_EGG && !player.isShiftKeyDown() && !world.isClientSide) {
            player.getInventory().add(new ItemStack(ItemRegistry.CHOCOLATE_EGG));
            heldItemStack.shrink(1);
            world.playSound(null, pos, SoundEvents.CHICKEN_EGG, SoundSource.PLAYERS, 1.0F, 0.8F);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}