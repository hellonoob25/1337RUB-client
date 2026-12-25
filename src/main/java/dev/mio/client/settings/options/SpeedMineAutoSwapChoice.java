/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum SpeedMineAutoSwapChoice implements NamedEntry {
   NONE("None"),
   NORMAL("Normal"),
   SILENT("Silent");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   SpeedMineAutoSwapChoice(String displayName) {
      this.displayName = displayName;
   }
}
