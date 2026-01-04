package com.kdecosta.lynx.rarity;

/**
 * Interface for items that have a rarity tier.
 * Items implementing this interface can display rarity-based tooltips.
 */
public interface IRarityItem {
  /**
   * Gets the rarity tier of this item.
   *
   * @return The rarity tier
   */
  LynxRarity getRarity();
}
