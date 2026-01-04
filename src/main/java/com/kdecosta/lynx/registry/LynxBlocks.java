package com.kdecosta.lynx.registry;

import com.kdecosta.lynx.Lynx;
import com.kdecosta.lynx.block.LynxBlock;
import com.kdecosta.lynx.rarity.LynxRarity;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Registry for all Lynx mod blocks.
 */
public class LynxBlocks {
  public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Lynx.MODID);

  /**
   * Helper method to register a block with rarity support.
   *
   * @param name       The registry name for the block
   * @param rarity     The rarity tier
   * @param properties The block properties
   * @return A DeferredBlock for the registered block
   */
  public static DeferredBlock<Block> registerWithRarity(String name, LynxRarity rarity, Block.Properties properties) {
    return BLOCKS.register(name, () -> new LynxBlock(properties, rarity));
  }

  // Blocks will be added here - block items registered separately in LynxItems

  /**
   * Registers all blocks to the event bus.
   * Called from the main mod class.
   *
   * @param modEventBus The mod event bus
   */
  public static void register(IEventBus modEventBus) {
    BLOCKS.register(modEventBus);
  }
}
