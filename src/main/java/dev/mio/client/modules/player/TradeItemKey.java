/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.player;

import dev.mio.client.utils.inventory.TradeOfferSnapshot;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.trading.MerchantOffer;

public record TradeItemKey(
   Item costItem,
   Item resultItem
) {

   public static TradeItemKey fromOffer(MerchantOffer offer) {
      Item costItem = offer.getCostA().getItem();
      Item resultItem = offer.getResult().getItem();
      return new TradeItemKey(costItem, resultItem);
   }

   public static TradeItemKey fromCachedOffer(TradeOfferSnapshot offer) {
      return new TradeItemKey(offer.firstCost().getItem(), offer.result().getItem());
   }

}
