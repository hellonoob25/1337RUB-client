/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.world;

import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;

public record HoleInfo(
   HoleInfo.Safety safety,
   BlockPos pos,
   AABB bounds,
   boolean trapped
) {

   public enum Safety {
      SAFE,
      UNSAFE
   }
}
