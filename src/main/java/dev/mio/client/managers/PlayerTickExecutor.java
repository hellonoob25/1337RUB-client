/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.managers;

import dev.mio.client.access.LocalPlayerTickAccess;

import dev.mio.client.ClientAccess;

import dev.mio.mixin.LivingEntityAccessor;
import net.minecraft.world.phys.Vec3;

public final class PlayerTickExecutor implements ClientAccess {
   private static boolean runningExtraTick;
   private PlayerTickExecutor() {
   }

   public static boolean isRunningExtraTick() {
      return runningExtraTick;
   }

   public static void runExtraTick() {
      runningExtraTick = true;
      int useItemRemainingTicks = ClientAccess.mioMinecraft.player.getUseItemRemainingTicks();
      float moveDistance = ClientAccess.mioMinecraft.player.moveDist;
      float walkAnimationSpeed = ClientAccess.mioMinecraft.player.walkAnimation.speed();
      float walkDistance = ClientAccess.mioMinecraft.player.avatarState().walkDist;
      float previousWalkDistance = ClientAccess.mioMinecraft.player.avatarState().walkDistO;
      float verticalBob = ClientAccess.mioMinecraft.player.yBob;
      float previousVerticalBob = ClientAccess.mioMinecraft.player.yBobO;
      float horizontalBob = ClientAccess.mioMinecraft.player.xBob;
      float previousHorizontalBob = ClientAccess.mioMinecraft.player.xBobO;
      Vec3 previousPosition = new Vec3(
         ClientAccess.mioMinecraft.player.xo,
         ClientAccess.mioMinecraft.player.yo,
         ClientAccess.mioMinecraft.player.zo
      );
      int attackStrengthTicks = ClientAccess.mioMinecraft.player.attackStrengthTicker;
      int swingTime = ClientAccess.mioMinecraft.player.swingTime;
      float previousAttackAnimation = ClientAccess.mioMinecraft.player.oAttackAnim;
      float attackAnimation = ClientAccess.mioMinecraft.player.attackAnim;
      LocalPlayerTickAccess baseTickPlayer = (LocalPlayerTickAccess)ClientAccess.mioMinecraft.player;
      baseTickPlayer.superTick();
      LocalPlayerTickAccess eventResetPlayer = (LocalPlayerTickAccess)ClientAccess.mioMinecraft.player;
      eventResetPlayer.resetEvent();
      ClientAccess.mioMinecraft.player.attackStrengthTicker = attackStrengthTicks;
      ((LivingEntityAccessor)ClientAccess.mioMinecraft.player)
         .setItemUseTimeLeft(useItemRemainingTicks);
      ClientAccess.mioMinecraft.player.moveDist = moveDistance;
      ClientAccess.mioMinecraft.player.walkAnimation.setSpeed(walkAnimationSpeed);
      ClientAccess.mioMinecraft.player.avatarState().walkDist = walkDistance;
      ClientAccess.mioMinecraft.player.avatarState().walkDistO = previousWalkDistance;
      ClientAccess.mioMinecraft.player.yBob = verticalBob;
      ClientAccess.mioMinecraft.player.yBobO = previousVerticalBob;
      ClientAccess.mioMinecraft.player.xBob = horizontalBob;
      ClientAccess.mioMinecraft.player.xBobO = previousHorizontalBob;
      ClientAccess.mioMinecraft.player.swingTime = swingTime;
      ClientAccess.mioMinecraft.player.oAttackAnim = previousAttackAnimation;
      ClientAccess.mioMinecraft.player.attackAnim = attackAnimation;
      LocalPlayerTickAccess movementPacketPlayer = (LocalPlayerTickAccess)ClientAccess.mioMinecraft.player;
      movementPacketPlayer.sendMovementPacketsWrapper();
      LocalPlayerTickAccess rotationResetPlayer = (LocalPlayerTickAccess)ClientAccess.mioMinecraft.player;
      rotationResetPlayer.resetRotations();
      ClientAccess.mioMinecraft.player.xo = previousPosition.x;
      ClientAccess.mioMinecraft.player.yo = previousPosition.y;
      ClientAccess.mioMinecraft.player.zo = previousPosition.z;
      runningExtraTick = false;
   }

}
