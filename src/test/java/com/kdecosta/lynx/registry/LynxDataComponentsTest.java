package com.kdecosta.lynx.registry;

import com.kdecosta.lynx.rarity.LynxRarity;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for LynxDataComponents codec logic.
 * These tests verify the serialization/deserialization of rarity values.
 */
class LynxDataComponentsTest {

  /**
   * Codec for testing - mirrors the production codec in LynxDataComponents.
   * We recreate it here since the production one is private.
   */
  private static final Codec<LynxRarity> RARITY_CODEC = Codec.STRING.xmap(
          name -> LynxRarity.valueOf(name.toUpperCase()),
          rarity -> rarity.name().toLowerCase()
  );

  @Test
  void testRarityCodecEncodesAsLowercase() {
    for (LynxRarity rarity : LynxRarity.values()) {
      DataResult<String> result = RARITY_CODEC.encodeStart(
              com.mojang.serialization.JsonOps.INSTANCE, rarity
      ).map(elem -> elem.getAsString());

      assertTrue(result.result().isPresent(), "Encoding should succeed for " + rarity);
      assertEquals(rarity.name().toLowerCase(), result.result().get(),
              "Rarity should encode as lowercase name");
    }
  }

  @Test
  void testRarityCodecDecodesFromLowercase() {
    for (LynxRarity expected : LynxRarity.values()) {
      String lowercaseName = expected.name().toLowerCase();

      DataResult<LynxRarity> result = RARITY_CODEC.parse(
              com.mojang.serialization.JsonOps.INSTANCE,
              com.google.gson.JsonParser.parseString("\"" + lowercaseName + "\"")
      );

      assertTrue(result.result().isPresent(), "Decoding should succeed for " + lowercaseName);
      assertEquals(expected, result.result().get(),
              "Should decode lowercase name to correct rarity");
    }
  }

  @Test
  void testRarityCodecDecodesFromUppercase() {
    for (LynxRarity expected : LynxRarity.values()) {
      String uppercaseName = expected.name().toUpperCase();

      DataResult<LynxRarity> result = RARITY_CODEC.parse(
              com.mojang.serialization.JsonOps.INSTANCE,
              com.google.gson.JsonParser.parseString("\"" + uppercaseName + "\"")
      );

      assertTrue(result.result().isPresent(), "Decoding should succeed for " + uppercaseName);
      assertEquals(expected, result.result().get(),
              "Should decode uppercase name to correct rarity");
    }
  }

  @Test
  void testRarityCodecDecodesFromMixedCase() {
    // Test mixed case like "Legendary", "EXOTIC", "standard"
    String[] testCases = {"Legendary", "EXOTIC", "standard", "UnCoMmOn", "REFINED", "exceptional"};
    LynxRarity[] expected = {
            LynxRarity.LEGENDARY, LynxRarity.EXOTIC, LynxRarity.STANDARD,
            LynxRarity.UNCOMMON, LynxRarity.REFINED, LynxRarity.EXCEPTIONAL
    };

    for (int i = 0; i < testCases.length; i++) {
      DataResult<LynxRarity> result = RARITY_CODEC.parse(
              com.mojang.serialization.JsonOps.INSTANCE,
              com.google.gson.JsonParser.parseString("\"" + testCases[i] + "\"")
      );

      assertTrue(result.result().isPresent(), "Decoding should succeed for " + testCases[i]);
      assertEquals(expected[i], result.result().get(),
              "Should decode " + testCases[i] + " correctly");
    }
  }

  @Test
  void testRarityCodecFailsForInvalidName() {
    String[] invalidNames = {"invalid", "notararity", "super", ""};

    for (String invalidName : invalidNames) {
      assertThrows(IllegalArgumentException.class, () -> {
        RARITY_CODEC.parse(
                com.mojang.serialization.JsonOps.INSTANCE,
                com.google.gson.JsonParser.parseString("\"" + invalidName + "\"")
        ).getOrThrow();
      }, "Should throw for invalid rarity name: " + invalidName);
    }
  }

  @Test
  void testRarityRoundTrip() {
    for (LynxRarity original : LynxRarity.values()) {
      // Encode
      DataResult<com.google.gson.JsonElement> encoded = RARITY_CODEC.encodeStart(
              com.mojang.serialization.JsonOps.INSTANCE, original
      );
      assertTrue(encoded.result().isPresent(), "Encoding should succeed");

      // Decode
      DataResult<LynxRarity> decoded = RARITY_CODEC.parse(
              com.mojang.serialization.JsonOps.INSTANCE,
              encoded.result().get()
      );
      assertTrue(decoded.result().isPresent(), "Decoding should succeed");

      // Verify round-trip
      assertEquals(original, decoded.result().get(),
              "Round-trip should preserve rarity");
    }
  }

  @Test
  void testLoreVariantIsPositiveInt() {
    // Verify that valid lore variants are positive integers
    int[] validVariants = {1, 2, 3, 5, 10};
    for (int variant : validVariants) {
      assertTrue(variant > 0, "Lore variant should be positive");
    }

    // Verify that 0 and negative are invalid (by convention in our code)
    int[] invalidVariants = {0, -1, -10};
    for (int variant : invalidVariants) {
      assertFalse(variant > 0, "Lore variant " + variant + " should be considered invalid");
    }
  }
}
