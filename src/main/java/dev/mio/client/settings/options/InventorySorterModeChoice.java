/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.utils.inventory.InventorySortStrategy;
import dev.mio.client.settings.NamedEntry;

public enum InventorySorterModeChoice implements NamedEntry {
   TYPE("Type", ComparatorInventorySortStrategy.BY_TYPE),
   NAME("Name", ComparatorInventorySortStrategy.BY_NAME),
   KIT("Kit", KitInventorySortStrategy.INSTANCE);

   private final String displayName;
   private final InventorySortStrategy strategy;

   @Override
   public String getName() {
      return this.displayName;
   }

   InventorySorterModeChoice(String displayName, InventorySortStrategy strategy) {
      this.displayName = displayName;
      this.strategy = strategy;
   }

   public InventorySortStrategy getStrategy() {
      return this.strategy;
   }
}
