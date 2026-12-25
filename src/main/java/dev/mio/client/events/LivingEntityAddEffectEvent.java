/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.world.effect.MobEffectInstance;

public final class LivingEntityAddEffectEvent extends CancellableEvent {
   private final MobEffectInstance effect;

   public LivingEntityAddEffectEvent(MobEffectInstance effect) {
      this.effect = effect;
   }

   public MobEffectInstance getEffect() {
      return this.effect;
   }
}
