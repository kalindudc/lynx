package com.kdecosta.lynx.client.tooltip;

import com.kdecosta.lynx.rarity.LynxRarity;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Runtime lore resolution from translation keys.
 * Resolves lore text for different rarity tiers from language files.
 */
public class RarityLoreResolver {
  private static final Random RANDOM = new Random();
  private static final int MAX_LORE_VARIANTS = 10; // Maximum number of lore variants to check

  /**
   * Gets all available lore variants for a given rarity.
   * Checks translation keys like "lore.lynx.standard.1", "lore.lynx.standard.2", etc.
   *
   * @param rarity The rarity tier
   * @return List of available lore Components
   */
  public static List<Component> getLore(LynxRarity rarity) {
    List<Component> loreList = new ArrayList<>();

    // Try to find all lore variants (1 through MAX_LORE_VARIANTS)
    for (int i = 1; i <= MAX_LORE_VARIANTS; i++) {
      String key = rarity.getLoreKey(i);
      if (I18n.exists(key)) {
        loreList.add(Component.translatable(key));
      } else {
        // Stop when we find the first missing variant
        break;
      }
    }

    return loreList;
  }

  /**
   * Gets a random lore variant for a given rarity.
   * If no lore variants are available, returns null.
   *
   * @param rarity The rarity tier
   * @return A random lore Component, or null if none exist
   */
  public static Component getRandomLore(LynxRarity rarity) {
    List<Component> loreList = getLore(rarity);

    if (loreList.isEmpty()) {
      return null;
    }

    return loreList.get(RANDOM.nextInt(loreList.size()));
  }

  /**
   * Gets a specific lore variant for a given rarity.
   *
   * @param rarity  The rarity tier
   * @param variant The variant number (1-based)
   * @return The lore Component, or null if it doesn't exist
   */
  public static Component getLore(LynxRarity rarity, int variant) {
    String key = rarity.getLoreKey(variant);
    if (I18n.exists(key)) {
      return Component.translatable(key);
    }
    return null;
  }

  /**
   * Checks if a rarity has any lore variants available.
   *
   * @param rarity The rarity tier
   * @return true if at least one lore variant exists
   */
  public static boolean hasLore(LynxRarity rarity) {
    return I18n.exists(rarity.getLoreKey(1));
  }
}
