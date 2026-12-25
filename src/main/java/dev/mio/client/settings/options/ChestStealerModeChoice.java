/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum ChestStealerModeChoice implements NamedEntry {
   STEAL("Steal"),
   FILL("Fill"),
   DROP("Drop"),
   REFILL("Refill"),
   REKIT("Rekit");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   ChestStealerModeChoice(String displayName) {
      this.displayName = displayName;
   }
}
