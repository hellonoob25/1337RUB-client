/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.integrations.xaero;

import net.minecraft.core.BlockPos;

public final class DisabledWaypointAdapter implements WaypointAdapter {
   @Override
   public void removeWaypoints(String name) {
   }

   @Override
   public boolean isAvailable() {
      return false;
   }

   @Override
   public void addWaypoint(String name, BlockPos position) {
   }
}
