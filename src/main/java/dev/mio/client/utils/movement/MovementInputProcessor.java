/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.movement;

import dev.mio.client.integrations.ProtocolCompatibility;
import dev.mio.client.integrations.ProtocolVersionAccess;

import dev.mio.client.ClientAccess;

import dev.mio.mixin.LocalPlayerAccessor;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec2;

public final class MovementInputProcessor implements ClientAccess {
   public void applyInputPreservingBobbing() {
      float previousYawBob = ClientAccess.mioMinecraft.player.yBobO;
      float previousPitchBob = ClientAccess.mioMinecraft.player.xBobO;
      float pitchBob = ClientAccess.mioMinecraft.player.xBob;
      float yawBob = ClientAccess.mioMinecraft.player.yBob;
      LocalPlayer player = ClientAccess.mioMinecraft.player;

      player.applyInput();
      ClientAccess.mioMinecraft.player.yBobO = previousYawBob;
      ClientAccess.mioMinecraft.player.xBobO = previousPitchBob;
      ClientAccess.mioMinecraft.player.xBob = pitchBob;
      ClientAccess.mioMinecraft.player.yBob = yawBob;
   }

   public Vec2 normalizeInput(Vec2 input) {
      ProtocolVersionAccess targetVersion = ProtocolCompatibility.getTargetVersion();
      if (targetVersion.olderEq_1_21_4()) {
         return ((LocalPlayerAccessor)ClientAccess.mioMinecraft.player)
            .mio$applyMovementSpeedFactors(input);
      }

      return input.normalized();
   }

   public MovementDirection getRelativeDirection(float movementYaw, float rotationYaw) {
      double difference = (Mth.degreesDifference(movementYaw, rotationYaw) + 360.0D) % 360.0D;
      MovementDirection[] directions = MovementDirection.values();
      return directions[(int)Math.round(difference / 45.0D) % directions.length];
   }
}
