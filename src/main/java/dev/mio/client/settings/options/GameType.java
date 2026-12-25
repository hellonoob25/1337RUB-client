/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.settings.NamedEntry;

public enum GameType implements NamedEntry {
   TETRIS("Tetris"),
   SNAKE("Snake"),
   MINESWEEPER("Minesweeper");

   private final String name;

   GameType(String name) {
      this.name = name;
   }

   @Override
   public String getName() {
      return this.name;
   }
}
