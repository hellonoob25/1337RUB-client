/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.settings.options;

import dev.mio.client.ClientContext;
import dev.mio.client.utils.inventory.EnchantmentUtils;
import dev.mio.client.utils.entity.PlayerStateTracker;
import dev.mio.client.utils.entity.PlayerStateUtils;
import dev.mio.client.settings.NamedEntry;
import java.util.function.Predicate;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

public enum AuraMaceChoice implements NamedEntry {
   NONE("None", stack -> false),
   BREACH("Breach", stack -> {
      ResourceKey<Enchantment> enchantment = Enchantments.BREACH;
      return EnchantmentUtils.hasEnchantment(enchantment, stack);
   }),
   DENSITY("Density", stack -> {
      ResourceKey<Enchantment> enchantment = Enchantments.DENSITY;
      return EnchantmentUtils.hasEnchantment(enchantment, stack) && PlayerStateUtils.getTrackedFallDistance() > 3.0F;
   }),
   SMART("Smart", stack -> {
      if (!(PlayerStateUtils.getTrackedFallDistance() > 3.0F)) {
         PlayerStateTracker playerState = ClientContext.playerStateTracker;
         if (playerState.getGroundedTicks() > 1) {
            ResourceKey<Enchantment> enchantment = Enchantments.BREACH;
            return EnchantmentUtils.hasEnchantment(enchantment, stack);
         }
      }
      ResourceKey<Enchantment> enchantment = Enchantments.DENSITY;
      return EnchantmentUtils.hasEnchantment(enchantment, stack);
   });

   private final Predicate<ItemStack> predicate;
   private final String name;

   AuraMaceChoice(String name, Predicate<ItemStack> predicate) {
      this.predicate = predicate;
      this.name = name;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public boolean matches(ItemStack stack) {
      return this.predicate.test(stack);
   }
}
