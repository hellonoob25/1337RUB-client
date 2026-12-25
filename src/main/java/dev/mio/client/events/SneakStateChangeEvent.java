/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public final class SneakStateChangeEvent extends CancellableEvent {
   private final boolean sneaking;

   public boolean isSneaking() {
      return this.sneaking;
   }

   public SneakStateChangeEvent(boolean sneaking) {
      this.sneaking = sneaking;
   }
}
