/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui.registry;

import dev.mio.client.ClientAccess;
import dev.mio.client.gui.panels.Panel;

class RegistryListPanel extends Panel {

   public RegistryListPanel(String title) {
      super(title);
   }

   @Override
   protected int getHeightLimit() {
      return ClientAccess.mioMinecraft.getWindow().getGuiScaledHeight() / 2 + 10;
   }

}
