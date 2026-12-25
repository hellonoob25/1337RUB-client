/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.movement;

import dev.mio.client.ClientAccess;
import dev.mio.client.events.EventHandler;
import dev.mio.client.events.LocalPlayerSendPositionEvent;
import dev.mio.client.managers.RotationManager;
import dev.mio.client.utils.network.PacketSender;
import dev.mio.client.settings.SettingLabelCondition;
import dev.mio.client.events.EventStage;
import dev.mio.client.managers.ModuleRegistry;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.modules.client.AntiCheatModule;
import dev.mio.client.settings.BooleanSetting;
import dev.mio.client.settings.NumberSetting;
import dev.mio.client.settings.Setting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.phys.AABB;

public class FastClimbModule extends Module {
   private static AntiCheatModule antiCheatModule;
   public final Setting<Float> speedSetting;
   public final Setting<Boolean> airborneSetting;
   private boolean climbableWhenGrounded;

   public boolean canFastClimb() {
      if (!this.isToggled()) {
         return false;
      }
      return this.airborneSetting.getValue() || this.climbableWhenGrounded;
   }

   private boolean isClimbableAtPlayer(BlockPos position) {
      return ClientAccess.mioMinecraft.level.getBlockState(position).is(BlockTags.CLIMBABLE)
         && BlockPos.containing(ClientAccess.mioMinecraft.player.position()).equals(position);
   }

   private void updateGroundedClimbable() {
      if (!ClientAccess.mioMinecraft.player.onGround()) {
         return;
      }
      boolean foundClimbable = false;
      AABB bounds = ClientAccess.mioMinecraft.player.getBoundingBox().inflate(0.1D);
      for (BlockPos position : BlockPos.betweenClosed(bounds)) {
         if (this.isClimbableAtPlayer(position)) {
            foundClimbable = true;
            break;
         }
      }
      this.climbableWhenGrounded = foundClimbable;
   }

   @EventHandler
   private void onSendPosition(LocalPlayerSendPositionEvent event) {
      if (EventStage.Pre == event.getStage()) {
         this.updateGroundedClimbable();
      }
      if (event.getStage() == EventStage.Post) {
         return;
      }
      if (!RotationManager.isMovementSyncEnabled()) {
         return;
      }
      if (!this.canFastClimb()) {
         return;
      }
      AABB scanBounds = ClientAccess.mioMinecraft.player.getBoundingBox().inflate(0.1D);
      BlockPos.betweenClosedStream(scanBounds)
         .map(BlockPos::immutable)
         .filter(this::isClimbableAtPlayer)
         .forEach(position -> {
            if (!antiCheatModule.is2b2tEnabled()) {
               PacketSender.sendPlayerAction(Action.ABORT_DESTROY_BLOCK, position, Direction.UP);
            }
            PacketSender.sendPlayerAction(Action.STOP_DESTROY_BLOCK, position, Direction.UP);
         });
   }
   public static void bindModules(ModuleRegistry modules) {
      antiCheatModule = (AntiCheatModule)modules.getModule(AntiCheatModule.class);
   }

   public FastClimbModule() {
      super("FastClimb", "Makes you climb faster.", ModuleCategory.MOVEMENT, new String[0]);
      this.speedSetting = this.add(new NumberSetting<>("Speed", 0.2F, 0.0F, 1.0F));
      this.airborneSetting = this.add(new BooleanSetting("Airborne", true));
      this.speedSetting.setBoundaryLabel("Ignore", SettingLabelCondition.MIN);
   }
}
