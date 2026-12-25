/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum AutoCrystalInstantChoice implements NamedEntry {
   ALWAYS("Always"),
   STRICT("Strict"),
   NONE("None");

   private final String displayName;

   public boolean isEnabled() {
      return this != NONE;
   }

   @Override
   public String getName() {
      return this.displayName;
   }

   AutoCrystalInstantChoice(String displayName) {
      this.displayName = displayName;
   }
}
