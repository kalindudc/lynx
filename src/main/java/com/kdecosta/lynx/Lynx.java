package com.kdecosta.lynx;

import com.kdecosta.lynx.data.LynxDataGenerators;
import com.kdecosta.lynx.registry.LynxBlocks;
import com.kdecosta.lynx.registry.LynxCreativeTabs;
import com.kdecosta.lynx.registry.LynxDataComponents;
import com.kdecosta.lynx.registry.LynxItems;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

/**
 * Main mod class for Lynx - an exploration/looting Minecraft mod.
 */
@Mod(Lynx.MODID)
public class Lynx {
  public static final String MODID = "lynx";
  public static final Logger LOGGER = LogUtils.getLogger();

  public Lynx(IEventBus modEventBus, ModContainer modContainer) {
    modEventBus.addListener(this::commonSetup);

    // Register all deferred registries
    LynxDataComponents.register(modEventBus);
    LynxBlocks.register(modEventBus);
    LynxItems.register(modEventBus);
    LynxCreativeTabs.register(modEventBus);

    // Register data generation (split into client and server in NeoForge 1.21.4)
    modEventBus.addListener(LynxDataGenerators::gatherClientData);
    modEventBus.addListener(LynxDataGenerators::gatherServerData);

    // Register config
    modContainer.registerConfig(ModConfig.Type.COMMON, LynxConfig.SPEC);
  }

  private void commonSetup(FMLCommonSetupEvent event) {
    LOGGER.info("Lynx mod initialized");
  }
}
