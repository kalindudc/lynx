package com.kdecosta.lynx.registry;

import com.kdecosta.lynx.Lynx;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Registry for all Lynx mod creative tabs.
 */
public class LynxCreativeTabs {
  public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
          DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Lynx.MODID);

  public static final DeferredHolder<CreativeModeTab, CreativeModeTab> LYNX_TAB = CREATIVE_MODE_TABS.register(
          "lynx_tab",
          () -> CreativeModeTab.builder()
                  .title(Component.translatable("itemGroup.lynx"))
                  .withTabsBefore(CreativeModeTabs.COMBAT)
                  .icon(() -> LynxItems.SHARD.get().getDefaultInstance())
                  .displayItems((parameters, output) -> {
                    for (DeferredHolder<Item, ? extends Item> item : LynxItems.ITEMS.getEntries()) {
                      output.accept(item.get());
                    }
                  })
                  .build()
  );

  /**
   * Registers all creative tabs to the event bus.
   * Called from the main mod class.
   *
   * @param modEventBus The mod event bus
   */
  public static void register(IEventBus modEventBus) {
    CREATIVE_MODE_TABS.register(modEventBus);
  }
}
