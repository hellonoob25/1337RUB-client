/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import dev.mio.client.access.OptionValueAccess;
import net.minecraft.client.OptionInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(OptionInstance.class)
public class OptionInstanceMixin implements OptionValueAccess {
   @Shadow
   Object value;

   @Override
   public void forceSetValue(Object newValue) {
      this.value = newValue;
   }
}
