/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import dev.mio.client.utils.inventory.TradeDefinition;

public record TradePanelRequest(
   TradeDefinition trade,
   TradePanelMode mode
) {
   public static TradePanelRequest forCreate() {
      return new TradePanelRequest(null, TradePanelMode.CREATE);
   }

   public static TradePanelRequest forEdit(
      TradeDefinition selectedTrade
   ) {
      return new TradePanelRequest(selectedTrade, TradePanelMode.EDIT);
   }

}
