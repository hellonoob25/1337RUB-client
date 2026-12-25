/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.combat;

import net.minecraft.world.damagesource.DamageSource;

public interface RemotePlayerDamageAccess {
   default boolean damageSuper(DamageSource source, float amount) {
      return true;
   }
}
