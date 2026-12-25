/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

public abstract class LocalPlayerTickPhaseEvent extends CancellableEvent {
   public static final class LocalPlayerTickEvent extends LocalPlayerTickPhaseEvent {
   }

   public static final class BeforePassengerCheck extends LocalPlayerTickPhaseEvent {
   }
}
