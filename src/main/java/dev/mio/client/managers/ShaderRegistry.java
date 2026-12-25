/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.managers;

import dev.mio.client.gui.components.ColorSubmitNodeStorage;
import dev.mio.client.render.BaseShaderPass;
import dev.mio.client.render.BloomMaskPipeline;
import dev.mio.client.render.BloomShaderPass;
import dev.mio.client.render.BlurMaskPipeline;
import dev.mio.client.render.ColorOutlineBufferSource;
import dev.mio.client.render.CustomShaderPass;
import dev.mio.client.render.DepthOfFieldPipeline;
import dev.mio.client.render.DiscardingBufferSource;
import dev.mio.client.render.ESPOutlineShaderPass;
import dev.mio.client.render.GradientShaderPass;
import dev.mio.client.render.GlowyShaderPipeline;
import dev.mio.client.render.NoOpOutlineBufferSource;
import dev.mio.client.render.RainbowShaderPass;
import dev.mio.client.render.ReloadableShaderPass;
import dev.mio.client.render.ShaderPass;
import dev.mio.client.render.SkyboxShaderPass;
import dev.mio.client.render.SolidShaderPass;

import dev.mio.client.ClientAccess;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.resources.model.AtlasManager;

public final class ShaderRegistry implements ClientAccess {
   private static final ColorSubmitNodeStorage submitNodes;
   private static FeatureRenderDispatcher featureDispatcher;
   private static ColorOutlineBufferSource bufferSource;
   private final Object2ObjectOpenHashMap<String, ShaderPass> passes = new Object2ObjectOpenHashMap<>();
   public boolean renderingIntoTarget;
   public boolean renderingHands;

   private static FeatureRenderDispatcher getFeatureDispatcher() {
      if (featureDispatcher == null) {
         featureDispatcher = new FeatureRenderDispatcher(
            submitNodes,
            readBlockRenderer(),
            new ColorOutlineBufferSource.SuppliedBufferSource(ShaderRegistry::getBufferSource),
            readAtlasManager(),
            NoOpOutlineBufferSource.INSTANCE,
            DiscardingBufferSource.INSTANCE,
            ClientAccess.mioMinecraft.font
         );
      }

      return featureDispatcher;
   }

   private static BlockRenderDispatcher readBlockRenderer() {
      return ClientAccess.mioMinecraft.getBlockRenderer();
   }

   private static AtlasManager readAtlasManager() {
      return ClientAccess.mioMinecraft.getAtlasManager();
   }

   public static ColorSubmitNodeStorage getSubmitNodes() {
      return submitNodes;
   }

   public static ColorOutlineBufferSource getBufferSource() {
      if (bufferSource == null) {
         bufferSource = new ColorOutlineBufferSource();
      }

      return bufferSource;
   }

   public ShaderRegistry() {

      this.register("outline", new ESPOutlineShaderPass());

      this.register("solid", new SolidShaderPass());

      this.register("rainbow", new RainbowShaderPass());

      this.register("gradient", new GradientShaderPass());

      this.register("bloom", new BloomShaderPass());

      this.register("custom", new CustomShaderPass());

      this.register("sky", new SkyboxShaderPass());

      this.register("dof", new DepthOfFieldPipeline());

      this.register("blur_mask", new BlurMaskPipeline());

      this.register("bloom_mask", new BloomMaskPipeline());

      this.register("glowy", new GlowyShaderPipeline());
   }

   static {
      submitNodes = new ColorSubmitNodeStorage();
   }

   public ShaderPass getPass(String id) {
      return this.passes.get(id);
   }

   public void reloadAll() {
      for (ShaderPass pass : this.passes.values()) {
         if (pass instanceof ReloadableShaderPass reloadable) {
            reloadable.reload((BaseShaderPass)pass);
         }
      }
   }

   private void register(String id, ShaderPass pass) {
      this.passes.put(id, pass);
   }

   public void render(String id, Runnable draw) {
      ShaderPass pass = this.getPass(id);
      pass.render(draw);
   }

   public static void finishFeatureRendering() {

      FeatureRenderDispatcher dispatcher = getFeatureDispatcher();
      dispatcher.renderAllFeatures();

      ColorSubmitNodeStorage nodes = getSubmitNodes();
      nodes.endFrame();
   }

   public static void setRenderColor(int color) {

      getBufferSource()
         .setColorArgb(color);
      getSubmitNodes()
         .setColorArgb(color);
   }

}
