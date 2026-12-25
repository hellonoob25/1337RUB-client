/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.core.BlockPos;

public class MultiPlayerGameModeDestroyBlockEvent extends CancellableEvent {
   public BlockPos pos;

   public MultiPlayerGameModeDestroyBlockEvent(BlockPos pos) {
      this.pos = pos;
   }

   public BlockPos getPos() {
      return this.pos;
   }
}
