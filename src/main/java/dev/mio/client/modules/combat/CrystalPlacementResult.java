/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;

public record CrystalPlacementResult(
   BlockPos base,
   LivingEntity target,
   double damage,
   CrystalPlacementKind kind
) {

   public CrystalPlacementResult selectBetterPlacement(CrystalPlacementResult other) {
      if (other == null) {
         return this;
      }
      int priority = this.kind.ordinal();
      if (priority < other.kind.ordinal()) {
         return this;
      }
      priority = this.kind.ordinal();
      if (priority > other.kind.ordinal()) {
         return other;
      }
      return other.damage > this.damage ? other : this;
   }

}
