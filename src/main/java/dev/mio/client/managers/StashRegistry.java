/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.managers;

import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.events.bus.EventBus;
import dev.mio.client.managers.Registry;
import dev.mio.client.modules.misc.StashFinderModule;
import dev.mio.client.modules.misc.StashEntry;
import dev.mio.client.settings.JsonConfigurable;
import dev.mio.client.settings.Setting;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Collection;

public final class StashRegistry extends Registry<StashEntry> implements ClientAccess, JsonConfigurable {
   private static StashFinderModule stashFinderModule;

   public StashRegistry() {
      EventBus eventBus = ClientAccess.eventBus;
      eventBus.subscribe(this);
   }

   static {
      stashFinderModule = ClientContext.getModule(StashFinderModule.class);
   }

   @Override
   public void fromJson(JsonElement element) {
      if (!element.isJsonObject()) {
         return;
      }
      JsonObject object = element.getAsJsonObject();
      if (!object.has("stashes")) {
         return;
      }
      object = element.getAsJsonObject();
      JsonArray stashes = object.getAsJsonArray("stashes");
      Iterator<JsonElement> iterator = stashes.iterator();
      while (iterator.hasNext()) {
         JsonElement stashElement = iterator.next();
         try {
            Collection<StashEntry> stashEntries = this.entries;
            Gson gson = ClientAccess.gson;
            stashEntries.add((StashEntry)gson.fromJson(stashElement, StashEntry.class));
         } catch (Exception ignored) {
         }
      }
   }

   @Override
   public JsonElement toJson() {
      Setting<Boolean> logSetting = stashFinderModule.logSetting;
      Boolean loggingEnabled = logSetting.getValue();
      if (!loggingEnabled) {
         return new JsonObject();
      }

      JsonArray stashes = new JsonArray();
      JsonObject object = new JsonObject();
      Iterator<StashEntry> iterator = ClientContext.stashRegistry.getRegistry().iterator();

      while (iterator.hasNext()) {
         StashEntry stash = iterator.next();
         Gson gson = ClientAccess.gson;
         stashes.add(gson.toJsonTree(stash));
      }

      object.add("stashes", stashes);
      return object;
   }

   @Override
   public String getConfigName() {
      return "stashfinder.json";
   }

}
