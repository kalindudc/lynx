package com.kdecosta.lynx.block;

import com.kdecosta.lynx.rarity.IRarityItem;
import com.kdecosta.lynx.rarity.LynxRarity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

/**
 * BlockItem with rarity support for Lynx blocks.
 */
public class LynxBlockItem extends BlockItem implements IRarityItem {
  private final LynxRarity rarity;

  public LynxBlockItem(Block block, Properties properties, LynxRarity rarity) {
    super(block, properties);
    this.rarity = rarity;
  }

  @Override
  public LynxRarity getRarity() {
    return rarity;
  }
}
