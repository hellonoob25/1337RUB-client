/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import dev.mio.client.ClientAccess;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public final class VehicleMoveEvent extends LocalPlayerMoveEvent {

   public VehicleMoveEvent(Vec3 velocity) {
      super(velocity, null);
   }

   public static boolean isLocalPlayerVehicle(Object candidate) {
      return ClientAccess.mioMinecraft.player == null
         ? false
         : candidate instanceof Entity
            && ClientAccess.mioMinecraft.player.getVehicle()
               == candidate;
   }
}
