/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public final class ConnectScreenConnectEvent extends CancellableEvent {
   private final String serverAddress;

   public String getServerAddress() {
      return this.serverAddress;
   }

   public ConnectScreenConnectEvent(String serverAddress) {
      this.serverAddress = serverAddress;
   }
}
