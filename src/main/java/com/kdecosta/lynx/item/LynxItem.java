package com.kdecosta.lynx.item;

import com.kdecosta.lynx.rarity.IRarityItem;
import com.kdecosta.lynx.rarity.LynxRarity;
import net.minecraft.world.item.Item;

/**
 * Base item class for Lynx mod items with rarity support.
 */
public class LynxItem extends Item implements IRarityItem {
  private final LynxRarity rarity;

  public LynxItem(Properties properties, LynxRarity rarity) {
    super(properties);
    this.rarity = rarity;
  }

  @Override
  public LynxRarity getRarity() {
    return rarity;
  }
}
