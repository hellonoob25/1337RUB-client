/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.player;

import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.events.PacketEvent;
import dev.mio.client.events.RotationRequestEvent;
import dev.mio.client.events.EventHandler;
import dev.mio.client.managers.RotationManager;
import dev.mio.client.utils.ElapsedTimer;
import dev.mio.client.utils.world.BlockInteractionUtils;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.settings.BooleanSetting;
import dev.mio.client.settings.NumberSetting;
import dev.mio.client.settings.Setting;

import java.util.concurrent.TimeUnit;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PlayerRideable;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.vehicle.VehicleEntity;
import net.minecraft.world.phys.Vec3;

public final class AutoMountModule extends Module {
   private final Setting<Double> rangeSetting;
   private final Setting<Float> delaySetting;
   private final Setting<Boolean> rotateSetting;
   private final ElapsedTimer mountTimer;

   @EventHandler
   private void onRotationRequest(RotationRequestEvent event) {
      if (ClientAccess.mioMinecraft.player.isPassenger()) {
         return;
      }
      ElapsedTimer timerSnapshot = this.mountTimer;
      float configuredDelaySnapshot = this.delaySetting.getValue();

      float minimumDelay = 0.1F;

      double minimumElapsedDelay = Math.max(configuredDelaySnapshot, minimumDelay);
      TimeUnit delayUnit = TimeUnit.SECONDS;

      if (!timerSnapshot.hasElapsed(minimumElapsedDelay, delayUnit)) {
         return;
      }
      if (ClientAccess.mioMinecraft.player.isShiftKeyDown()) {
         return;
      }

      ClientLevel level = ClientAccess.mioMinecraft.level;
      for (Entity entity : level.entitiesForRendering()) {
         double distance = ClientAccess.mioMinecraft.player.distanceTo(entity);
         Double range = this.rangeSetting.getValue();
         if (distance > range) {
            continue;
         }
         if (entity instanceof LivingEntity livingEntity) {
            if (livingEntity.isBaby()) {
               continue;
            }
         }

         if (entity instanceof Mob mob) {
            if (!mob.isSaddled() && !(entity instanceof AbstractHorse)) {
               continue;
            }
         }

         if (!(entity instanceof PlayerRideable || entity instanceof VehicleEntity || entity instanceof Strider)) {
            continue;
         }
         InteractionHand interactionHand = InteractionHand.MAIN_HAND;

         BlockInteractionUtils.interactWithEntity(entity, interactionHand);
         if (this.rotateSetting.getValue()) {
            RotationManager rotationManagerSnapshot = ClientContext.rotationManager;

            Vec3 boundingBoxCenter = entity.getBoundingBox().getCenter();

            float[] rotations = RotationManager.getRotationsToPosition(
               boundingBoxCenter);

            rotationManagerSnapshot.requestRotation(rotations, 5);
         }

         timerSnapshot = this.mountTimer;

         timerSnapshot.reset();
         break;

      }

   }

   @EventHandler
   private void onPacketReceive(
      PacketEvent.Receive event
   ) {
      if (!(event.getPacket() instanceof ClientboundSetPassengersPacket passengersPacket)) {
         return;
      }
      Setting<Float> delayOption = this.delaySetting;

      if (!delayOption.isAtMinimum()) {
         return;
      }
      if (ClientAccess.mioMinecraft.player.getVehicle() == null) {
         return;
      }
      int packetVehicleId = passengersPacket.getVehicle();
      Entity vehicle = ClientAccess.mioMinecraft.player.getVehicle();
      if (packetVehicleId != vehicle.getId()) {
         return;
      }

      for (int passengerId : passengersPacket.getPassengers()) {
         LocalPlayer passengerPlayer = ClientAccess.mioMinecraft.player;
         if (passengerId == passengerPlayer.getId()) {
            return;
         }
      }

      this.mountTimer.clear();
   }

   public AutoMountModule() {
      super("AutoMount", "Mounts rideable entities automatically.", ModuleCategory.PLAYER, new String[0]);
      this.rangeSetting = this.add(new NumberSetting<>("Range", 3.0, 0.1, 6.0).withUnit("m"));
      this.delaySetting = this.add(new NumberSetting<>("Delay", 1.0F, 0.0F, 5.0F).withUnit("s"));
      Boolean defaultRotate = true;
      this.rotateSetting = this.add(new BooleanSetting("Rotate", defaultRotate));
      this.mountTimer = new ElapsedTimer();
   }

}
