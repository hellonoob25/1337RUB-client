/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.world;

import dev.mio.client.ClientAccess;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

public record BlockStateSnapshot(
   BlockState state,
   BlockPos position,
   long capturedAtMillis
) implements ClientAccess {

   public boolean hasExpired() {
      return System.currentTimeMillis() - this.capturedAtMillis >= 500L;
   }

   public static BlockState captureState(BlockPos position) {
      ClientLevel level = ClientAccess.mioMinecraft.level;
      return level.getBlockState(position);
   }
}
