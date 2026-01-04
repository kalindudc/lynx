package com.kdecosta.lynx.client.tooltip;

import com.kdecosta.lynx.rarity.LynxRarity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the RarityLoreResolver.
 * Note: These tests verify key construction logic.
 * Full functionality requires Minecraft's I18n system which is not available in unit tests.
 */
class RarityLoreResolverTest {

  @Test
  void testLoreKeyConstruction() {
    String key = LynxRarity.LEGENDARY.getLoreKey(1);
    assertEquals("lore.lynx.legendary.1", key);

    key = LynxRarity.EXOTIC.getLoreKey(2);
    assertEquals("lore.lynx.exotic.2", key);

    key = LynxRarity.STANDARD.getLoreKey(3);
    assertEquals("lore.lynx.standard.3", key);
  }

  @Test
  void testLoreKeyVariants() {
    for (int i = 1; i <= 5; i++) {
      String key = LynxRarity.REFINED.getLoreKey(i);
      assertTrue(key.startsWith("lore.lynx.refined."));
      assertTrue(key.endsWith(String.valueOf(i)));
    }
  }

  @Test
  void testAllRaritiesHaveLoreKeys() {
    for (LynxRarity rarity : LynxRarity.values()) {
      String loreKey = rarity.getLoreKey();
      assertNotNull(loreKey);
      assertTrue(loreKey.startsWith("lore.lynx."));
      assertEquals("lore.lynx." + rarity.name().toLowerCase(), loreKey);
    }
  }
}
