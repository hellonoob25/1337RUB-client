/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.gui.components;

import net.minecraft.resources.ResourceKey;

public record EnchantmentListEntry(
   ResourceKey enchantmentKey,
   int level,
   String name
) {}
