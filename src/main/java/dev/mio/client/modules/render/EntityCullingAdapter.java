/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.render;

import dev.tr7zw.entityculling.EntityCullingModBase;
import dev.tr7zw.entityculling.versionless.EntityCullingVersionlessBase;

public class EntityCullingAdapter {
   public boolean isTickCullingEnabled() {
      return EntityCullingModBase.instance.config.tickCulling;
   }

   public boolean isCullingEnabled() {
      return EntityCullingVersionlessBase.enabled;
   }

   public void setCullingEnabled(boolean enabled) {
      EntityCullingVersionlessBase.enabled = enabled;
   }

   public void setTickCullingEnabled(boolean enabled) {
      EntityCullingModBase.instance.config.tickCulling = enabled;
   }
}
