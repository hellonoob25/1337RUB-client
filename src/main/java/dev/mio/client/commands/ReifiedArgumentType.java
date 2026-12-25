/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.commands;

import com.mojang.brigadier.arguments.ArgumentType;

public interface ReifiedArgumentType extends ArgumentType {
   Class getReifiedType();
}
