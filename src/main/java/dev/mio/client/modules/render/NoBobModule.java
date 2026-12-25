/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.render;

import dev.mio.client.ClientAccess;

import dev.mio.client.events.EventHandler;
import dev.mio.client.events.LocalPlayerTickEvent;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.settings.NumberSetting;
import dev.mio.client.settings.Setting;
import net.minecraft.client.player.LocalPlayer;

public class NoBobModule extends Module {
    public final Setting<Float> multiplierSetting;

    public NoBobModule() {
        super("NoBob", "Modifies the bobbing animation.", ModuleCategory.RENDER, new String[0]);
        multiplierSetting = add(new NumberSetting<>("Multiplier", 0.0F, 0.0F, 1.0F));
    }

    @EventHandler
    private void onLocalPlayerTickEvent(LocalPlayerTickEvent event) {
        if (isWorldUnavailable()) return;

        Float multiplier = multiplierSetting.getValue();
        if (multiplier <= 0.0F) {
            LocalPlayer player = ClientAccess.mioMinecraft.player;
            player.avatarState().walkDist = 0.0F;
        }
    }
}
