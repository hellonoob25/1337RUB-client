/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.network;

public interface ImportantPacket {
   boolean mio$isImportant();

   void mio$markImportant();
}
