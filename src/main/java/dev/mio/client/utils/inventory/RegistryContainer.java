/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.inventory;

import java.util.Collection;

public interface RegistryContainer {
   boolean register(Object entry);

   boolean unregister(Object entry);

   Collection getRegistry();
}
