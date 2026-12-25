/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.misc;

import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.settings.BooleanSetting;
import dev.mio.client.settings.Setting;

public class AntiQuitModule extends Module {
   public final Setting<Boolean> disconnectSetting;
   public final Setting<Boolean> gameCloseSetting;

   public AntiQuitModule() {
      super("AntiQuit", "Prevents you from quitting the game/server accidentally.", ModuleCategory.MISC, new String[]{"antidisconnect"});
      this.disconnectSetting = this.add(new BooleanSetting("Disconnect", false));
      this.gameCloseSetting = this.add(new BooleanSetting("GameClose", false));
   }
}
