/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.core.Holder;

public final class StatusEffectQueryEvent extends CancellableEvent {
   private final Holder effect;

   public StatusEffectQueryEvent(Holder effect) {
      this.effect = effect;
   }

   public Holder getEffect() {
      return this.effect;
   }
}
