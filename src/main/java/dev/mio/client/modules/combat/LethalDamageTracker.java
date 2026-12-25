/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.utils.combat.DamageUtils;
import dev.mio.client.utils.entity.EntityUtils;
import dev.mio.client.utils.ElapsedTimer;
import java.util.Iterator;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class LethalDamageTracker implements ClientAccess {
   private final ElapsedTimer lethalCrystalTimer = new ElapsedTimer();
   private final LethalCheckPolicy policy;

   public LethalDamageTracker(LethalCheckPolicy checkPolicy) {
      this.policy = checkPolicy;
   }

   public void update() {
      if (hasLethalCrystal()) {
         this.lethalCrystalTimer.reset();
      }
   }

   public boolean isLethalCheckEnabled() {
      return this.policy.isLethalCheckEnabled();
   }

   public boolean isCrystalLethal(Vec3 crystalPosition) {
      double squaredDistance = crystalPosition.distanceToSqr(ClientAccess.mioMinecraft.player.position());
      if (squaredDistance > 144.0D) {
         return false;
      }

      for (int predictionStep = 4; predictionStep >= 0; predictionStep--) {
         AABB predictedPlayerBox = ClientContext.movementPredictionManager.getPredictedBoundingBox(ClientAccess.mioMinecraft.player, predictionStep);
         LocalPlayer playerForDamageCheck = ClientAccess.mioMinecraft.player;

         double predictedDamage = DamageUtils.getCrystalDamage(crystalPosition, playerForDamageCheck, predictedPlayerBox);
         if (predictedDamage >= EntityUtils.getPlayerHealthWithAbsorption()) {
            return true;
         }
      }

      return false;
   }

   private boolean isNearbyCrystal(Entity entity) {
      if (entity instanceof EndCrystal) {
         double squaredDistance = ClientAccess.mioMinecraft.player.distanceToSqr(entity);
         return squaredDistance <= 144.0D;
      }

      return false;
   }

   public boolean shouldHoldTotem() {
      return isLethalCheckEnabled() && !this.lethalCrystalTimer.hasElapsed(750L);
   }

   public boolean hasLethalCrystal() {
      synchronized (ClientAccess.mioMinecraft.level.entitiesForRendering()) {
         Iterator<Entity> entityIterator = ClientAccess.mioMinecraft.level.entitiesForRendering().iterator();

         while (entityIterator.hasNext()) {
            Entity entity = entityIterator.next();

            if (isNearbyCrystal(entity)) {
               if (isCrystalLethal(entity.position())) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public interface LethalCheckPolicy {
      boolean isLethalCheckEnabled();
   }
}
