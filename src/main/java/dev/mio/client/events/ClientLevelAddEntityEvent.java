/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.world.entity.Entity;

public final class ClientLevelAddEntityEvent extends CancellableEvent {
   private final Entity entity;

   public Entity getEntity() {
      return this.entity;
   }

   public ClientLevelAddEntityEvent(Entity entity) {
      this.entity = entity;
   }
}
