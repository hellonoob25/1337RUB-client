/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.client;

import dev.mio.client.ClientContext;
import dev.mio.client.managers.ModuleRegistry;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.modules.PermanentModule;
import dev.mio.client.modules.render.SearchModule;
import dev.mio.client.settings.ColorSetting;
import dev.mio.client.settings.EnumSetting;
import dev.mio.client.settings.NumberSetting;
import dev.mio.client.settings.Setting;
import dev.mio.client.settings.options.ColorsSchemeChoice;

import java.awt.Color;

public class ColorsModule extends PermanentModule {
   private static SearchModule searchModule;
   private final Setting<Float> rainbowSpeedSetting;
   public final Setting<Color> themeColorSetting;
   public final Setting<Color> friendColorSetting;
   public final Setting<Color> enemyColorSetting;
   public final Setting<ColorsSchemeChoice> schemeSetting;

   public float getRainbowPeriod() {
      return 1.0F / this.rainbowSpeedSetting.getValue();
   }

   static {
      searchModule = ClientContext.getModule(SearchModule.class);
   }

   public static void bindSearchModule(ModuleRegistry registry) {
      searchModule = (SearchModule)registry.getModule(SearchModule.class);
   }

   public ColorsModule() {
      super("Colors", "Manages the client's color system.", ModuleCategory.CLIENT, new String[0]);
      this.rainbowSpeedSetting = this.add(new NumberSetting<>("RainbowSpeed", 1.0F, 0.1F, 10.0F));
      this.themeColorSetting = this.add(new ColorSetting("ThemeColor", new Color(-3697420, true)));
      this.friendColorSetting = this.add(new ColorSetting("FriendColor", new Color(-16711681, true)));
      this.enemyColorSetting = this.add(new ColorSetting("EnemyColor", new Color(-4980736, true)));
      this.schemeSetting = this.add(new EnumSetting<>("Scheme", ColorsSchemeChoice.NORMAL));
      this.schemeSetting.setChangeCallback(() -> {
         if (searchModule.isToggled()) searchModule.restartSearch();
      });
   }
}
