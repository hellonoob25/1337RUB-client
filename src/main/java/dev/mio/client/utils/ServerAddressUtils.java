/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils;

import dev.mio.client.ClientAccess;
import java.net.SocketAddress;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.Connection;

public final class ServerAddressUtils {
   private static final String fallbackServerAddress;

   static {
      fallbackServerAddress = "singleplayer";
   }

   private ServerAddressUtils() {}

   public static String getCurrentServerAddress() {
      String address = null;

      try {
         ClientPacketListener packetListener = ClientAccess.mioMinecraft.getConnection();
         Connection connection = packetListener.getConnection();
         SocketAddress remoteAddress = connection.getRemoteAddress();
         address = remoteAddress.toString();

         int separatorIndex = address.indexOf(':');
         if (separatorIndex > 0) {
            address = address.substring(0, separatorIndex);
         }

         while (address.endsWith(".")) {
            address = address.substring(0, address.length() - 1);
         }
      } catch (Throwable ignoredFailure) {
      }

      return address != null && !address.isEmpty() ? address : fallbackServerAddress;
   }
}
