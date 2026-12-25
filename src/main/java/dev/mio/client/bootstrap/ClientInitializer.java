/*
 * Mio Client
 * Copyright (c) IMsbDEV
 * https://mioclient.me/
 * Telegram: https://t.me/IMsbDEV
 * Discord: dump3sb
 */

package dev.mio.client.bootstrap;

import dev.mio.client.ClientAccess;
import dev.mio.client.ClientContext;
import dev.mio.client.MioClient;
import dev.mio.client.events.ClientInitializationEvent;
import dev.mio.client.integrations.baritone.BaritoneAdapter;
import dev.mio.client.integrations.baritone.DisabledBaritoneBridge;
import dev.mio.client.integrations.xaero.DisabledWaypointAdapter;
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
import dev.mio.client.render.FeatureBoxRenderer;
import dev.mio.client.render.FontSupport;
import dev.mio.client.render.text.LanguageTable;
import dev.mio.client.utils.FrameTiming;
import dev.mio.client.utils.combat.TotemPopTracker;
import dev.mio.client.utils.entity.PlayerStateTracker;
import dev.mio.client.utils.inventory.CustomItemRegistries;
import dev.mio.client.utils.movement.MovementSpeedTracker;
import dev.mio.client.utils.world.BlockBreakTracker;
import dev.mio.client.utils.world.MapDataCache;
import java.util.Locale;
import java.util.Locale.Category;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;

public final class ClientInitializer {
   private boolean managersInitialized;
   private boolean clientInitialized;

   public void initialize() {
      requireEnvironment();
      if (this.managersInitialized) {
         return;
      }
      // Constructors publish services in dependency order before modules bind to them.
      ClientContext.baritoneBridge = FabricLoader.getInstance().isModLoaded("baritone-meteor")
         ? new BaritoneAdapter() : new DisabledBaritoneBridge();
      ClientContext.waypointAdapter = new DisabledWaypointAdapter();
      FontSupport.initialize();
      ClientContext.languageTable = new LanguageTable();
      ClientContext.inputOverrides = new InputOverrideManager();
      ClientContext.blockColorRegistry = new BlockColorRegistry();
      ClientContext.playerStateTracker = new PlayerStateTracker();
      ClientContext.serverStateManager = new ServerStateManager();
      ClientContext.blockBreakTracker = new BlockBreakTracker();
      ClientContext.tickRateController = new TickRateController();
      ClientContext.playerTickController = new TickRateController.PlayerTicks();
      ClientContext.movementPredictionManager = new MovementPredictionManager();
      ClientContext.holeManager = new HoleManager();
      ClientContext.totemPopTracker = new TotemPopTracker();
      ClientContext.movementSpeedTracker = new MovementSpeedTracker();
      ClientContext.rotationManager = new RotationManager();
      ClientContext.waypointRegistry = new WaypointRegistry();
      ClientContext.featureBoxRenderer = new FeatureBoxRenderer();
      ClientContext.taskScheduler = new TaskScheduler();
      ClientContext.moduleRegistry = new ModuleRegistry();
      ClientContext.hudModuleRegistry = new HudModuleRegistry();
      ClientContext.tradeRegistry = new TradeRegistry();
      ClientContext.commandRegistry = new CommandRegistry();
      ClientContext.frameTiming = new FrameTiming();
      ClientContext.macroRegistry = new MacroRegistry();
      ClientContext.socialRegistry = new SocialRegistry();
      ClientContext.soundManager = new SoundManager();
      ClientContext.inventoryStateManager = new InventoryStateManager();
      ClientContext.stashRegistry = new StashRegistry();
      ClientContext.webhookManager = new WebhookManager();
      ClientContext.worldStateManager = new WorldStateManager();
      ClientContext.crystalInteractionManager = new CrystalInteractionManager();
      ClientContext.mapDataCache = new MapDataCache();
      ClientContext.kitRegistry = new KitRegistry();
      ClientContext.aliasRegistry = new AliasRegistry();
      ClientContext.chatFilterRegistry = new ChatFilterRegistry();
      ClientContext.glintRegistry = new GlintRegistry();
      ClientContext.autoPresetRegistry = new AutoPresetRegistry();
      ClientContext.swingManager = new SwingInteractionManager();
      Locale.setDefault(Category.FORMAT, Locale.US);
      this.managersInitialized = true;
      MioClient.LOGGER.info("Mio main initialization completed.");
   }

   public void initializeClient() {
      requireEnvironment();
      if (!this.managersInitialized) {
         throw new IllegalStateException("Mio client initialization requires the main phase.");
      }
      if (this.clientInitialized) {
         return;
      }
      ModuleDependencies.bind(ClientContext.moduleRegistry);
      ClientAccess.eventBus.post(new ClientInitializationEvent());
      ClientContext.soundManager.reload();
      ClientContext.configurationManager = new ConfigurationManager();
      ConfigurationManager configuration = ClientContext.configurationManager;
      CustomItemRegistries.initialize();
      configuration.load();
      this.clientInitialized = true;
      MioClient.LOGGER.info("Mio client initialization completed.");
   }

   private static void requireEnvironment() {
      FabricLoader fabric = FabricLoader.getInstance();
      if (fabric.getEnvironmentType() != EnvType.CLIENT || Runtime.version().feature() < 21) {
         throw new IllegalStateException("Mio requires the Fabric client environment and Java 21 or newer.");
      }
      String minecraft = fabric.getModContainer("minecraft")
         .orElseThrow(() -> new IllegalStateException("Minecraft mod container is missing."))
         .getMetadata().getVersion().getFriendlyString();
      if (!"1.21.11".equals(minecraft)) {
         throw new IllegalStateException("Mio requires Minecraft 1.21.11; found " + minecraft);
      }
   }
}
