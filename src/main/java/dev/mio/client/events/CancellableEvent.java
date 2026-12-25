/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public class CancellableEvent {
   private boolean cancelled;

   public boolean isCancelled() {
      return this.cancelled;
   }

   public void resetCancellation() {
      this.cancelled = false;
   }

   public void cancel() {
      this.cancelled = true;
   }
}
