/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import dev.mio.client.managers.ModuleRegistry;
import net.minecraft.world.level.block.WebBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(WebBlock.class)
public interface WebBlockModuleBindings {
   @Invoker(value = "mio$bindWebBlockModules", remap = false)
   static void bind(ModuleRegistry registry) {
      throw new AssertionError("Mixin invoker was not applied");
   }
}
