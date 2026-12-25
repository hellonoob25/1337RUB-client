/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings;

import dev.mio.client.settings.Setting;

public enum SettingLabelCondition {
   MIN {
      @Override
      public boolean matches(Setting<?> setting) {
         Object value = setting.getValue();
         return value.equals(setting.getMinimumValue());
      }
   },
   MAX {
      @Override
      public boolean matches(Setting<?> setting) {
         Object value = setting.getValue();
         return value.equals(setting.getMaximumValue());
      }
   };

   public boolean matches(Setting<?> setting) {
      return false;
   }
}
