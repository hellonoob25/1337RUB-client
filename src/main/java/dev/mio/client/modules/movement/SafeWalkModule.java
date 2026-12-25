/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.modules.movement;

import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.events.EventHandler;
import dev.mio.client.events.LocalPlayerTickEvent;
import dev.mio.client.events.PlayerIsStayingOnGroundSurfaceEvent;
import dev.mio.client.utils.entity.EntityUtils;
import dev.mio.client.modules.Module;
import dev.mio.client.modules.ModuleCategory;
import dev.mio.client.settings.BooleanSetting;
import dev.mio.client.settings.NumberSetting;
import dev.mio.client.settings.Setting;
import dev.mio.client.utils.ElapsedTimer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class SafeWalkModule extends Module {
    private final Setting<Boolean> sneakSetting;
    private final Setting<Integer> delaySetting;
    private final ElapsedTimer edgeDelayTimer;

    public SafeWalkModule() {
        super("SafeWalk", "Helps not to fall from blocks if you're bad.", ModuleCategory.MOVEMENT, new String[0]);
        BooleanSetting sneak = new BooleanSetting("Sneak", false);
        sneak.markVisibilityDependency();
        sneakSetting = add(sneak);

        NumberSetting<Integer> delay = new NumberSetting<>("Delay", 0, 0, 1000);
        delay.withUnit("ms");
        delaySetting = add(delay.dependsOn(sneakSetting));
        edgeDelayTimer = new ElapsedTimer();
    }

    @Override
    public void onDisable() {
        if (sneakSetting.getValue()) ClientAccess.mioMinecraft.options.keyShift.setDown(false);
    }

    @EventHandler
    private void onPlayerTick(LocalPlayerTickEvent event) {
        if (!sneakSetting.getValue()) return;


        BlockPos below = BlockPos.containing(ClientAccess.mioMinecraft.player.position().add(0.0, -0.1F, 0.0));
        BlockState block = ClientAccess.mioMinecraft.level.getBlockState(below);
        if (shouldSneakAtEdge(block)) {
            edgeDelayTimer.reset();
            ClientContext.inputOverrides.requestSneak(true);
        } else if (!edgeDelayTimer.hasElapsed((delaySetting.getValue()).longValue())) {
            ClientContext.inputOverrides.requestSneak(true);
        }
    }

    @EventHandler
    private void onGroundSurfaceQuery(PlayerIsStayingOnGroundSurfaceEvent event) {
        if (!ClientAccess.mioMinecraft.player.isSwimming()
                && !ClientAccess.mioMinecraft.player.isInLava()
                && !ClientAccess.mioMinecraft.player.isInWater()
                && !sneakSetting.getValue()) event.cancel();
    }

    private boolean shouldSneakAtEdge(BlockState block) {
        return EntityUtils.hasCollisionBelow(ClientAccess.mioMinecraft.player)
                && !ClientAccess.mioMinecraft.player.isInWater()
                && !ClientAccess.mioMinecraft.player.isInLava()
                && isUnsupportedBlock(block);
    }

    private boolean isUnsupportedBlock(BlockState block) {

        return block.is(Blocks.AIR) || block.getCollisionShape(ClientAccess.mioMinecraft.level, BlockPos.ZERO).isEmpty();
    }
}
