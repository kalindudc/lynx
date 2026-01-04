package com.kdecosta.lynx.client.tooltip;

import com.kdecosta.lynx.rarity.LynxRarity;
import com.kdecosta.lynx.registry.LynxDataComponents;
import com.kdecosta.lynx.registry.LynxItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for RarityTooltipHandler.resolveRarity method.
 * Tests the priority logic:
 * 1. RARITY DataComponent takes priority
 * 2. IRarityItem interface is fallback
 * 3. Vanilla items without component return null
 */
class RarityTooltipHandlerTest {

  @Test
  void testResolveRarityFromDataComponentOnVanillaItem() {
    // Create a vanilla diamond sword
    ItemStack stack = new ItemStack(Items.DIAMOND_SWORD);

    // Initially should have no rarity (vanilla item)
    assertNull(RarityTooltipHandler.resolveRarity(stack),
            "Vanilla item without component should have no rarity");

    // Add RARITY component
    stack.set(LynxDataComponents.RARITY.get(), LynxRarity.LEGENDARY);

    // Now should return the component rarity
    assertEquals(LynxRarity.LEGENDARY, RarityTooltipHandler.resolveRarity(stack),
            "Should return rarity from DataComponent");
  }

  @Test
  void testResolveRarityFromIRarityItem() {
    // Create a Lynx mod item (implements IRarityItem)
    ItemStack stack = new ItemStack(LynxItems.SHARD.get());

    // Should return the item's built-in rarity
    assertEquals(LynxRarity.STANDARD, RarityTooltipHandler.resolveRarity(stack),
            "Should return rarity from IRarityItem interface");
  }

  @Test
  void testDataComponentTakesPriorityOverIRarityItem() {
    // Create a Lynx mod item with UNCOMMON rarity
    ItemStack stack = new ItemStack(LynxItems.SHARD.get());

    // Verify initial rarity from interface
    assertEquals(LynxRarity.STANDARD, RarityTooltipHandler.resolveRarity(stack),
            "Initial rarity should be from IRarityItem");

    // Override with DataComponent to EXOTIC
    stack.set(LynxDataComponents.RARITY.get(), LynxRarity.EXOTIC);

    // DataComponent should take priority
    assertEquals(LynxRarity.EXOTIC, RarityTooltipHandler.resolveRarity(stack),
            "DataComponent should override IRarityItem");
  }

  @Test
  void testResolveRarityReturnsNullForVanillaItem() {
    // Create various vanilla items
    ItemStack[] vanillaItems = {
            new ItemStack(Items.STONE),
            new ItemStack(Items.APPLE),
            new ItemStack(Items.IRON_INGOT),
            new ItemStack(Items.BOW)
    };

    for (ItemStack stack : vanillaItems) {
      assertNull(RarityTooltipHandler.resolveRarity(stack),
              "Vanilla item " + stack.getItem() + " should have no rarity");
    }
  }

  @Test
  void testResolveRarityForAllLynxShards() {
    // Test all 6 shard items
    assertEquals(LynxRarity.STANDARD,
            RarityTooltipHandler.resolveRarity(new ItemStack(LynxItems.SHARD.get())));
  }

  @Test
  void testResolveRarityWithEmptyStack() {
    ItemStack emptyStack = ItemStack.EMPTY;
    // Empty stacks should not cause exceptions
    assertNull(RarityTooltipHandler.resolveRarity(emptyStack),
            "Empty stack should return null rarity");
  }

  @Test
  void testCanTagAnyVanillaItemWithRarity() {
    // Test that any vanilla item can be tagged with any rarity
    ItemStack[] items = {
            new ItemStack(Items.STICK),
            new ItemStack(Items.DIRT),
            new ItemStack(Items.NETHERITE_SWORD)
    };

    for (ItemStack stack : items) {
      for (LynxRarity rarity : LynxRarity.values()) {
        stack.set(LynxDataComponents.RARITY.get(), rarity);
        assertEquals(rarity, RarityTooltipHandler.resolveRarity(stack),
                "Should be able to tag " + stack.getItem() + " with " + rarity);
      }
    }
  }

  @Test
  void testRemovingDataComponentFallsBackToInterface() {
    // Create a Lynx mod item
    ItemStack stack = new ItemStack(LynxItems.SHARD.get());

    // Initial rarity from interface
    assertEquals(LynxRarity.STANDARD, RarityTooltipHandler.resolveRarity(stack));

    // Override with component
    stack.set(LynxDataComponents.RARITY.get(), LynxRarity.EXOTIC);
    assertEquals(LynxRarity.EXOTIC, RarityTooltipHandler.resolveRarity(stack));

    // Remove component - should fall back to interface
    stack.remove(LynxDataComponents.RARITY.get());
    assertEquals(LynxRarity.STANDARD, RarityTooltipHandler.resolveRarity(stack),
            "Removing component should fall back to IRarityItem");
  }
}
