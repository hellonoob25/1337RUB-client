/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.utils.combat.ExtraBreakTarget;
import dev.mio.client.utils.ElapsedTimer;
import dev.mio.client.managers.ModuleRegistry;
import dev.mio.client.modules.player.SpeedMineModule;

import net.minecraft.core.BlockPos;

public final class AutoMineMiningTracker implements ClientAccess {
   private static SpeedMineModule speedMine;
   private final ElapsedTimer recentTimer = new ElapsedTimer();
   private BlockPos recentPosition;


   public BlockPos getCurrentPosition() {
      ExtraBreakTarget miningData = speedMine.getExtraBreakTarget();
      if (miningData == null) {
         return null;
      }

      return miningData.getPosition();
   }


   public boolean hasMiningActivity() {
      BlockPos recent = this.getRecentPosition();
      if (recent != null
         && !ClientAccess.mioMinecraft.level.isEmptyBlock(recent)) {
         return true;
      }

      return speedMine.getExtraBreakTarget() != null;
   }


   public BlockPos getRecentPosition() {
      return this.recentTimer.hasElapsed(200L)
         ? null
         : this.recentPosition;
   }

   AutoMineMiningTracker() {
   }

   static {
      speedMine = (SpeedMineModule)ClientContext.getModule(SpeedMineModule.class);
   }


   public void rememberPosition(BlockPos position) {
      this.recentPosition = position;

      this.recentTimer.reset();
   }


   public boolean hasRecentDelayElapsed(long delayMillis) {
      return this.recentTimer.hasElapsed(delayMillis);
   }

   public static void bindModules(ModuleRegistry registry) {
      speedMine = (SpeedMineModule)registry.getModule(SpeedMineModule.class);
   }
}
