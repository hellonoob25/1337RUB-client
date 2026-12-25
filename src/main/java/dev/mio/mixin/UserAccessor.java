/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import java.util.UUID;
import net.minecraft.client.User;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(User.class)
public interface UserAccessor {
   @Mutable
   @Accessor("name")
   void setUsername(String name);

   @Mutable
   @Accessor("uuid")
   void setUuid(UUID uuid);
}
