/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public final class KeyboardHandlerCharTypedEvent extends CancellableEvent {
   private final int codePoint;

   public String getText() {
      return Character.toString(this.codePoint);
   }

   public char getCharacter() {
      return this.getText().charAt(0);
   }

   public KeyboardHandlerCharTypedEvent(int codePoint) {
      this.codePoint = codePoint;
   }
}
