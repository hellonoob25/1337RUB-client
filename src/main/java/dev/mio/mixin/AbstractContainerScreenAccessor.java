/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
   @Accessor("hoveredSlot")
   Slot mio$getFocusedSlot();

   @Accessor("leftPos")
   int getX();

   @Accessor("topPos")
   int getY();

   @Accessor("imageWidth")
   int getBgWidth();

   @Accessor("imageHeight")
   int getBgHeight();
}
