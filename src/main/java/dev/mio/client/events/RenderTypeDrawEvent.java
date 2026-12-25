/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import dev.mio.client.events.EventStage;

import com.mojang.blaze3d.textures.GpuTextureView;

public final class RenderTypeDrawEvent extends CancellableEvent {
   private final EventStage stage;
   private GpuTextureView override;

   public EventStage getStage() {
      return this.stage;
   }

   public void setOverride(GpuTextureView override) {
      this.override = override;
   }

   public RenderTypeDrawEvent(EventStage stage) {
      this.stage = stage;
   }

   public GpuTextureView getOverride() {
      return this.override;
   }
}
