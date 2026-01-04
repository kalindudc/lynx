package com.kdecosta.lynx.rarity;

import net.minecraft.ChatFormatting;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Unit tests for the LynxRarity enum.
 */
class LynxRarityTest {

  @Test
  void testOrdinals() {
    assertEquals(0, LynxRarity.STANDARD.ordinal());
    assertEquals(1, LynxRarity.UNCOMMON.ordinal());
    assertEquals(2, LynxRarity.REFINED.ordinal());
    assertEquals(3, LynxRarity.EXCEPTIONAL.ordinal());
    assertEquals(4, LynxRarity.LEGENDARY.ordinal());
    assertEquals(5, LynxRarity.EXOTIC.ordinal());
  }

  @Test
  void testColorMappings() {
    assertEquals(ChatFormatting.WHITE, LynxRarity.STANDARD.getColor());
    assertEquals(ChatFormatting.AQUA, LynxRarity.UNCOMMON.getColor());
    assertEquals(ChatFormatting.BLUE, LynxRarity.REFINED.getColor());
    assertEquals(ChatFormatting.LIGHT_PURPLE, LynxRarity.EXCEPTIONAL.getColor());
    assertEquals(ChatFormatting.GOLD, LynxRarity.LEGENDARY.getColor());
    assertEquals(ChatFormatting.RED, LynxRarity.EXOTIC.getColor());
  }

  @Test
  void testTranslationKeyGeneration() {
    assertEquals("rarity.lynx.standard", LynxRarity.STANDARD.getTranslationKey());
    assertEquals("rarity.lynx.uncommon", LynxRarity.UNCOMMON.getTranslationKey());
    assertEquals("rarity.lynx.refined", LynxRarity.REFINED.getTranslationKey());
    assertEquals("rarity.lynx.exceptional", LynxRarity.EXCEPTIONAL.getTranslationKey());
    assertEquals("rarity.lynx.legendary", LynxRarity.LEGENDARY.getTranslationKey());
    assertEquals("rarity.lynx.exotic", LynxRarity.EXOTIC.getTranslationKey());
  }

  @Test
  void testLoreKeyGeneration() {
    assertEquals("lore.lynx.standard", LynxRarity.STANDARD.getLoreKey());
    assertEquals("lore.lynx.legendary.1", LynxRarity.LEGENDARY.getLoreKey(1));
    assertEquals("lore.lynx.exotic.2", LynxRarity.EXOTIC.getLoreKey(2));
    assertEquals("lore.lynx.refined.3", LynxRarity.REFINED.getLoreKey(3));
  }

  @Test
  void testRarityCount() {
    assertEquals(6, LynxRarity.values().length);
  }

  @Test
  void testRarityNotNull() {
    for (LynxRarity rarity : LynxRarity.values()) {
      assertNotNull(rarity);
      assertNotNull(rarity.getColor());
      assertNotNull(rarity.getTranslationKey());
      assertNotNull(rarity.getLoreKey());
    }
  }
}
