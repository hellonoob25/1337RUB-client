/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import net.minecraft.client.StringSplitter;

public class AtlasStringSplitter extends StringSplitter {

   public AtlasStringSplitter(AtlasTextRenderer renderer) {
      super(
         (codePoint, ignoredStyle) -> renderer.getCharacterWidth(
            Character.toString(codePoint).charAt(0)
         )
      );
   }

}
