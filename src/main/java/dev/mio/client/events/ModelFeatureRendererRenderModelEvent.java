/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import dev.mio.client.events.EventStage;

import net.minecraft.client.model.EntityModel;

public final class ModelFeatureRendererRenderModelEvent extends CancellableEvent {
   private EntityModel model;
   private EventStage stage;

   public EventStage getStage() {
      return this.stage;
   }

   public EntityModel getModel() {
      return this.model;
   }

   public ModelFeatureRendererRenderModelEvent(EntityModel model, EventStage stage) {
      this.model = model;
      this.stage = stage;
   }

   public void setStage(EventStage stage) {
      this.stage = stage;
   }

   public void setModel(EntityModel model) {
      this.model = model;
   }
}
