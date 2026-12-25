/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum SpeedMineValue121Choice implements NamedEntry {
   OFF("Off"),
   TICK("Tick"),
   SLOW("Slow");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   SpeedMineValue121Choice(String displayName) {
      this.displayName = displayName;
   }
}
