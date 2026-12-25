/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import dev.mio.client.utils.combat.BoundingBoxUtils;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public class AntiPhaseVinePlanner extends AntiPhaseLadderPlanner {

   @Override
   protected boolean shouldRejectPlacement(
      BlockPos position, Player target, AntiPhasePlacementShape shape
   ) {
      AABB targetBoundsSnapshot = BoundingBoxUtils.getInterpolationBounds(target);
      AABB shapeBounds = shape.bounds();
      AABB worldBounds = shapeBounds.move(position);
      return targetBoundsSnapshot.intersects(worldBounds);
   }

}
