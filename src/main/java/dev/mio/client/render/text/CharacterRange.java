/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render.text;

import dev.mio.client.utils.inventory.CharacterConsumer;

import java.util.Collection;

public interface CharacterRange {
   default void addTo(Collection characters) {
      this.forEachCharacter(characters::add);
   }

   void forEachCharacter(CharacterConsumer consumer);
}
