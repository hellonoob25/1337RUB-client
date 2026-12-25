/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.entity;

import dev.mio.client.modules.client.AntiCheatModule;
import dev.mio.client.settings.Setting;

public enum SwingAction {
   INTERACT,
   MINING,
   HIT;

   public boolean isEnabled(AntiCheatModule antiCheat) {
      Setting<Boolean> swingSetting = antiCheat.swingSetting;
      Boolean swingEnabled = swingSetting.getValue();
      if (!swingEnabled) {
         return false;
      } else if (this == MINING) {
         Setting<Boolean> miningSetting = antiCheat.miningSwingSetting;
         Boolean miningEnabled = miningSetting.getValue();
         return miningEnabled;
      } else if (this == HIT) {
         Setting<Boolean> hitSetting = antiCheat.hitSetting;
         Boolean hitEnabled = hitSetting.getValue();
         return hitEnabled;
      } else {
         Setting<Boolean> placeSetting = antiCheat.placeSetting;
         Boolean placeEnabled = placeSetting.getValue();
         return placeEnabled && this == INTERACT;
      }
   }
}
