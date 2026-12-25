/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import dev.mio.client.utils.inventory.NoOpVertexConsumer;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;

public class NoOpOutlineBufferSource extends OutlineBufferSource {
   public static final NoOpOutlineBufferSource INSTANCE = new NoOpOutlineBufferSource();

   @Override
   public void endOutlineBatch() {
   }

   private NoOpOutlineBufferSource() {
   }

   @Override
   public VertexConsumer getBuffer(RenderType renderType) {
      return NoOpVertexConsumer.INSTANCE;
   }
}
