/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.player;

import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.events.MultiPlayerGameModeUseItemOnEvent;
import dev.mio.client.managers.TaskScheduler;
import dev.mio.client.managers.RotationManager;
import dev.mio.client.utils.network.PacketSender;
import dev.mio.client.utils.world.BlockInteractionUtils;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public class ShulkerPlacementController extends ChestStealerController {
   public ShulkerPlacementController(ChestStealerModule module) {
      super(module);
   }

   public void onUseItemOn(MultiPlayerGameModeUseItemOnEvent event) {
      LocalPlayer player = ClientAccess.mioMinecraft.player;
      InteractionHand hand = event.getHand();
      ItemStack heldStack = player.getItemInHand(hand);
      TagKey shulkerTag = ItemTags.SHULKER_BOXES;
      if (heldStack.is(shulkerTag)) {
         ClientLevel level = ClientAccess.mioMinecraft.level;
         BlockPos clickedPosition = event.getHitResult().getBlockPos();
         Block clickedBlock = level.getBlockState(clickedPosition).getBlock();
         if (BlockInteractionUtils.isInteractiveBlock(clickedBlock)) {
            LocalPlayer sneakingPlayer = ClientAccess.mioMinecraft.player;
            if (!sneakingPlayer.isShiftKeyDown()) {
               return;
            }
         }

         TaskScheduler scheduler = ClientContext.taskScheduler;
         Runnable openPlacedShulker = () -> {
            BlockHitResult placedHit = event.getHitResult();
            BlockPos clickedBlockPosition = placedHit.getBlockPos();
            Direction placementDirection = placedHit.getDirection();
            BlockPos shulkerPosition = clickedBlockPosition.relative(placementDirection);
            Direction fallbackDirection = Direction.UP;
            Direction openDirection = (Direction)BlockInteractionUtils.getStrictDirectionsOrFallback(shulkerPosition, fallbackDirection).getFirst();

            Vec3 hitPosition = shulkerPosition.getCenter().relative(openDirection, 0.5D);
            BlockHitResult openHit = new BlockHitResult(hitPosition, openDirection, shulkerPosition, false);
            InteractionHand openHand = event.getHand();
            PacketSender.sendUseItemOn(openHand, openHit);
            RotationManager rotationManager = ClientContext.rotationManager;

            float[] rotations = RotationManager.getRotationsToBlock(shulkerPosition);
            rotationManager.requestRotation(rotations, 1000);
         };
         scheduler.scheduleRotationTask(openPlacedShulker, 2);
      }
   }
}
