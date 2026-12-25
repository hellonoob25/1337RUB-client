/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui.screens;

import dev.mio.client.ClientAccess;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.network.chat.Component;

public class DisconnectConfirmationScreen extends ConfirmScreen {
   public DisconnectConfirmationScreen(Runnable confirmationAction) {
      super(
         new ConfirmationCallback(confirmationAction),
         Component.literal("Confirm Disconnect"),
         Component.literal("Are you sure that you want to disconnect?")
      );
   }

   private record ConfirmationCallback(Runnable confirmationAction)
      implements BooleanConsumer,
      ClientAccess {
      @Override
      public void accept(boolean confirmed) {
         ClientAccess.mioMinecraft.setScreen(null);
         if (confirmed) {
            this.confirmationAction.run();
         }
      }
   }
}
