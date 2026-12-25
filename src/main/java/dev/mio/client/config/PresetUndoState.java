/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.config;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

public final class PresetUndoState {
   private static final int HISTORY_LIMIT = 5;
   private final Deque<PresetUndoAction> actions = new ArrayDeque<>();

   public void push(PresetUndoAction action) {
      if (action == null) {
         return;
      }
      this.actions.addLast(action);
      while (this.actions.size() > HISTORY_LIMIT) {
         this.actions.removeFirst();
      }
   }

   public PresetUndoAction undo() throws IOException {
      PresetUndoAction action = this.actions.peekLast();
      if (action != null) {
         action.undo();
         this.actions.removeLast();
      }
      return action;
   }
}
