/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum AuraWeaponChoice implements NamedEntry {
   NONE("None"),
   REQUIRE("Require"),
   SWAP("Swap");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   AuraWeaponChoice(String displayName) {
      this.displayName = displayName;
   }
}
