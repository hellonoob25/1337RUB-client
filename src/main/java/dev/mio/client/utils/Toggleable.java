/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils;

public interface Toggleable {
   void enable();

   boolean isToggled();

   void disable();

   default void toggle() {
      if (this.isToggled()) {
         this.disable();
      } else {
         this.enable();
      }
   }

   default void setToggled(boolean toggled) {
      if (this.isToggled() != toggled) {
         this.toggle();
      }
   }
}
