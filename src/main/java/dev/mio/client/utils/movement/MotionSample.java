/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.movement;

public record MotionSample(
   double motionX,
   double motionY,
   double motionZ,
   double accelerationX,
   double accelerationZ,
   boolean collisionBelow,
   boolean sneaking,
   boolean fallFlying
) {}
