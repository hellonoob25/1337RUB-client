/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.events;

import net.minecraft.world.level.chunk.LevelChunk;

public final class ClientChunkCacheReplaceWithPacketDataEvent extends CancellableEvent {
   private final LevelChunk chunk;

   public ClientChunkCacheReplaceWithPacketDataEvent(LevelChunk chunk) {
      this.chunk = chunk;
   }

   public LevelChunk getChunk() {
      return this.chunk;
   }
}
