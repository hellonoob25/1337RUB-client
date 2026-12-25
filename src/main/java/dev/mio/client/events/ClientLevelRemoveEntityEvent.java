/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public final class ClientLevelRemoveEntityEvent extends CancellableEvent {
   private final int id;
   private final boolean entityPresent;

   public boolean isEntityPresent() {
      return this.entityPresent;
   }

   public ClientLevelRemoveEntityEvent(int id, boolean entityPresent) {
      this.id = id;
      this.entityPresent = entityPresent;
   }

   public int getId() {
      return this.id;
   }
}
