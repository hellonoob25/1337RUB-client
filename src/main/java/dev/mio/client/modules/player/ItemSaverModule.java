/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.player;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.EventHandler;
import dev.mio.client.events.MultiPlayerGameModeStartDestroyBlockEvent;
import dev.mio.client.utils.inventory.InventoryUtils;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class ItemSaverModule extends Module {
   public static boolean isSafeToUse(ItemStack stack) {
      if (stack.isEmpty() || !stack.isDamageableItem() || stack.has(DataComponents.EQUIPPABLE) || stack.is(Items.ELYTRA)) {
         return true;
      }
      return InventoryUtils.getDurabilityPercent(stack) > 5.0F;
   }

   @EventHandler
   private void onMultiPlayerGameModeStartDestroyBlockEvent(MultiPlayerGameModeStartDestroyBlockEvent event) {
      Inventory inventory = ClientAccess.mioMinecraft.player.getInventory();
      int selectedSlot = inventory.getSelectedSlot();
      if (!isSafeToUse(inventory.getItem(selectedSlot))) {
         InventoryUtils.selectHotbarSlotForPlacement(selectedSlot == 8 ? selectedSlot - 1 : selectedSlot + 1);
         event.cancel();
      }
   }

   public ItemSaverModule() {
      super("ItemSaver", "Prevents your tools from breaking.", ModuleCategory.PLAYER, new String[0]);
   }
}
