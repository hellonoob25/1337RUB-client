/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui.components;

public enum ComponentFlag {
   PADDING_SHIFT,
   SILENT,
   SILENT_HOVER;

   private final int mask = 1 << this.ordinal();

   public int getMask() {
      return this.mask;
   }
}
