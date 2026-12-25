/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import dev.mio.client.events.AbstractContainerScreenEvent;
import dev.mio.client.events.AbstractContainerScreenRenderTooltipEvent;
import dev.mio.client.modules.misc.ChestSearchBarModule;
import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.utils.inventory.ContainerTooltipComponent;
import dev.mio.client.access.TooltipComponentCapture;
import dev.mio.client.utils.KeyUtils;
import dev.mio.client.utils.inventory.ChestSearchController;
import dev.mio.client.modules.player.InventoryTweaksModule;
import dev.mio.client.modules.render.TooltipsModule;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.tooltip.DefaultTooltipPositioner;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(AbstractContainerScreen.class)
public class AbstractContainerScreenMixin implements ClientAccess {
   private static final ChestSearchBarModule mio$chestSearchBar = ClientContext.getModule(ChestSearchBarModule.class);
   private static final TooltipsModule mio$tooltips = ClientContext.getModule(TooltipsModule.class);
   private static final InventoryTweaksModule mio$inventoryTweaks = ClientContext.getModule(InventoryTweaksModule.class);
   @Shadow
   @Nullable
   protected Slot hoveredSlot;
   @Unique
   private int mio$mouseX;
   @Unique
   private int mio$mouseY;
   @Unique
   private int mio$tooltipX;
   @Unique
   private int mio$tooltipY;
   @Unique
   private Slot mio$cachedHoveredSlot;
   @Unique
   private MapItemSavedData mio$slotMapData;
   @Unique
   private int mio$slotMapId;
   @Unique
   private final AbstractContainerScreenEvent mio$containerScreenEvent = new AbstractContainerScreenEvent(
      (AbstractContainerScreen)(Object)this
   );

   @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
   public void mio$preventInventoryCloseDuringSearch(
      KeyEvent keyEvent, CallbackInfoReturnable<Boolean> callback
   ) {
      if (mio$chestSearchBar != null
         && mio$chestSearchBar.isToggled()
         && ChestSearchController.searchBox != null
         && ChestSearchController.searchBox.isFocused()
         && ClientAccess.mioMinecraft.options.keyInventory.matches(keyEvent)) {
         callback.setReturnValue(true);
      }
   }

   @Inject(method = "tick", at = @At("HEAD"))
   private void mio$runContainerTickCallback(CallbackInfo callback) {
      this.mio$containerScreenEvent
         .runTickCallback();
   }

   @Inject(method = "renderTooltip", at = @At("HEAD"))
   private void mio$postContainerScreenEvent(
      GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo callback
   ) {
      this.mio$containerScreenEvent
         .setGraphics(graphics);
      this.mio$containerScreenEvent
         .setMouseX(mouseX);
      this.mio$containerScreenEvent
         .setMouseY(mouseY);
      ClientAccess.eventBus.post(
         this.mio$containerScreenEvent
      );
   }

   @Inject(method = "renderContents", at = @At("HEAD"))
   private void mio$captureHoveredSlotAndMouse(
      GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback
   ) {
      if (!KeyUtils.isPhysicalKeyDown(342)) {
         this.mio$cachedHoveredSlot = this.hoveredSlot;
      }

      this.mio$mouseX = mouseX;
      this.mio$mouseY = mouseY;
   }

   @Inject(method = "getHoveredSlot", at = @At("HEAD"), cancellable = true)
   private void mio$useInspectedHoveredSlot(
      double mouseX, double mouseY, CallbackInfoReturnable<Slot> callback
   ) {
      if (this.mio$cachedHoveredSlot != null
         && mio$tooltips.shouldInspectContents(
            this.mio$cachedHoveredSlot.getItem()
         )) {
         callback.setReturnValue(this.mio$cachedHoveredSlot);
      }
   }

   @ModifyExpressionValue(method = "mouseClicked", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;hasClickedOutside(DDII)Z"))
   public boolean mio$keepInspectedClickInside(boolean originalInside) {
      return (this.mio$cachedHoveredSlot == null
         || !mio$tooltips.shouldInspectContents(this.mio$cachedHoveredSlot.getItem()))
         && originalInside;
   }

   @ModifyArgs(
      method = "mouseClicked",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ClickType;)V", ordinal = 1)
   )
   private void mio$useBundleInspectButton(Args arguments) {
      int mouseButton = arguments.<Integer>get(2);
      if (this.mio$cachedHoveredSlot != null
         && mio$tooltips.shouldInspectContents(
            this.mio$cachedHoveredSlot.getItem()
         )
         && mouseButton == 0
         && this.mio$cachedHoveredSlot
            .getItem()
            .is(ItemTags.BUNDLES)) {
         arguments.set(2, 1);
      }
   }

   @ModifyArgs(
      method = "mouseReleased",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ClickType;)V", ordinal = 9)
   )
   private void mio$swapBundleReleaseButton(Args arguments) {
      Slot slot = arguments.get(0);
      int mouseButton = arguments.<Integer>get(2);
      if (mio$inventoryTweaks.isToggled()
         && mio$inventoryTweaks.shouldSwapBundleClickButton(
            slot, mouseButton
         )) {
         arguments.set(
            2,
            mouseButton == 0 ? 1 : 0
         );
      }
   }

   @WrapWithCondition(
      method = "renderTooltip",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Ljava/util/List;Ljava/util/Optional;IILnet/minecraft/resources/Identifier;)V"
      )
   )
   private boolean mio$renderTooltipWithEvent(
      GuiGraphics graphics, Font font, List text, Optional image, int tooltipX, int tooltipY, Identifier background
   ) {
      if (this.mio$cachedHoveredSlot != null
         && mio$tooltips.shouldInspectContents(
            this.mio$cachedHoveredSlot.getItem()
         )) {
         tooltipX = this.mio$tooltipX;
         tooltipY = this.mio$tooltipY;
      } else {
         this.mio$tooltipX = tooltipX;
         this.mio$tooltipY = tooltipY;
      }

      List components = TooltipComponentCapture.captureComponents(graphics, text, image);
      AbstractContainerScreenRenderTooltipEvent event = new AbstractContainerScreenRenderTooltipEvent(
         (Screen)(Object)this,
         components,
         tooltipX,
         tooltipY,
         this.mio$mouseX,
         this.mio$mouseY
      );
      ClientAccess.eventBus
         .post(event);
      if (!event.isCancelled()) {
         ((GuiGraphicsAccessor)graphics)
            .drawTooltipsHook(
               font,
               event.getTooltipComponents(),
               tooltipX,
               tooltipY,
               DefaultTooltipPositioner.INSTANCE,
               null
            );
      }

      return false;
   }

   @Inject(method = "renderSlot", at = @At("HEAD"))
   private void mio$captureSlotMapData(
      GuiGraphics graphics, Slot slot, int mouseX, int mouseY, CallbackInfo callback
   ) {
      this.mio$slotMapData = null;
      ItemStack stack = slot.getItem();
      if (stack.is(Items.FILLED_MAP)) {
         int mapId = stack.getOrDefault(DataComponents.MAP_ID, new MapId(-1)).id();
         if (mapId != -1) {
            this.mio$slotMapId = mapId;
            this.mio$slotMapData = ClientContext.mapDataCache
               .getMapData(stack, mapId);
         }
      }
   }

   @WrapWithCondition(method = "renderSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderItem(Lnet/minecraft/world/item/ItemStack;III)V"))
   private boolean mio$shouldRenderSlotItem(
      GuiGraphics graphics, ItemStack stack, int itemX, int itemY, int seed
   ) {
      return !mio$tooltips.isToggled()
         || !mio$tooltips.mapOverlaySetting.getValue()
         || this.mio$slotMapData == null;
   }

   @WrapWithCondition(
      method = "renderSlot",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V")
   )
   private boolean mio$renderMapOverlay(
      GuiGraphics graphics, Font font, ItemStack stack, int itemX, int itemY, String countText, @Local(argsOnly = true) Slot slot
   ) {
      if (!mio$tooltips.isToggled() || !mio$tooltips.mapOverlaySetting.getValue() || this.mio$slotMapData == null) {
         return true;
      }
      ContainerTooltipComponent.renderMapOverlay(
         graphics,
         this.mio$slotMapData,
         this.mio$slotMapId,
         itemX,
         itemY
      );
      if (!KeyUtils.isPhysicalKeyDown(342)) {
         graphics.renderItemDecorations(font, stack, itemX, itemY);
      }

      return false;
   }
}
