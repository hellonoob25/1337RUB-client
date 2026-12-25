/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.commands;

import dev.mio.client.ClientAccess;

import net.minecraft.world.item.Item;

public interface ActionSwapStrategy extends ClientAccess {
   SwapSlots findSlots(Item[] items);

   void apply(SwapSlots slots);

   void undo(SwapSlots slots);
}
