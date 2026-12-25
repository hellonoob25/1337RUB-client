/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum FontsStyleChoice implements NamedEntry {
   PLAIN("Plain"),
   BOLD("Bold"),
   ITALIC("Italic"),
   BOLDITALIC("BoldItalic");

   private final String displayName;

   @Override
   public String getName() {
      return this.displayName;
   }

   FontsStyleChoice(String displayName) {
      this.displayName = displayName;
   }
}
