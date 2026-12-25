/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.movement;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.LivingEntityRotationEvent;
import dev.mio.client.events.PacketEvent;
import dev.mio.client.events.RotationRequestEvent;
import dev.mio.client.events.FireworkRocketEntityTickEvent;
import dev.mio.client.events.LocalPlayerMoveEvent;
import dev.mio.client.events.LocalPlayerSendPositionEvent;
import dev.mio.client.events.LocalPlayerTickEvent;
import dev.mio.client.events.LocalPlayerPreTickEvent;
import dev.mio.client.events.MinecraftRunTickEvent;
import dev.mio.client.modules.movement.ElytraFlyModule;

public abstract class ElytraFlyModeHandler implements ClientAccess {
   protected final ElytraFlyModule module;

   protected ElytraFlyModeHandler(ElytraFlyModule module) {
      this.module = module;
   }

   public void onEnable() {
   }

   public void onDisable() {
   }

   public void handleFireworkTick(FireworkRocketEntityTickEvent event) {
   }

   public void handlePrePlayerTick(LocalPlayerPreTickEvent event) {
   }

   public void handleOutgoingPacket(
      PacketEvent.Send event
   ) {
   }

   public void handlePlayerTick(LocalPlayerTickEvent event) {
   }

   public void handleMovement(LocalPlayerMoveEvent event) {
   }

   public void handleTravelRotation(LivingEntityRotationEvent event) {
   }

   public void handleClientTick(MinecraftRunTickEvent event) {
   }

   public void handleRotationManagerEvent(RotationRequestEvent event) {
   }

   public void handleIncomingPacket(
      PacketEvent.Receive event
   ) {
   }

   public void handleSendPosition(LocalPlayerSendPositionEvent event) {
   }
}
