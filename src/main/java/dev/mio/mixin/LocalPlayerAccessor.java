/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(LocalPlayer.class)
public interface LocalPlayerAccessor {
   @Accessor("lastOnGround")
   boolean lastOnGround();

   @Accessor("yRotLast")
   float lastYaw();

   @Invoker("modifyInput")
   Vec2 mio$applyMovementSpeedFactors(Vec2 input);

   @Accessor("positionReminder")
   void mio$setTicksSinceLastPositionPacketSent(int positionReminder);

   @Accessor("positionReminder")
   int mio$getTicksSinceLastPositionPacketSent();

   @Accessor("lastSentInput")
   void mio$setLastPlayerInput(Input lastSentInput);

   @Accessor("wasSprinting")
   void mio$setLastSprinting(boolean wasSprinting);
}
