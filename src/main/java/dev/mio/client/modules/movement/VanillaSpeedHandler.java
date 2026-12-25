/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.movement;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.LocalPlayerMoveEvent;
import dev.mio.client.utils.movement.MovementPhysics;


public final class VanillaSpeedHandler extends SpeedModeHandler {
   public VanillaSpeedHandler(SpeedModule speedModule) {
      super(speedModule);
   }

   @Override
   public void onMove(LocalPlayerMoveEvent event) {
      if (this.speedModule.shouldPauseInBlocks() || this.speedModule.shouldPauseInLiquid()
         || ClientAccess.mioMinecraft.player.isFallFlying() || this.speedModule.shouldYieldToObstaclePasser()) {
         return;
      }
      double speed = this.speedModule.speedSetting.getValue();
      MovementPhysics.applyHorizontalMotion(event, MovementPhysics.applySpeedEffects(false, speed));
   }
}
