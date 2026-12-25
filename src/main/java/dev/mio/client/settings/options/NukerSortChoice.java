/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.ClientAccess;
import dev.mio.client.settings.NamedEntry;

import java.util.function.ToDoubleFunction;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;

public enum NukerSortChoice implements NamedEntry {
   CLOSEST("Closest", blockPos -> {
      LocalPlayer playerForEye = ClientAccess.mioMinecraft.player;
      Vec3 eyeSnapshot = playerForEye.getEyePosition();
      Vec3 blockCenter = blockPos.getCenter();
      return eyeSnapshot.distanceToSqr(blockCenter);
   }),
   FURTHEST("Furthest", blockPos -> {
      LocalPlayer playerForEye = ClientAccess.mioMinecraft.player;
      Vec3 eyeSnapshot = playerForEye.getEyePosition();
      Vec3 blockCenter = blockPos.getCenter();
      return -eyeSnapshot.distanceToSqr(blockCenter);
   }),
   TOP("Top", blockPos -> -blockPos.getY()),
   BOTTOM("Bottom", blockPos -> blockPos.getY());

   private final String displayName;
   private final ToDoubleFunction<BlockPos> sortKeyFunction;

   public double getSortKey(BlockPos blockPos) {
      return this.sortKeyFunction.applyAsDouble(blockPos);
   }

   @Override
   public String getName() {
      return this.displayName;
   }

   NukerSortChoice(String displayName, ToDoubleFunction<BlockPos> sortKeyFunction) {
      this.displayName = displayName;
      this.sortKeyFunction = sortKeyFunction;
   }
}
