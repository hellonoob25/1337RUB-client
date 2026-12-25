/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings;

import net.minecraft.network.chat.Component;

public interface NamedEntry {
   String getName();

   default NamedEntry withName(String name) {
      return () -> name;
   }

   default Component getDisplayComponent() {
      return Component.literal(this.getName());
   }
}
