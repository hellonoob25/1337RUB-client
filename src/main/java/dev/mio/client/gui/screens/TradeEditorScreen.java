/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui.screens;

import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.gui.components.TradeEditorPanel;
import dev.mio.client.render.GuiDrawUtils;
import dev.mio.client.utils.inventory.TradeDefinition;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class TradeEditorScreen extends ClientScreen {
   private final TradeEditorPanel editorPanel;
   private ItemStack tooltipStack;

   public TradeEditorScreen(String tradeName) {
      TradeDefinition trade = ClientContext.tradeRegistry
         .createDefault(tradeName);
      this.editorPanel = new TradeEditorPanel(this, trade, "Create");
      this.getPanels()
         .add(this.editorPanel);
   }

   public TradeEditorScreen(TradeDefinition trade) {
      this.editorPanel = new TradeEditorPanel(this, trade, "Edit");
      this.getPanels()
         .add(this.editorPanel);
   }

   @Override
   public void renderContents(
      GuiGraphics graphics, PoseStack poseStack, int mouseX, int mouseY, float partialTick
   ) {
      GuiDrawUtils.flush();
      if (this.tooltipStack != null) {
         graphics.setTooltipForNextFrame(
            ClientAccess.mioMinecraft.font,
            this.tooltipStack,
            mouseX,
            mouseY
         );
      }

      this.tooltipStack = null;
   }

   public void setTooltipStack(ItemStack stack) {
      this.tooltipStack = stack;
   }

}
