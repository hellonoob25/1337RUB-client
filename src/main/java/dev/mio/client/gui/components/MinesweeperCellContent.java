/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui.components;

public enum MinesweeperCellContent {
   BOMB,
   NUMBER_0,
   NUMBER_1,
   NUMBER_2,
   NUMBER_3,
   NUMBER_4,
   NUMBER_5,
   NUMBER_6,
   NUMBER_7,
   NUMBER_8;

   public static MinesweeperCellContent fromAdjacentMines(int adjacentMines) {
      return values()[adjacentMines + 1];
   }

}
