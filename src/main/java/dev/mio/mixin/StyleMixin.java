/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import dev.mio.client.render.TextColorSupplierAccess;
import dev.mio.client.render.DynamicColorStyle;
import java.util.function.Supplier;
import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Style.class)
public class StyleMixin implements DynamicColorStyle {
   @Unique
   @Override
   public Style mio$withColor(Supplier supplier) {
      Style style = (Style)(Object)this;
      if (style.getColor() != null) {
         ((TextColorSupplierAccess)(Object)style.getColor()).setSupplier(supplier);
      }

      return style;
   }
}
