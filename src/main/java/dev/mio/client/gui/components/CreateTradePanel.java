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
import dev.mio.client.gui.screens.TradeManagerScreen;
import dev.mio.client.gui.screens.TradeEditorScreen;
import dev.mio.client.gui.components.ActionButtonComponent;
import dev.mio.client.gui.CloseState;
import dev.mio.client.gui.components.StringSettingComponent;
import dev.mio.client.settings.Setting;
import dev.mio.client.settings.StringSetting;

public class CreateTradePanel extends Panel implements ClientAccess {
   private final StringSetting nameSetting = new StringSetting("Name", "");
   private final TradeManagerScreen managerScreen;

   public CreateTradePanel(TradeManagerScreen screen) {
      super("Trade");
      this.setX(
         this.getX()
            + this.getWidth()
            + 4
      );
      this.managerScreen = screen;
      this.registerChild(
         new StringSettingComponent(
            this,
            CloseState.ALWAYS_OPEN,
            this.nameSetting
         )
      );
      this.registerChild(
         new ActionButtonComponent(this, "Create", this::createTrade)
      );
   }

   private void createTrade() {
      if (!(this.nameSetting.getValue()).isBlank()) {
         TradeEditorScreen editorScreen = new TradeEditorScreen(
            this.nameSetting.getValue()
         );
         editorScreen.setParentScreen(
            this.managerScreen
         );
         ClientAccess.mioMinecraft.setScreen(editorScreen);
      }
   }

}
