/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings;

import com.google.gson.JsonElement;

public interface JsonConfigurable {
   void fromJson(JsonElement json);

   JsonElement toJson();

   default String getConfigName() {
      return "";
   }
}
