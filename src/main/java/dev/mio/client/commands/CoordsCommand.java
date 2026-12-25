/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.commands;

import dev.mio.client.ClientAccess;
import dev.mio.client.utils.chat.ChatUtils;
import dev.mio.client.utils.world.WorldUtils;
import dev.mio.client.settings.options.DimensionType;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.network.chat.MutableComponent;

public final class CoordsCommand extends Command {

   private String formatCoordinates() {
      if (ClientAccess.mioMinecraft.player == null) {
         return "";
      }

      LocalPlayer playerForX = ClientAccess.mioMinecraft.player;
      int x = (int)playerForX.getX();
      LocalPlayer playerForY = ClientAccess.mioMinecraft.player;
      int y = (int)playerForY.getY();
      LocalPlayer playerForZ = ClientAccess.mioMinecraft.player;
      int z = (int)playerForZ.getZ();

      DimensionType dimension = WorldUtils.getDimension();
      String dimensionName = dimension.getDisplayName();
      double randomValue = Math.random();

      double scaledRandom = randomValue * 10000.0D;
      int randomSuffix = (int)Math.floor(scaledRandom);
      return "X: " + x + ", Y: " + y + ", Z: " + z + " in The " + dimensionName + " [" + randomSuffix + "]";
   }

   public CoordsCommand() {
      super("coords");
   }

   @Override
   public void exec(LiteralArgumentBuilder root) {

      PlayerNameArgumentType playerNameType = new PlayerNameArgumentType();
      RequiredArgumentBuilder nameBuilder = Command.argument("name", playerNameType);
      com.mojang.brigadier.Command<Object> whisperAction = context -> {

         String playerName = (String)context.getArgument("name", String.class);

         String coordinates = this.formatCoordinates();
         this.whisperCoordinates(playerName, coordinates);
         return 1;
      };
      ArgumentBuilder nameArgument = nameBuilder.executes(whisperAction);
      LiteralArgumentBuilder clipboardRoot = (LiteralArgumentBuilder)root.then(nameArgument);
      com.mojang.brigadier.Command<Object> clipboardAction = context -> {
            try {
               KeyboardHandler capturedKeyboard = ClientAccess.mioMinecraft.keyboardHandler;

               String coordinates = this.formatCoordinates();
               capturedKeyboard.setClipboard(coordinates);

               MutableComponent confirmation = Component.literal("Your position has been copied to the clipboard.");

               MessageSignature signature = ChatUtils.createSignature(-1);
               ChatUtils.printChat(confirmation, signature);
            } catch (Exception ignoredFailure) {
            }

            return 1;
         };
      clipboardRoot.executes(clipboardAction);
   }

   private void whisperCoordinates(String recipient, String coordinates) {

      String whisperCommand = "w " + String.valueOf(recipient) + " " + String.valueOf(coordinates);
      ClientPacketListener connection = ClientAccess.mioMinecraft.player.connection;
      connection.sendCommand(whisperCommand);
   }

}
