package com.kdecosta.lynx.block;

import com.kdecosta.lynx.rarity.LynxRarity;
import net.minecraft.world.level.block.Block;

/**
 * Base block class for Lynx mod blocks with rarity support.
 * The rarity is primarily used for the associated BlockItem.
 */
public class LynxBlock extends Block {
  private final LynxRarity rarity;

  public LynxBlock(Properties properties, LynxRarity rarity) {
    super(properties);
    this.rarity = rarity;
  }

  /**
   * Gets the rarity tier of this block.
   *
   * @return The rarity tier
   */
  public LynxRarity getRarity() {
    return rarity;
  }
}
