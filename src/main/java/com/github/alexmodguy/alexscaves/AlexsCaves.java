package com.github.alexmodguy.alexscaves;

import com.github.alexmodguy.alexscaves.server.CommonProxy;
import com.github.alexmodguy.alexscaves.server.config.ACServerConfig;
import com.github.alexmodguy.alexscaves.server.config.BiomeGenerationConfig;
import com.github.alexmodguy.alexscaves.server.event.CommonEvents;
import com.github.alexmodguy.alexscaves.server.misc.ACLoadedMods;
import com.github.alexmodguy.alexscaves.server.potion.ACEffectRegistry;
import com.github.alexmodguy.alexscaves.network.ACNetwork;
import com.github.alexmodguy.alexscaves.registry.ACBlockEntities;
import com.github.alexmodguy.alexscaves.registry.ACBlocks;
import com.github.alexmodguy.alexscaves.registry.ACCreativeTabs;
import com.github.alexmodguy.alexscaves.registry.ACEntityTypes;
import com.github.alexmodguy.alexscaves.registry.ACItems;
import com.mojang.logging.LogUtils;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.javafmlmod.FMLJavaModLoadingContext;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.LogicalSidedProvider;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Mod(AlexsCaves.MODID)
public class AlexsCaves {
    public static final String MODID = "alexscaves";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final CommonProxy PROXY = new CommonProxy();
    public static final ACServerConfig COMMON_CONFIG;
    private static final net.neoforged.neoforge.common.ModConfigSpec COMMON_CONFIG_SPEC;
    public static final com.github.alexmodguy.alexscaves.client.config.ACClientConfig CLIENT_CONFIG;
    private static final net.neoforged.neoforge.common.ModConfigSpec CLIENT_CONFIG_SPEC;
    public static final List<String> MOD_GENERATION_CONFLICTS = new ArrayList<>();

    static {
        final Pair<ACServerConfig, net.neoforged.neoforge.common.ModConfigSpec> serverPair = new net.neoforged.neoforge.common.ModConfigSpec.Builder().configure(ACServerConfig::new);
        COMMON_CONFIG = serverPair.getLeft();
        COMMON_CONFIG_SPEC = serverPair.getRight();
        final Pair<com.github.alexmodguy.alexscaves.client.config.ACClientConfig, net.neoforged.neoforge.common.ModConfigSpec> clientPair = new net.neoforged.neoforge.common.ModConfigSpec.Builder().configure(com.github.alexmodguy.alexscaves.client.config.ACClientConfig::new);
        CLIENT_CONFIG = clientPair.getLeft();
        CLIENT_CONFIG_SPEC = clientPair.getRight();
    }

    public AlexsCaves() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, COMMON_CONFIG_SPEC, "alexscaves-general.toml");
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, CLIENT_CONFIG_SPEC, "alexscaves-client.toml");
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(this::loadComplete);
        modEventBus.addListener(this::loadConfig);
        modEventBus.addListener(this::reloadConfig);
        modEventBus.addListener(this::registerLayerDefinitions);
        modEventBus.addListener(ACEntityTypes::registerAttributes);
        ACBlocks.register(modEventBus);
        ACItems.register(modEventBus);
        ACEntityTypes.register(modEventBus);
        ACBlockEntities.register(modEventBus);
        ACCreativeTabs.register(modEventBus);
        NeoForge.EVENT_BUS.register(this);
        NeoForge.EVENT_BUS.register(new CommonEvents());
        PROXY.commonInit();
    }

    private void loadConfig(final ModConfigEvent.Loading event) {
        BiomeGenerationConfig.reloadConfig();
    }

    private void reloadConfig(final ModConfigEvent.Reloading event) {
        BiomeGenerationConfig.reloadConfig();
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        PROXY.initPathfinding();
        event.enqueueWork(ACEffectRegistry::setup);
        ACNetwork.init();
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(PROXY::clientInit);
    }

    public static <MSG> void sendMSGToServer(MSG message) {
        ACNetwork.sendToServer(message);
    }

    public static <MSG> void sendMSGToAll(MSG message) {
        if (LogicalSidedProvider.WORKQUEUE.get(LogicalSidedProvider.Side.SERVER).isPresent()) {
            for (ServerPlayer player : ServerLifecycleHooks.getCurrentServer().getPlayerList().getPlayers()) {
                ACNetwork.sendToPlayer(message, player);
            }
        }
    }

    private void loadComplete(FMLLoadCompleteEvent event) {
        event.enqueueWork(ACLoadedMods::afterAllModsLoaded);
    }

    private void registerLayerDefinitions(final EntityRenderersEvent.RegisterLayerDefinitions event) {
        // TODO: wire client model layers when client bootstrap is in place
    }

    private void readModIncompatibilities() {
        BufferedReader urlContents = com.github.alexmodguy.alexscaves.server.misc.WebHelper.getURLContents("https://raw.githubusercontent.com/AlexModGuy/AlexsCaves/main/src/main/resources/assets/alexscaves/warning/mod_generation_conflicts.txt", "assets/alexscaves/warning/mod_generation_conflicts.txt");
        if (urlContents != null) {
            try {
                String line;
                while ((line = urlContents.readLine()) != null) {
                    MOD_GENERATION_CONFLICTS.add(line);
                }
            } catch (IOException e) {
                LOGGER.warn("Failed to load mod conflicts");
            }
        } else {
            LOGGER.warn("Failed to load mod conflicts");
        }
    }
}
