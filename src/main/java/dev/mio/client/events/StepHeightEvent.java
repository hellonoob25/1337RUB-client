/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import dev.mio.client.events.EventStage;

public final class StepHeightEvent {
   private final EventStage stage;
   private float height;
   private boolean modified;

   public EventStage getStage() {
      return this.stage;
   }

   public StepHeightEvent(EventStage stage, float height) {
      this.stage = stage;
      this.height = height;
   }

   public float getHeight() {
      return this.height;
   }

   public boolean isModified() {
      return this.modified;
   }

   public void setHeight(float height) {
      if (this.height != height) {
         this.height = height;
         this.modified = true;
      }
   }
}
