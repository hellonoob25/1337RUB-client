/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client;

import dev.mio.client.gui.screens.ClickGuiScreen;
import dev.mio.client.gui.screens.HudEditorScreen;
import dev.mio.client.integrations.baritone.BaritoneBridge;
import dev.mio.client.integrations.xaero.WaypointAdapter;
import dev.mio.client.managers.AliasRegistry;
import dev.mio.client.managers.AutoPresetRegistry;
import dev.mio.client.managers.BlockColorRegistry;
import dev.mio.client.managers.ChatFilterRegistry;
import dev.mio.client.managers.CommandRegistry;
import dev.mio.client.managers.ConfigurationManager;
import dev.mio.client.managers.CrystalInteractionManager;
import dev.mio.client.managers.GlintRegistry;
import dev.mio.client.managers.HoleManager;
import dev.mio.client.managers.HudModuleRegistry;
import dev.mio.client.managers.InputOverrideManager;
import dev.mio.client.managers.InventoryStateManager;
import dev.mio.client.managers.KitRegistry;
import dev.mio.client.managers.MacroRegistry;
import dev.mio.client.managers.ModuleRegistry;
import dev.mio.client.managers.MovementPredictionManager;
import dev.mio.client.managers.RotationManager;
import dev.mio.client.managers.ServerStateManager;
import dev.mio.client.managers.ShaderRegistry;
import dev.mio.client.managers.SocialRegistry;
import dev.mio.client.managers.SoundManager;
import dev.mio.client.managers.StashRegistry;
import dev.mio.client.managers.SwingInteractionManager;
import dev.mio.client.managers.TaskScheduler;
import dev.mio.client.managers.TickRateController;
import dev.mio.client.managers.TradeRegistry;
import dev.mio.client.managers.WaypointRegistry;
import dev.mio.client.managers.WebhookManager;
import dev.mio.client.managers.WorldStateManager;
import dev.mio.client.modules.Module;
import dev.mio.client.render.FeatureBoxRenderer;
import dev.mio.client.render.text.LanguageTable;
import dev.mio.client.utils.FrameTiming;
import dev.mio.client.utils.combat.TotemPopTracker;
import dev.mio.client.utils.entity.PlayerStateTracker;
import dev.mio.client.utils.movement.MovementSpeedTracker;
import dev.mio.client.utils.world.BlockBreakTracker;
import dev.mio.client.utils.world.MapDataCache;
import java.util.Objects;

public final class ClientContext {
   public static TickRateController tickRateController;
   public static ConfigurationManager configurationManager;
   public static RotationManager rotationManager;
   public static volatile ModuleRegistry moduleRegistry;
   public static CommandRegistry commandRegistry;
   public static FrameTiming frameTiming;
   public static ServerStateManager serverStateManager;
   public static SocialRegistry socialRegistry;
   public static WaypointRegistry waypointRegistry;
   public static HoleManager holeManager;
   public static SoundManager soundManager;
   public static MacroRegistry macroRegistry;
   public static InventoryStateManager inventoryStateManager;
   public static MovementPredictionManager movementPredictionManager;
   public static TotemPopTracker totemPopTracker;
   public static MovementSpeedTracker movementSpeedTracker;
   public static PlayerStateTracker playerStateTracker;
   public static FeatureBoxRenderer featureBoxRenderer;
   public static TickRateController.PlayerTicks playerTickController;
   public static StashRegistry stashRegistry;
   public static TaskScheduler taskScheduler;
   public static HudModuleRegistry hudModuleRegistry;
   public static WebhookManager webhookManager;
   public static WorldStateManager worldStateManager;
   public static CrystalInteractionManager crystalInteractionManager;
   public static MapDataCache mapDataCache;
   public static KitRegistry kitRegistry;
   public static AliasRegistry aliasRegistry;
   public static ChatFilterRegistry chatFilterRegistry;
   public static GlintRegistry glintRegistry;
   public static BlockBreakTracker blockBreakTracker;
   public static ShaderRegistry shaderRegistry;
   public static TradeRegistry tradeRegistry;
   public static BlockColorRegistry blockColorRegistry;
   public static AutoPresetRegistry autoPresetRegistry;
   public static InputOverrideManager inputOverrides;
   public static LanguageTable languageTable;
   public static SwingInteractionManager swingManager;
   public static BaritoneBridge baritoneBridge;
   public static WaypointAdapter waypointAdapter;
   public static ClickGuiScreen clickGui;
   private static HudEditorScreen hudEditor;

   private ClientContext() {
   }

   public static <T extends Module> T getModule(Class<T> moduleType) {
      Objects.requireNonNull(moduleType, "Module type");
      ModuleRegistry registry = moduleRegistry;
      return registry == null ? null : moduleType.cast(registry.getModule(moduleType));
   }

   public static ClickGuiScreen getClickGui() {
      if (clickGui == null) {
         clickGui = new ClickGuiScreen();
      }

      return clickGui;
   }

   public static HudEditorScreen getHudEditor() {
      if (hudEditor == null) {
         hudEditor = new HudEditorScreen();
      }

      return hudEditor;
   }
}
