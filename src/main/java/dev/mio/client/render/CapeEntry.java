/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.render;

import net.minecraft.resources.Identifier;

public record CapeEntry(
   String playerName,
   String textureFileName
) {

   public Identifier getTexture() {
      String texturePath = "capes/" + this.textureFileName;
      return Identifier.fromNamespaceAndPath("mio", texturePath);
   }
}
