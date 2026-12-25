/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import net.minecraft.client.multiplayer.resolver.AddressCheck;
import net.minecraft.client.multiplayer.resolver.ResolvedServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AddressCheck.class)
public interface AddressCheckMixin {
   @Inject(method = "createFromService", at = @At("HEAD"), cancellable = true)
   private static void returnPermissiveAddressCheck(CallbackInfoReturnable<AddressCheck> callback) {
      callback.setReturnValue(new AddressCheck() {

         @Override
         public boolean isAllowed(ResolvedServerAddress address) {
            return true;
         }

         @Override
         public boolean isAllowed(ServerAddress address) {
            return true;
         }
      });
   }
}
