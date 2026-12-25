/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import com.mojang.blaze3d.pipeline.RenderTarget;

public interface ShaderStage {
   CompiledShaderProgram getProgram();

   void updateUniforms();

   RenderTarget getOutputTarget();

   void apply(RenderTarget inputTarget);
}
