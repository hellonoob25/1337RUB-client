/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui.screens;

import dev.mio.client.ClientAccess;
import dev.mio.mixin.MinecraftAccessor;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class ConfirmGameCloseScreen extends ConfirmScreen {
   public ConfirmGameCloseScreen() {
      super(
         new CloseConfirmationHandler(),
         Component.literal("Confirm Game Close"),
         Component.literal("Are you sure that you want to close minecraft?")
      );
   }

   private static final class CloseConfirmationHandler implements BooleanConsumer, ClientAccess {
      @Override
      public void accept(boolean confirmed) {
         if (!((MinecraftAccessor)ClientAccess.mioMinecraft).mio$isDisconnecting()) {
            Minecraft client = ClientAccess.mioMinecraft;
            client.setScreen(null);
         }

         if (confirmed) {
            Minecraft client = ClientAccess.mioMinecraft;
            client.destroy();
         } else {
            Minecraft client = ClientAccess.mioMinecraft;
            long windowHandle = (client.getWindow()).handle();
            GLFW.glfwSetWindowShouldClose(windowHandle, false);
         }
      }
   }
}
