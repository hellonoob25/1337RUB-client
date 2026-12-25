/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.player;

import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.item.Item;

record StackGroupKey(
   Item item,
   DataComponentMap components
) {

}
