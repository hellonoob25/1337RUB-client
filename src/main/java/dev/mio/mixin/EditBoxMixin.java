/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.mio.client.utils.inventory.ChestSearchController;
import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EditBox.class)
public class EditBoxMixin {
   @ModifyExpressionValue(method = "renderWidget", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/EditBox;isBordered()Z", ordinal = 0))
   public boolean mio$hideSearchBoxBorder(boolean original) {
      EditBox editBox = (EditBox)(Object)this;
      return editBox == ChestSearchController.searchBox ? false : original;
   }
}
