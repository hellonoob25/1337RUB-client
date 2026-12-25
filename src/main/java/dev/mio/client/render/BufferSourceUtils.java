/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import net.minecraft.client.renderer.MultiBufferSource;

public final class BufferSourceUtils {
   private BufferSourceUtils() {
   }

   public static void cleanup(MultiBufferSource source) {
      if (source instanceof BufferSourceCleanup cleanup) {
         cleanup.mio$cleanAll();
      }
   }
}
