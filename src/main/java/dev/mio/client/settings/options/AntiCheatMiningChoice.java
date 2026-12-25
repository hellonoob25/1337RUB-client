/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum AntiCheatMiningChoice implements NamedEntry {
   VANILLA("Vanilla"),
   GRIM("Grim"),
   GRIM_STRICT("GrimStrict");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   AntiCheatMiningChoice(String displayName) {
      this.displayName = displayName;
   }
}
