/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.entity;

import dev.mio.client.settings.options.SocialRole;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public interface PlayerState {
   void mio$setRole(SocialRole role);

   boolean mio$isNextToWall();

   SocialRole mio$getRole();

   boolean mio$wasCrawling();

   default float getItemUseProgress(ItemStack stack, LivingEntity entity) {
      float elapsedMillis = (float)(System.currentTimeMillis() - mio$getLastEatingTime());
      return elapsedMillis / (stack.getUseDuration(entity) * 50.0F + 50.0F);
   }

   float mio$getHealthFactor();

   long mio$getLastEatingTime();

   int mio$getLastAttackedTicksServer();

   void mio$resetLastAttackedServer();
}
