/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum AuraTypeChoice implements NamedEntry {
   BOX("Box"),
   CIRCLE("Circle");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   AuraTypeChoice(String displayName) {
      this.displayName = displayName;
   }
}
