/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.ClientAccess;
import dev.mio.client.utils.entity.EntityUtils;
import dev.mio.client.managers.RotationManager;
import dev.mio.client.settings.NamedEntry;
import java.util.Comparator;
import net.minecraft.client.Camera;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public enum EntitySortChoice implements NamedEntry {
   DISTANCE("Distance", Comparator.comparingDouble((Entity entity) -> {
      LocalPlayer player = ClientAccess.mioMinecraft.player;
      float distance = entity.distanceTo(player);
      return distance;
   })),
   CROSSHAIR("Crosshair", Comparator.comparingDouble((Entity entity) -> {
      GameRenderer renderer = ClientAccess.mioMinecraft.gameRenderer;
      Camera camera = renderer.getMainCamera();
      float cameraYaw = camera.yaw();
      float targetYaw = RotationManager.getRotationsToEntity(entity)[0];
      return Mth.degreesDifferenceAbs(cameraYaw, targetYaw);
   })),
   HEALTH("Health", Comparator.comparingDouble(EntityUtils::getHealthWithAbsorption));

   private final String name;
   private final Comparator<Entity> comparator;

   EntitySortChoice(String name, Comparator<Entity> comparator) {
      this.name = name;
      this.comparator = comparator;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public Comparator<Entity> getComparator() {
      return this.comparator;
   }

}
