/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.combat;

import dev.mio.client.utils.inventory.InventoryUtils;
import dev.mio.client.utils.network.InteractPacketUtils;
import dev.mio.client.utils.world.BlockInteractionUtils;


import dev.mio.client.ClientAccess;
import dev.mio.client.events.EventHandler;
import dev.mio.client.events.LocalPlayerPreTickEvent;
import dev.mio.client.events.MultiPlayerGameModeUseItemOnEvent;
import dev.mio.client.events.PacketEvent;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.settings.BooleanSetting;
import dev.mio.client.settings.NumberSetting;
import dev.mio.client.settings.Setting;
import dev.mio.client.utils.ElapsedTimer;
import dev.mio.mixin.MinecraftAccessor;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class LegacyCrystalModule extends Module {
   private final Setting<Integer> delaySetting;
   private final Setting<Boolean> optimizerSetting;
   private final Map<BlockPos, Long> placementTimes;
   private final ElapsedTimer attackTimer;
   private long attackDelayMillis;

   public LegacyCrystalModule() {
      super("LegacyCrystal", "Legit auto crystal (crystal aura).", ModuleCategory.COMBAT, new String[0]);
      this.delaySetting = this.add(new NumberSetting<>("Delay", 150, 0, 250));
      this.optimizerSetting = this.add(new BooleanSetting("Optimizer", false));
      this.placementTimes = new HashMap<>();
      this.attackTimer = new ElapsedTimer();
      this.attackDelayMillis = 150L;
   }

   @EventHandler
   private void onLocalPlayerTick(LocalPlayerPreTickEvent event) {
      synchronized (this.placementTimes) {
         this.placementTimes.entrySet().removeIf(entry -> {
            Long placedAt = entry.getValue();
            long expiryTime = placedAt;
            expiryTime += 15000L;
            return expiryTime < System.currentTimeMillis();
         });
      }

      if (ClientAccess.mioMinecraft.hitResult instanceof EntityHitResult entityHit) {
         Entity entity = entityHit.getEntity();
         long delay = this.attackDelayMillis;

         if (this.attackTimer.hasElapsed(delay) && entity instanceof EndCrystal) {
            if (this.placementTimes.containsKey(entity.blockPosition().below())) {
               ((MinecraftAccessor)ClientAccess.mioMinecraft).attack();
               double randomDelay = Math.random();

               Integer maximumDelay = this.delaySetting.getValue();
               this.attackDelayMillis = (long)(randomDelay * maximumDelay.intValue());

               this.attackTimer.reset();
               return;
            }
         }
      }
   }

   @EventHandler
   private void onUseItemOn(MultiPlayerGameModeUseItemOnEvent event) {
      ClientLevel level = ClientAccess.mioMinecraft.level;
      BlockHitResult hit = event.getHitResult();

      BlockPos hitPosition = hit.getBlockPos();
      BlockPos abovePosition = hitPosition.above(2);

      BlockState aboveState = level.getBlockState(abovePosition);
      if (aboveState.isAir()) {
         BlockHitResult placementHit = event.getHitResult();
         BlockPos placementPosition = placementHit.getBlockPos();
         boolean canPlaceCrystal = BlockInteractionUtils.canPlaceCrystal(placementPosition, false, false, true, false, false, false);

         ItemStack mainHand = ClientAccess.mioMinecraft.player.getMainHandItem();
         DataComponentType<?> weaponComponent = DataComponents.WEAPON;

         if (mainHand.has(weaponComponent)) {
            Item item = canPlaceCrystal ? Items.END_CRYSTAL : Items.OBSIDIAN;

            int slot = InventoryUtils.findHotbarSlot(item);
            InventoryUtils.selectHotbarSlotForPlacement(slot);
         } else {
            ItemStack heldStack = ClientAccess.mioMinecraft.player.getMainHandItem();
            Item obsidian = Items.OBSIDIAN;

            if (heldStack.is(obsidian) && canPlaceCrystal) {
               Item crystal = Items.END_CRYSTAL;
               int slot = InventoryUtils.findHotbarSlot(crystal);
               InventoryUtils.selectHotbarSlot(slot);
            }
         }
      }
   }

   @EventHandler
   private void onPacketSend(PacketEvent.Send event) {
      if (event.getPacket() instanceof ServerboundUseItemOnPacket useItem) {
         LocalPlayer player = ClientAccess.mioMinecraft.player;

         InteractionHand hand = useItem.getHand();

         ItemStack heldStack = player.getItemInHand(hand);
         Item crystal = Items.END_CRYSTAL;

         if (heldStack.is(crystal)) {
            Map<BlockPos, Long> placements = this.placementTimes;
            BlockHitResult hit = useItem.getHitResult();

            BlockPos position = hit.getBlockPos();
            placements.compute(position, (ignoredKey, ignoredValue) -> System.currentTimeMillis());
         }
      }

      if (event.getPacket() instanceof ServerboundInteractPacket interaction) {
         if (this.optimizerSetting.getValue()) {
            if (InteractPacketUtils.getAction(interaction) == InteractPacketUtils.Action.ATTACK) {
               if (InteractPacketUtils.getEntity(interaction) instanceof EndCrystal) {
                  Entity crystal = InteractPacketUtils.getEntity(interaction);
                  RemovalReason reason = RemovalReason.KILLED;
                  crystal.setRemoved(reason);
               }
            }
         }
      }
   }
}
