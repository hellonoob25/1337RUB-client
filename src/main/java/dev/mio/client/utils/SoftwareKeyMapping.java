/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils;

import net.minecraft.client.KeyMapping;

public class SoftwareKeyMapping extends KeyMapping {
    private boolean down;

    public SoftwareKeyMapping() {
        super("mio-wrapper-keybind", 0, Category.MISC);

        ALL.remove("mio-wrapper-keybind");
    }

    @Override
    public boolean isDown() {
        return down;
    }

    @Override
    public void setDown(boolean down) {
        this.down = down;
    }

}
