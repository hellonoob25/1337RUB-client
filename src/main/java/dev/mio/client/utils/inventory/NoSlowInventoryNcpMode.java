/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.utils.inventory;

import dev.mio.client.events.EventStage;
import dev.mio.client.utils.entity.PlayerStateTracker;
import dev.mio.client.utils.movement.MovementPhysics;
import dev.mio.client.utils.network.PacketSender;

import dev.mio.client.utils.ElapsedTimer;
import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.events.PacketEvent;
import dev.mio.client.events.InventoryActionEvent;
import dev.mio.client.events.LocalPlayerPreTickEvent;
import dev.mio.client.managers.ModuleRegistry;
import dev.mio.client.modules.exploit.MultiTaskModule;
import dev.mio.client.modules.movement.NoSlowModule;
import dev.mio.client.settings.options.MultiTaskModeChoice;
import dev.mio.client.settings.options.NoSlowModeChoice;

import dev.mio.mixin.ServerboundMovePlayerPacketAccessor;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;

public class NoSlowInventoryNcpMode extends NoSlowInventoryMode {
   private static MultiTaskModule multiTask;
   private final ElapsedTimer airborneTimer = new ElapsedTimer();
   private boolean groundSpoofPending;
   private boolean positionOffsetSent;

   public NoSlowInventoryNcpMode(NoSlowModule noSlow) {
      super(noSlow);
   }

   static {
      multiTask = (MultiTaskModule)ClientContext.getModule(MultiTaskModule.class);
   }

   @Override
   public void onInventoryAction(InventoryActionEvent event) {
      Boolean guiMoveEnabled = this.noSlow.guiMoveSetting.getValue();
      if (!guiMoveEnabled) return;
      NoSlowModule guiModule = this.noSlow;
      if (!guiModule.isGuiMoveAllowed()) return;
      if (event.getStage() == EventStage.Pre) {
         boolean releaseItem = true;
         if (multiTask.getMode() == MultiTaskModeChoice.ALL) {
            releaseItem = this.noSlow.modeSetting.getValue() == NoSlowModeChoice.CONSTANTIAM;
         }
         if (releaseItem && !this.noSlow.releasedUsingItemThisTick) {
            MultiPlayerGameMode gameMode = ClientAccess.mioMinecraft.gameMode;
            LocalPlayer releasePlayer = ClientAccess.mioMinecraft.player;
            gameMode.releaseUsingItem(releasePlayer);
            this.noSlow.releasedUsingItemThisTick = true;
         }
         if (!MovementPhysics.isLocalPlayerMoving()) return;
         if (ClientContext.playerStateTracker.getGroundedTicks() > 1 && !this.positionOffsetSent) {
            double x = ClientAccess.mioMinecraft.player.getX();
            double offsetY = ClientAccess.mioMinecraft.player.getY() + 0.0626D;
            double z = ClientAccess.mioMinecraft.player.getZ();
            PacketSender.sendPosition(x, offsetY, z, false);
            this.positionOffsetSent = true;
            this.groundSpoofPending = true;
         }
         LocalPlayer sprintPlayer = ClientAccess.mioMinecraft.player;
         if (sprintPlayer.isSprinting()) {
            ServerboundPlayerCommandPacket stopSprinting = new ServerboundPlayerCommandPacket(ClientAccess.mioMinecraft.player, Action.STOP_SPRINTING);
            PacketSender.send(stopSprinting);
         }
         LocalPlayer shiftPlayer = ClientAccess.mioMinecraft.player;
         if (shiftPlayer.isShiftKeyDown()) {
            PlayerStateTracker shiftState = ClientContext.playerStateTracker;
            shiftState.setSneaking(false);
         }
      } else if (event.getStage() == EventStage.Post && MovementPhysics.isLocalPlayerMoving()) {
         LocalPlayer sprintPlayer = ClientAccess.mioMinecraft.player;
         if (sprintPlayer.isSprinting()) {
            ServerboundPlayerCommandPacket startSprinting = new ServerboundPlayerCommandPacket(ClientAccess.mioMinecraft.player, Action.START_SPRINTING);
            PacketSender.send(startSprinting);
         }
         LocalPlayer shiftPlayer = ClientAccess.mioMinecraft.player;
         if (shiftPlayer.isShiftKeyDown()) {
            PlayerStateTracker shiftState = ClientContext.playerStateTracker;
            shiftState.setSneaking(true);
         }
      }
   }

   @Override
   public void onTickStart(LocalPlayerPreTickEvent event) {
      LocalPlayer groundPlayer = ClientAccess.mioMinecraft.player;
      if (!groundPlayer.onGround()) {
         this.airborneTimer.reset();
      }
      this.positionOffsetSent = false;
   }

   @Override
   public void onPacketSend(PacketEvent.Send event) {
      if (!(event.getPacket() instanceof ServerboundMovePlayerPacket packet)) return;
      ServerboundMovePlayerPacketAccessor accessor = (ServerboundMovePlayerPacketAccessor)packet;
      Boolean guiMoveEnabled = this.noSlow.guiMoveSetting.getValue();
      if (!guiMoveEnabled || !this.groundSpoofPending) return;
      if (ClientAccess.mioMinecraft.player.isHandsBusy()) return;
      LocalPlayer groundPlayer = ClientAccess.mioMinecraft.player;
      if (!groundPlayer.onGround()) return;
      ElapsedTimer timer = this.airborneTimer;
      if (!timer.hasElapsed(200L)) return;
      if (ClientAccess.mioMinecraft.player.isFallFlying()) return;
      accessor.setOnGround(false);
      this.groundSpoofPending = false;
   }

   public static void bindReferencedModules(ModuleRegistry registry) {
      multiTask = (MultiTaskModule)registry.getModule(
         MultiTaskModule.class
      );
   }
}
