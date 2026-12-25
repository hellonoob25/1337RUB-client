/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import dev.mio.client.modules.misc.Macro;

public final class MacroTriggerEvent extends CancellableEvent {
   private final Macro macro;

   public MacroTriggerEvent(Macro macro) {
      this.macro = macro;
   }

   public Macro getMacro() {
      return this.macro;
   }
}
