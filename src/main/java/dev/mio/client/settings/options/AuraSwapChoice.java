/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum AuraSwapChoice implements NamedEntry {
   NORMAL("Normal"),
   SWAPBACK("SwapBack"),
   SILENT("Silent");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   AuraSwapChoice(String displayName) {
      this.displayName = displayName;
   }
}
