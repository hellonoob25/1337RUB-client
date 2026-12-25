/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.world.inventory.Slot;

public final class AbstractContainerMenuMoveItemStackToEvent extends CancellableEvent {
   private final Slot slot;

   public AbstractContainerMenuMoveItemStackToEvent(Slot slot) {
      this.slot = slot;
   }

   public Slot getSlot() {
      return this.slot;
   }
}
