/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public enum EventStage {
   Pre,
   Post;

   public boolean isPre() {
      return this == Pre;
   }

   public boolean isPost() {
      return this == Post;
   }

}
