/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.misc;

import dev.mio.client.modules.Keybind;
import dev.mio.client.settings.options.MacroType;

public class HoldMacro extends Macro {
   private boolean pressed;

   public HoldMacro(String name, Keybind keybind) {
      super(name, MacroType.HOLD, keybind);
   }

   @Override
   public void run() {
   }

   public void updatePressed(boolean pressed) {
      if (this.pressed == pressed) {
         return;
      }
      this.pressed = pressed;
      if (this.commands.isEmpty()) {
         return;
      }
      if (this.pressed) {
         String command = (String)this.commands.getFirst();
         Macro.executeCommands(command);
      } else {
         String command = (String)this.commands.getLast();
         Macro.executeCommands(command);
      }
   }

}
