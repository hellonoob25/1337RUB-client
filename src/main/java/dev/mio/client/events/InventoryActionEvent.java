/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import dev.mio.client.events.EventStage;

public final class InventoryActionEvent extends CancellableEvent {
   private final EventStage stage;

   public InventoryActionEvent(EventStage stage) {
      this.stage = stage;
   }

   public EventStage getStage() {
      return this.stage;
   }
}
