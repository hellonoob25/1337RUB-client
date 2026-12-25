/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.integrations;

public interface ProtocolVersionAccess {
   boolean olderEq_1_20_6();

   boolean olderEq_1_21_4();

   boolean olderEq_1_21_5();
}
