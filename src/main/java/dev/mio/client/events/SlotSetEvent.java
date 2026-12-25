/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.world.item.ItemStack;

public final class SlotSetEvent extends CancellableEvent {
   private final ItemStack itemStack;

   public SlotSetEvent(ItemStack itemStack) {
      this.itemStack = itemStack;
   }

   public ItemStack getItemStack() {
      return this.itemStack;
   }
}
