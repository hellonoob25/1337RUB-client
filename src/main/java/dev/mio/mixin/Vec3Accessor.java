/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Vec3.class)
public interface Vec3Accessor {
   @Mutable
   @Accessor("x")
   void setX(double x);

   @Mutable
   @Accessor("y")
   void setY(double y);

   @Mutable
   @Accessor("z")
   void setZ(double z);
}
