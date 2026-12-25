/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.SoundEnginePlayEvent;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundEngine.class)
public class SoundEngineMixin {

   @Inject(method = "play", at = @At("HEAD"), cancellable = true)
   private void postSoundPlayEvent(
      SoundInstance sound, CallbackInfoReturnable<PlayResult> callback
   ) {
      SoundEnginePlayEvent event = new SoundEnginePlayEvent(sound);
      ClientAccess.eventBus
         .post(event);
      if (event.isCancelled()) {
         callback.setReturnValue(PlayResult.NOT_STARTED);
      }
   }
}
