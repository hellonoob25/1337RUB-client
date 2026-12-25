/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.movement;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.ClientPacketListenerHandleExplosionEvent;
import dev.mio.client.events.ClientPacketListenerHandleSetEntityMotionEvent;
import dev.mio.client.events.PacketEvent;
import dev.mio.client.events.FishingHookPullEntityEvent;
import dev.mio.client.events.LocalPlayerSendPositionEvent;
import dev.mio.client.events.MultiPlayerGameModeUseItemOnEvent;
import dev.mio.client.modules.movement.VelocityModule;

public abstract class VelocityModeHandler implements ClientAccess {
   protected final VelocityModule velocityModule;

   public VelocityModeHandler(VelocityModule velocityModule) {
      this.velocityModule = velocityModule;
   }

   public void onDisable() {
   }

   public void onExplosion(
      ClientPacketListenerHandleExplosionEvent event
   ) {
   }

   public void onEntityMotion(
      ClientPacketListenerHandleSetEntityMotionEvent event
   ) {
   }

   public void onSendPacket(
      PacketEvent.Send event
   ) {
   }

   public void onUseItemOn(MultiPlayerGameModeUseItemOnEvent event) {
   }

   public void onFishingPull(FishingHookPullEntityEvent event) {
   }

   public void onSendPosition(LocalPlayerSendPositionEvent event) {
   }

   public void onReceivePacket(
      PacketEvent.Receive event
   ) {
   }

   public void onTick() {
   }
}
