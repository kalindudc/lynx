package com.kdecosta.lynx.registry;

import com.kdecosta.lynx.Lynx;
import com.kdecosta.lynx.item.LynxItem;
import com.kdecosta.lynx.rarity.LynxRarity;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Registry for all Lynx mod items.
 */
public class LynxItems {
  public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Lynx.MODID);

  /**
   * Helper method to register an item with rarity support.
   * Uses registerItem which properly sets the item ID on properties.
   */
  public static DeferredItem<Item> registerWithRarity(String name) {
    return ITEMS.registerItem(name, props -> new LynxItem(props, LynxRarity.STANDARD));
  }

  /**
   * Helper method to register an item with rarity support.
   * Uses registerItem which properly sets the item ID on properties.
   */
  public static DeferredItem<Item> registerWithRarity(String name, LynxRarity rarity) {
    return ITEMS.registerItem(name, props -> new LynxItem(props, rarity));
  }

  public static final DeferredItem<Item> SHARD = registerWithRarity("shard");

  /**
   * Registers all items to the event bus.
   * Called from the main mod class.
   *
   * @param modEventBus The mod event bus
   */
  public static void register(IEventBus modEventBus) {
    ITEMS.register(modEventBus);
  }
}
