/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.EventHandler;
import dev.mio.client.events.MinecraftRunTickEvent;
import dev.mio.client.utils.ElapsedTimer;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;

import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;

public class NoHitDelayModule extends Module {
   private final ElapsedTimer useKeyTimer = new ElapsedTimer();
   private boolean wasUseKeyDown;

   @EventHandler
   private void onClientTick(MinecraftRunTickEvent event) {
      KeyMapping useKey = ClientAccess.mioMinecraft.options.keyUse;
      boolean useKeyDown = useKey.isDown();
      if (useKeyDown && !this.wasUseKeyDown) {
         this.useKeyTimer.reset();
      }

      this.wasUseKeyDown = useKeyDown;
   }

   public boolean hasUseKeyDelayElapsed() {
      ItemStack offhandStack = ClientAccess.mioMinecraft.player.getOffhandItem();
      KeyMapping useKey = ClientAccess.mioMinecraft.options.keyUse;
      if (!useKey.isDown()) {
         return false;
      }

      Item crossbowItem = Items.CROSSBOW;

      if (offhandStack.is(crossbowItem)) {
         return false;
      }

      int delayMillis = 25;
      DataComponentType<?> foodComponent = DataComponents.FOOD;

      if (offhandStack.has(foodComponent) || offhandStack.getItem() instanceof PotionItem) {
         delayMillis = 50;
      }

      long requiredDelayMillis = delayMillis;

      return this.useKeyTimer.hasElapsed(requiredDelayMillis);
   }

   public NoHitDelayModule() {
      super("NoHitDelay", "Removes the weapon attack delay. \n" + String.valueOf(ChatFormatting.RED)
         + "Only works on pre 1.9 servers.", ModuleCategory.COMBAT, new String[0]);
   }
}
