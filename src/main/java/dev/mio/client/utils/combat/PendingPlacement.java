/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.combat;

import net.minecraft.world.level.block.Block;

public record PendingPlacement(long createdAtMillis, Block block) {
}
