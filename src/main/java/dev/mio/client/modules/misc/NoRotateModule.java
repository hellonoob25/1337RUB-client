/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.misc;


import dev.mio.client.ClientAccess;
import dev.mio.client.events.PacketEvent;
import dev.mio.client.events.EventHandler;
import dev.mio.client.utils.movement.MovementPhysics;
import dev.mio.client.managers.RotationManager;
import dev.mio.client.utils.entity.PlayerStateUtils;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.settings.EnumSetting;
import dev.mio.client.settings.NamedEntry;
import dev.mio.client.settings.Setting;

import dev.mio.mixin.PositionMoveRotationAccessor;
import dev.mio.mixin.ServerboundMovePlayerPacketAccessor;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;

public class NoRotateModule extends Module {
   private final Setting<InBlocksChoice> inBlocksSetting;
   private float spoofYaw;
   private float spoofPitch;
   private boolean spoofPending;

   private boolean isInsideBlockingShape() {
      LocalPlayer ladderPlayer = ClientAccess.mioMinecraft.player;
      if (ladderPlayer.isSuppressingSlidingDownLadder()) {
         return false;
      }
      LocalPlayer cobwebPlayer = ClientAccess.mioMinecraft.player;
      if (PlayerStateUtils.isInCobweb(cobwebPlayer)) {
         return false;
      }

      ClientLevel level = ClientAccess.mioMinecraft.level;
      LocalPlayer blockPlayer = ClientAccess.mioMinecraft.player;
      BlockPos blockPosition = blockPlayer.blockPosition();
      BlockState blockState = level.getBlockState(blockPosition);
      if (blockState.getBlock() instanceof FallingBlock) {
         return false;
      }

      ClientLevel collisionLevel = ClientAccess.mioMinecraft.level;
      BlockPos collisionPosition = BlockPos.ZERO;
      VoxelShape collisionShape = blockState.getCollisionShape(collisionLevel, collisionPosition);
      if (collisionShape.isEmpty()) {
         return false;
      }
      LocalPlayer heightPlayer = ClientAccess.mioMinecraft.player;
      double playerY = heightPlayer.getY();
      LocalPlayer floorPlayer = ClientAccess.mioMinecraft.player;
      double floorY = floorPlayer.getY();
      double heightWithinBlock = playerY - Math.floor(floorY);
      if (heightWithinBlock >= collisionShape.bounds().maxY) {
         return false;
      }
      AABB localShapeBounds = collisionShape.bounds();
      LocalPlayer positionPlayer = ClientAccess.mioMinecraft.player;
      BlockPos shapePosition = positionPlayer.blockPosition();
      AABB worldShapeBounds = localShapeBounds.move(shapePosition);
      LocalPlayer boundsPlayer = ClientAccess.mioMinecraft.player;
      AABB playerBounds = boundsPlayer.getBoundingBox();
      AABB inflatedPlayerBounds = playerBounds.inflate(-0.05D);
      return worldShapeBounds.intersects(inflatedPlayerBounds);
   }

   @EventHandler
   private void onPacketSend(
      PacketEvent.Send event
   ) {
      if (event.getPacket() instanceof ServerboundMovePlayerPacket movementPacket
         && this.spoofPending) {
         ServerboundMovePlayerPacketAccessor packetAccessor = (ServerboundMovePlayerPacketAccessor)movementPacket;
         packetAccessor.setYaw(this.spoofYaw);
         packetAccessor.setPitch(this.spoofPitch);
         this.spoofPending = false;
      }

      Setting<InBlocksChoice> inBlocksSettingSnapshot = this.inBlocksSetting;
      if (inBlocksSettingSnapshot.getValue() == NoRotateModule.InBlocksChoice.CANCEL
         && !MovementPhysics.isLocalPlayerMoving()
         && event.getPacket() instanceof ServerboundMovePlayerPacket
         && this.isInsideBlockingShape()) {
         event.cancel();
      }
   }

   @EventHandler
   private void onPacketReceive(
      PacketEvent.Receive event
   ) {
      if (!(event.getPacket() instanceof ClientboundPlayerPositionPacket positionPacket)) {
         return;
      }

      if (this.isWorldUnavailable()) {
         return;
      }
      int playerTicks = ClientAccess.mioMinecraft.player.tickCount;

      if (playerTicks <= (20)) {
         return;
      }
      Minecraft minecraft = ClientAccess.mioMinecraft;
      if (minecraft.isLocalServer()) {
         return;
      }

      LocalPlayer positionPlayer = ClientAccess.mioMinecraft.player;
      PositionMoveRotation playerPosition = PositionMoveRotation.of(positionPlayer);
      PositionMoveRotation serverChange = positionPacket.change();
      Set<Relative> relativeFlags = positionPacket.relatives();
      PositionMoveRotation absolutePosition = PositionMoveRotation.calculateAbsolute(playerPosition, serverChange, relativeFlags);
      LocalPlayer yawPlayer = ClientAccess.mioMinecraft.player;
      float preservedYaw = yawPlayer.getYRot();
      LocalPlayer pitchPlayer = ClientAccess.mioMinecraft.player;
      float preservedPitch = pitchPlayer.getXRot();
      if (positionPacket.relatives().contains(Relative.Y_ROT)) {
         preservedYaw = 0.0F;
      }

      if (positionPacket.relatives().contains(Relative.X_ROT)) {
         preservedPitch = 0.0F;
      }

      ((PositionMoveRotationAccessor)(Object)positionPacket.change()).mio$setYaw(preservedYaw);
      ((PositionMoveRotationAccessor)(Object)positionPacket.change()).mio$setPitch(preservedPitch);
      Setting<InBlocksChoice> inBlocksSettingSnapshot = this.inBlocksSetting;
      if (inBlocksSettingSnapshot.getValue() == NoRotateModule.InBlocksChoice.SPOOF
         || RotationManager.isMovementSyncEnabled()) {
         this.spoofYaw = absolutePosition.yRot();
         this.spoofPitch = absolutePosition.xRot();
         this.spoofPending = true;
      }
   }

   public NoRotateModule() {
      super("NoRotate", "Cancels the rotations server sets for you.", ModuleCategory.MISC, new String[0]);
      NoRotateModule.InBlocksChoice inBlocksDefault = NoRotateModule.InBlocksChoice.OFF;
      this.inBlocksSetting = this.add(new EnumSetting<>("InBlocks", inBlocksDefault));
   }

   enum InBlocksChoice implements NamedEntry {
      OFF("Off"),
      CANCEL("Cancel"),
      SPOOF("Spoof");

      private final String displayName;

      @Override
      public String getName() {
         return this.displayName;
      }

      InBlocksChoice(String displayName) {
         this.displayName = displayName;
      }
   }
}
