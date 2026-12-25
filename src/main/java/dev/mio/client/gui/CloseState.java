/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui;

public interface CloseState {
   CloseState ALWAYS_OPEN = () -> false;

   boolean isClosed();

   default boolean isOpen() {
      return !this.isClosed();
   }
}
