/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public final class MinecraftRunTickEvent extends CancellableEvent {
   private final boolean hasPendingTicks;

   public boolean hasPendingTicks() {
      return this.hasPendingTicks;
   }

   public MinecraftRunTickEvent(boolean hasPendingTicks) {
      this.hasPendingTicks = hasPendingTicks;
   }
}
