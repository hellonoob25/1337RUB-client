/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.render;

import dev.mio.client.ClientAccess;

import com.mojang.blaze3d.vertex.PoseStack;

public abstract class TracerRenderer implements ClientAccess {
   protected final TracersModule module;

   public TracerRenderer(TracersModule module) {
      this.module = module;
   }

   public abstract void render(PoseStack poseStack, float tickDelta);

}
