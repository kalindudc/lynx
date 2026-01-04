package com.kdecosta.lynx.rarity;

import net.minecraft.ChatFormatting;

/**
 * Enum representing the six rarity tiers in Lynx.
 * Each rarity tier has an associated color for display purposes.
 */
public enum LynxRarity {
  STANDARD(ChatFormatting.WHITE),
  UNCOMMON(ChatFormatting.AQUA),
  REFINED(ChatFormatting.BLUE),
  EXCEPTIONAL(ChatFormatting.LIGHT_PURPLE),
  LEGENDARY(ChatFormatting.GOLD),
  EXOTIC(ChatFormatting.RED);

  private final ChatFormatting color;

  LynxRarity(ChatFormatting color) {
    this.color = color;
  }

  /**
   * @return The ChatFormatting color associated with this rarity tier
   */
  public ChatFormatting getColor() {
    return color;
  }

  /**
   * @return The translation key for the rarity name (e.g., "rarity.lynx.standard")
   */
  public String getTranslationKey() {
    return "rarity.lynx." + name().toLowerCase();
  }

  /**
   * @return The base lore key for this rarity (e.g., "lore.lynx.standard")
   */
  public String getLoreKey() {
    return "lore.lynx." + name().toLowerCase();
  }

  /**
   * Gets the lore key for a specific variant of this rarity.
   *
   * @param variant The variant number (1, 2, 3, etc.)
   * @return The lore key with variant (e.g., "lore.lynx.standard.1")
   */
  public String getLoreKey(int variant) {
    return getLoreKey() + "." + variant;
  }
}
