/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.managers;

import dev.mio.client.utils.movement.PlayerMotionPredictor;

import dev.mio.client.utils.ElapsedTimer;
import dev.mio.client.ClientAccess;
import dev.mio.client.events.ClientLevelRemoveEntityEvent;
import dev.mio.client.events.EventHandler;
import dev.mio.client.events.LocalPlayerTickEvent;
import dev.mio.client.events.MinecraftDisconnectEvent;
import dev.mio.client.events.MinecraftRunTickEvent;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class MovementPredictionManager implements ClientAccess {
   private final Map<Integer, PlayerMotionPredictor> playerPredictions = Collections.synchronizedMap(new HashMap<>());
   private final ElapsedTimer predictionTimer = new ElapsedTimer();
   private Vec3 previousPlayerPosition;

   public Vec3 getAdjustedLocalMotion() {
      if (this.previousPlayerPosition == null) {
         return Vec3.ZERO;
      }
      LocalPlayer player = ClientAccess.mioMinecraft.player;
      Vec3 motion = player.position().subtract(this.previousPlayerPosition);
      if (player.isSprinting() && !player.isFallFlying()) {
         motion = motion.multiply((double)0.9F, 1.0D, (double)0.9F);
      }
      return motion;
   }

   public Vec3 getPredictedEyePosition() {
      return ClientAccess.mioMinecraft.player.getEyePosition().add(this.getAdjustedLocalMotion());
   }

   public MovementPredictionManager() {
      ClientAccess.eventBus.subscribe(this);
   }

   @EventHandler
   private void onLocalPlayerTickEvent(LocalPlayerTickEvent event) {
      this.previousPlayerPosition = new Vec3(
         ClientAccess.mioMinecraft.player.xo,
         ClientAccess.mioMinecraft.player.yo,
         ClientAccess.mioMinecraft.player.zo
      );
   }

   @EventHandler
   private void onMinecraftRunTickEvent(MinecraftRunTickEvent event) {
      if (this.isWorldUnavailable() || !this.predictionTimer.hasElapsedAndReset(25L)) {
         return;
      }

      for (AbstractClientPlayer player : ClientAccess.mioMinecraft.level.players()) {
         this.playerPredictions.computeIfAbsent(player.getId(), ignored -> new PlayerMotionPredictor(player))
            .updatePredictions();
      }
   }

   @EventHandler
   private void onMinecraftDisconnectEvent(MinecraftDisconnectEvent event) {
      this.playerPredictions.clear();
   }

   public synchronized AABB getPredictedBoundingBox(Player player, int tickIndex) {
      PlayerMotionPredictor prediction = this.playerPredictions.get(player.getId());
      if (prediction == null) {
         return player.getBoundingBox();
      }
      List<AABB> positions = prediction.getPredictedBoxes();
      return positions.isEmpty() ? player.getBoundingBox() : positions.get(Math.min(tickIndex, positions.size() - 1));
   }

   @EventHandler
   private void onClientLevelRemoveEntityEvent(ClientLevelRemoveEntityEvent event) {
      synchronized (this.playerPredictions) {
         this.playerPredictions.remove(event.getId());
      }
   }

}
