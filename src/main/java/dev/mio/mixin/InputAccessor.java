/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Input.class)
public interface InputAccessor {
   @Mutable
   @Accessor("shift")
   void mio$setSneak(boolean shift);

   @Mutable
   @Accessor("sprint")
   void mio$setSprint(boolean sprint);

   @Mutable
   @Accessor("jump")
   void mio$setJump(boolean jump);

   @Mutable
   @Accessor("forward")
   void mio$setForward(boolean forward);

   @Mutable
   @Accessor("backward")
   void mio$setBack(boolean backward);

   @Mutable
   @Accessor("left")
   void mio$setLeft(boolean left);

   @Mutable
   @Accessor("right")
   void mio$setRight(boolean right);
}
