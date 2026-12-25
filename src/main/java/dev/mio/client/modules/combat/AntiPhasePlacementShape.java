/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;

public record AntiPhasePlacementShape(
   Direction direction,
   AABB bounds
) {

   public static AntiPhasePlacementShape fromShape(
      Direction facing, VoxelShape shape
   ) {
      return new AntiPhasePlacementShape(facing.getOpposite(), shape.bounds());
   }

}
