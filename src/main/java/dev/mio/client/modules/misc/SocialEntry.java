/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.misc;

import dev.mio.client.settings.NamedEntry;
import dev.mio.client.settings.options.SocialRole;

public record SocialEntry(
   String name,
   SocialRole role
) implements NamedEntry {

   @Override
   public String getName() {
      return this.name;
   }
}
