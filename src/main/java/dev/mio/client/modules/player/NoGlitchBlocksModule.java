/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.player;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.EventHandler;
import dev.mio.client.events.MultiPlayerGameModeDestroyBlockEvent;
import dev.mio.client.events.MultiPlayerGameModeUseItemOnEvent;
import dev.mio.client.utils.network.PacketSender;
import dev.mio.client.utils.world.BlockInteractionUtils;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.settings.BooleanSetting;
import dev.mio.client.settings.Setting;

import net.minecraft.ChatFormatting;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.BlockHitResult;

public class NoGlitchBlocksModule extends Module {
   private final Setting<Boolean> placeSetting;
   public final Setting<Boolean> breakSetting;

   @EventHandler
   private void onMultiPlayerGameModeUseItemOnEvent(MultiPlayerGameModeUseItemOnEvent event) {
      InteractionHand interactionHand = event.getHand();
      Item heldItem = ClientAccess.mioMinecraft.player.getItemInHand(interactionHand).getItem();
      if ((this.placeSetting.getValue()) && heldItem instanceof BlockItem blockItem) {
         BlockPos clickedPos = event.getHitResult().getBlockPos();
         Direction clickedFace = event.getHitResult().getDirection();
         BlockPos placementPos = clickedPos.relative(clickedFace);
         Block placedBlock = blockItem.getBlock();
         if (BlockInteractionUtils.canPlaceBlock(placementPos, placedBlock, false)) {
            InteractionHand packetHand = event.getHand();
            BlockHitResult packetHit = event.getHitResult();
            PacketSender.sendUseItemOn(packetHand, packetHit);
            LocalPlayer playerForSwing = ClientAccess.mioMinecraft.player;
            InteractionHand swingHand = event.getHand();
            playerForSwing.swing(swingHand);
            event.cancel();
         }
      }
   }

   @EventHandler
   private void onMultiPlayerGameModeDestroyBlockEvent(MultiPlayerGameModeDestroyBlockEvent event) {
      if (this.breakSetting.getValue()) {
         event.cancel();
      }
   }

   public NoGlitchBlocksModule() {
      super("NoGlitchBlocks", "Makes sure there are no ghost blocks as you interact with them. \n"
         + String.valueOf(ChatFormatting.RED) + "Not recommended on 2b2t/Grim servers.", ModuleCategory.PLAYER, new String[0]);
      Boolean defaultPlace = true;
      BooleanSetting placeOption = new BooleanSetting("Place", defaultPlace);
      this.placeSetting = this.add(placeOption);
      Boolean defaultBreak = true;
      BooleanSetting breakOption = new BooleanSetting("Break", defaultBreak);
      this.breakSetting = this.add(breakOption);
   }

}
