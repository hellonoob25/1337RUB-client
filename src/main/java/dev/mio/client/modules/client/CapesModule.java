/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.client;

import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.settings.EnumSetting;
import dev.mio.client.settings.NamedEntry;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.resources.Identifier;

public final class CapesModule extends Module {
   private final EnumSetting<Cape> capeSetting;

   public CapesModule() {
      super("Capes", "Displays a cape on your player.", ModuleCategory.CLIENT);
      this.capeSetting = this.add(new EnumSetting<>("Cape", Cape.ZIO));
   }

   public Texture getCapeTexture() {
      return this.capeSetting.getValue().texture;
   }

   private enum Cape implements NamedEntry {
      ZIO("Mio", "mio.png"),
      PEPSI("Pepsi", "pepsi.png"),
      TETRIS("Tetris", "tetris.png"),
      SUCKMY("SuckMy", "suckmy.png");

      private final String displayName;
      private final ResourceTexture texture;

      Cape(String displayName, String fileName) {
         this.displayName = displayName;
         Identifier textureId = Identifier.fromNamespaceAndPath("mio", "capes/" + fileName);
         this.texture = new ResourceTexture(textureId, textureId);
      }

      @Override
      public String getName() {
         return this.displayName;
      }
   }
}
