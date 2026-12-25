/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.commands;

import com.mojang.brigadier.exceptions.CommandSyntaxException;

import com.mojang.brigadier.StringReader;

public final class CommandStringReader {

   private CommandStringReader() {
   }

   public static String readString(StringReader reader) throws CommandSyntaxException {

      if (!reader.canRead()) {
         return "";
      }

      char firstCharacter = reader.peek();
      if (StringReader.isQuotedStringStart(firstCharacter)) {
         reader.skip();
         return reader.readStringUntil(firstCharacter);
      }

      int startCursor = reader.getCursor();

      while (reader.canRead() && !isStringTerminator(reader.peek())) {
         reader.read();
      }

      String sourceSnapshot = reader.getString();
      int endCursor = reader.getCursor();
      return sourceSnapshot.substring(startCursor, endCursor);

   }

   private static boolean isStringTerminator(char character) {
      return character == ' ' || character == '\t';
   }

}
