/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.world.InteractionHand;

public final class MultiPlayerGameModeUseItemEvent extends CancellableEvent {
   private final InteractionHand hand;

   public MultiPlayerGameModeUseItemEvent(InteractionHand hand) {
      this.hand = hand;
   }

   public InteractionHand getHand() {
      return this.hand;
   }
}
