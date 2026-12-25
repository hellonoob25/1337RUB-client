/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import dev.mio.client.events.EventStage;

import net.minecraft.world.entity.Entity;

public final class PlayerAttackEvent extends CancellableEvent {
   private final EventStage stage;
   private final Entity target;

   public PlayerAttackEvent(EventStage stage, Entity target) {
      this.stage = stage;
      this.target = target;
   }

   public Entity getTarget() {
      return this.target;
   }

   public EventStage getStage() {
      return this.stage;
   }
}
