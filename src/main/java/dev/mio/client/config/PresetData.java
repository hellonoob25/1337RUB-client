/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.config;

import dev.mio.client.utils.FileUtils;

import dev.mio.client.ClientAccess;
import dev.mio.client.settings.NamedEntry;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.nio.file.Path;

public record PresetData(String name, JsonObject contents) implements ClientAccess, NamedEntry {
   @Override
   public String getName() {
      return this.name;
   }

   public void saveToDirectory(Path directory) throws IOException {
      String presetName = this.name;
      Path targetPath = directory.resolve(presetName + ".json");
      Gson gson = ClientAccess.gson;
      JsonObject contents = this.contents();
      String serializedContents = gson.toJson(contents);
      FileUtils.writeUtf8(targetPath, serializedContents);
   }
}
