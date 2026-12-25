/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import baritone.api.pathing.goals.GoalBlock;
import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.utils.world.WorldUtils;
import dev.mio.client.modules.player.FreecamModule;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Pseudo
@Mixin(targets = "baritone/command/defaults/ComeCommand", remap = false)
public class BaritoneComeCommandMixin {
   private static final FreecamModule freecam = ClientContext.getModule(FreecamModule.class);

   @ModifyArgs(
      method = "execute",
      at = @At(value = "INVOKE", target = "Lbaritone/api/process/ICustomGoalProcess;setGoalAndPath(Lbaritone/api/pathing/goals/Goal;)V"),
      remap = false
   )
   private void useFreecamGoal(Args args) {
      if (freecam.isToggled()) {
         BlockPos cameraPosition = ClientAccess.mioMinecraft.gameRenderer.getMainCamera().blockPosition();
         if (WorldUtils.isAir(cameraPosition)
            && WorldUtils.isAir(cameraPosition.below())
            && !WorldUtils.isAir(cameraPosition.below(2))) {
            args.set(0, new GoalBlock(cameraPosition.below()));
         } else {
            args.set(0, new GoalBlock(cameraPosition));
         }
      }
   }
}
