/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.access;

public interface LocalPlayerTickAccess {
   void sendMovementPacketsWrapper();

   void superTick();

   void resetEvent();

   void mio$updateServer(float yaw, float pitch);

   void resetRotations();
}
