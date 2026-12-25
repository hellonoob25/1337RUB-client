/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.movement;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.WorldRenderEvent;
import dev.mio.client.events.EventHandler;
import dev.mio.client.render.WorldBoxRenderer;
import dev.mio.client.utils.entity.SidePlayer;
import dev.mio.client.utils.ClampedInterpolatedFloat;
import dev.mio.client.render.ColorUtils;
import dev.mio.client.render.EntityChamsRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import net.minecraft.world.phys.AABB;

public final class FakeLagRenderer implements ClientAccess {
   private final FakeLagModule module;
   private final ClampedInterpolatedFloat fadeProgress;

   public FakeLagRenderer(FakeLagModule module) {
      this.fadeProgress = new ClampedInterpolatedFloat(2.0F, true);
      this.module = module;
   }

   private int fadeAlpha(int alpha) {
      return Math.max(alpha - (int)((float)alpha * this.fadeProgress.getValue()), 0);
   }

   @EventHandler
   private void onWorldRender(WorldRenderEvent.Main event) {
      if (!this.module.renderSetting.getValue() || this.isWorldUnavailable()) {
         return;
      }
      SidePlayer snapshot = this.module.bufferedPlayerSnapshot;
      if (snapshot == null) {
         return;
      }
      this.fadeProgress.setTarget(!this.module.isToggled());
      this.fadeProgress.updateAndGet();
      Color configuredFill = this.module.fillSetting.getValue();
      Color fill = ColorUtils.withAlpha(configuredFill, this.fadeAlpha(configuredFill.getAlpha()));
      Color configuredOutline = this.module.outlineSetting.getValue();
      Color outline = ColorUtils.withAlpha(configuredOutline, this.fadeAlpha(configuredOutline.getAlpha()));
      float lineWidth = this.module.lineWidthSetting.getValue();
      PoseStack poseStack = event.getPoseStack();
      if (this.module.chamsSetting.getValue()) {
         EntityChamsRenderer.setColors(outline, fill);
         EntityChamsRenderer.setLineWidth(lineWidth);
         EntityChamsRenderer.renderEntity(poseStack, snapshot);
      } else {
         AABB bounds = snapshot.getBoundingBox();
         WorldBoxRenderer.fillBox(poseStack, bounds, fill);
         WorldBoxRenderer.outlineBox(poseStack, bounds, outline, lineWidth);
      }
   }
}
