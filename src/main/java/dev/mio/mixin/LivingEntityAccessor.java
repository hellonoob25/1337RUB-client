/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
   @Accessor("useItemRemaining")
   void setItemUseTimeLeft(int useItemRemaining);

   @Accessor("swimAmount")
   void mio$setLeaningPitch(float swimAmount);

   @Accessor("swimAmount")
   float mio$getLeaningPitch();

   @Accessor("swimAmountO")
   float mio$getLastLeaningPitch();

   @Accessor("swimAmountO")
   void mio$setLastLeaningPitch(float swimAmountO);

   @Accessor("fallFlyTicks")
   void mio$setGlidingTicks(int fallFlyTicks);

   @Invoker("getCurrentSwingDuration")
   int getSwingDuration();

   @Accessor("DATA_EFFECT_PARTICLES")
   static EntityDataAccessor mio$potion_swirls() {
      return null;
   }
}
