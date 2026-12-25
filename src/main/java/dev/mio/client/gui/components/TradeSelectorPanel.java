/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui.components;

import dev.mio.client.gui.panels.Panel;
import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.gui.screens.ClientScreen;
import dev.mio.client.gui.CloseState;
import dev.mio.client.gui.components.StringSettingComponent;
import dev.mio.client.settings.StringSetting;

import com.mojang.blaze3d.vertex.PoseStack;

public abstract class TradeSelectorPanel<T> extends Panel implements ClientAccess {
   protected final TradeItemsComponent tradeItems;
   protected final StringSettingComponent searchInput;
   private final boolean fromSide;

   public TradeSelectorPanel(TradeItemsComponent tradeItems, boolean fromSide) {
      super(fromSide ? "From" : "To");
      StringSetting searchSetting = new StringSetting("Search", "");
      this.fromSide = fromSide;
      this.tradeItems = tradeItems;
      this.searchInput = new StringSettingComponent(
         this, CloseState.ALWAYS_OPEN, searchSetting
      );
      this.children
         .add(this.searchInput);
      this.disableHeightLimit();
   }

   protected abstract void applySelection(T selection);

   protected abstract T getSelection();

   @Override
   public void render(PoseStack poseStack, double mouseX, double mouseY) {
      super.render(poseStack, mouseX, mouseY);
      ClientScreen screen = (ClientScreen)ClientAccess.mioMinecraft.screen;
      if (!this.tradeItems
         .isSelectorOpen()) {
         ClientContext.taskScheduler
            .scheduleRotationTask(
               () -> screen.getPanels()
                  .remove(this),
               0
            );
      }
   }

   @Override
   public void mouseClicked(double mouseX, double mouseY, int button) {
      super.mouseClicked(mouseX, mouseY, button);
      T selection = this.getSelection();
      if (selection != null) {
         ClientScreen screen = (ClientScreen)ClientAccess.mioMinecraft.screen;
         ClientContext.taskScheduler
            .scheduleRotationTask(
               () -> {
                  screen.getPanels()
                     .remove(this);
                  this.applySelection(selection);
                  this.tradeItems
                     .closeSelector();
               },
               0
            );
      }
   }

   public boolean isFromSide() {
      return this.fromSide;
   }

}
