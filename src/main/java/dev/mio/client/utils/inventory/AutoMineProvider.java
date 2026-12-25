/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.inventory;

public interface AutoMineProvider {
   void collectCandidates(AutoMineCandidates candidates);

   boolean isEnabled();
}
