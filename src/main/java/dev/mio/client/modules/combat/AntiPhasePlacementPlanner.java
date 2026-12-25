/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import net.minecraft.world.entity.player.Player;

public interface AntiPhasePlacementPlanner {
   AntiPhasePlacement findPlacement(Player target);
}
