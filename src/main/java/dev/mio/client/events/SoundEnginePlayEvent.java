/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.client.resources.sounds.SoundInstance;

public final class SoundEnginePlayEvent extends CancellableEvent {
   private final SoundInstance soundInstance;

   public SoundInstance getSoundInstance() {
      return this.soundInstance;
   }

   public SoundEnginePlayEvent(SoundInstance soundInstance) {
      this.soundInstance = soundInstance;
   }
}
