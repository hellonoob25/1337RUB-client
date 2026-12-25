/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum AntiCheatPlacementsChoice implements NamedEntry {
   VANILLA("Vanilla"),
   PAPER("Paper");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   AntiCheatPlacementsChoice(String displayName) {
      this.displayName = displayName;
   }
}
