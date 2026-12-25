/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import dev.mio.client.render.text.CharacterRange;
import dev.mio.client.render.text.ContiguousCharacterRange;
import dev.mio.client.render.text.DeltaEncodedCharacterRange;
import dev.mio.client.render.text.ExplicitCharacterRange;
import dev.mio.client.MioClient;

public enum FontLanguage {
   SPECIAL(new ExplicitCharacterRange('∞', '♫', '♪')),
   LATIN(new ContiguousCharacterRange(0, 383)),
   CYRILLIC(new ContiguousCharacterRange(1024, 1327)),
   CHINESE(new DeltaEncodedCharacterRange(19968, MioClient.class.getResourceAsStream("/assets/mio/font/range_cn.bin"))),
   JAPANESE(
      new DeltaEncodedCharacterRange(19968, MioClient.class.getResourceAsStream("/assets/mio/font/range_jp.bin"))
   ),
   JAPANESE_ALPHABET(new ContiguousCharacterRange(12288, 12543));

   private final CharacterRange characterRange;

   FontLanguage(CharacterRange characterRange) {
      this.characterRange = characterRange;
   }

   public CharacterRange getRange() {
      return this.characterRange;
   }

}
