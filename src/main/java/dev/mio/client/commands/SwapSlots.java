/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.commands;

public record SwapSlots(
   int sourceSlot,
   int targetSlot
) {

   public boolean isInvalid() {
      return this.sourceSlot == -1
         || this.targetSlot == -1;
   }

   public static final SwapSlots INVALID = new SwapSlots(-1, -1);

}
