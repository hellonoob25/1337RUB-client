/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public final class CommandExecuteEvent extends CancellableEvent {
   private final String command;

   public String getCommand() {
      return this.command;
   }

   public CommandExecuteEvent(String command) {
      this.command = command;
   }
}
