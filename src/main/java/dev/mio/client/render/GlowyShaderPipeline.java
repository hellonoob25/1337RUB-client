/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import dev.mio.client.ClientAccess;
import dev.mio.client.managers.RenderTargetRegistry;
import com.mojang.blaze3d.pipeline.RenderTarget;

public final class GlowyShaderPipeline extends ShaderPipeline {
   private static final RenderTarget HORIZONTAL_TARGET = RenderTargetRegistry.createRenderTarget("mio_glow_horizontal", 2);
   private static final RenderTarget VERTICAL_TARGET = RenderTargetRegistry.createRenderTarget("mio_glow_vertical", 2);

   public GlowyShaderPipeline() {
      super(MaskShaderRenderer.MASK_TARGET);
      CompiledShaderProgram program = CompiledShaderProgram.fromResources("base.vert", "multi/glowy.frag");
      this.addStage(new GlowStage(program, VERTICAL_TARGET, 0, true));
      this.addStage(new GlowStage(program, HORIZONTAL_TARGET, 0, false));
      this.addStage(new GlowStage(program, VERTICAL_TARGET, 1, false));
      this.enableOutputBlending();
      this.enableLinearOutputFiltering();
   }

   private static final class GlowStage extends RenderTargetShaderStage {
      private final int pass;
      private final boolean downsample;

      private GlowStage(CompiledShaderProgram program, RenderTarget outputTarget, int pass, boolean downsample) {
         super(program, outputTarget);
         this.pass = pass;
         this.downsample = downsample;
      }

      @Override
      public void updateUniforms() {
         super.updateUniforms();
         int width = (int)Math.ceil(MaskShaderRenderer.getBlurWidth() * ClientAccess.mioMinecraft.getWindow().getGuiScale() * 2.0F / 2.0F);
         this.uniforms.set("u_Pass", this.pass);
         this.uniforms.set("u_Width", this.downsample ? 0 : width);
         this.uniforms.set("u_Sigma", width / 3.0F);
         this.uniforms.set("u_Bloom", MaskShaderRenderer.getBloom());
         this.uniforms.set("u_Opacity", MaskShaderRenderer.getOpacity());
      }
   }
}
