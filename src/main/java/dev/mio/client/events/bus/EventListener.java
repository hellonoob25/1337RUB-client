/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events.bus;

public interface EventListener {
   boolean isStatic();

   Class<?> getEventType();

   int getPriority();

   void call(Object event);
}
