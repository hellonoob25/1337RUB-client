/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.commands;

import dev.mio.client.ClientAccess;
import dev.mio.client.utils.inventory.InventoryUtils;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Item;

public class OffhandSwapStrategy implements ActionSwapStrategy {

   @Override
   public SwapSlots findSlots(Item[] items) {

      return new SwapSlots(InventoryUtils.toMenuSlot(InventoryUtils.findInventorySlot(items)), 40);
   }

   @Override
   public void apply(SwapSlots slots) {
      MultiPlayerGameMode gameMode = ClientAccess.mioMinecraft.gameMode;
      int containerId = ClientAccess.mioMinecraft.player.containerMenu.containerId;
      gameMode.handleInventoryMouseClick(containerId, slots.sourceSlot(), 40, ClickType.SWAP, ClientAccess.mioMinecraft.player);
   }

   @Override
   public void undo(SwapSlots slots) {
      MultiPlayerGameMode gameMode = ClientAccess.mioMinecraft.gameMode;
      int containerId = ClientAccess.mioMinecraft.player.containerMenu.containerId;
      gameMode.handleInventoryMouseClick(containerId, slots.sourceSlot(), 40, ClickType.SWAP, ClientAccess.mioMinecraft.player);
   }

}
