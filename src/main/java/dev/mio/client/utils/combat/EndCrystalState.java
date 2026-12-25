/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.combat;

public interface EndCrystalState {
   long getSpawnTime();

   void setClientAttacked(boolean attacked);

   boolean isClientAttacked();
}
