package com.kdecosta.lynx.data;

import com.kdecosta.lynx.data.lang.LynxLanguageProvider;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.data.event.GatherDataEvent;

/**
 * Main entry point for data generation.
 * Registers all data providers for generating models, loot tables, recipes, lang files, and tags.
 */
public class LynxDataGenerators {

  /**
   * Registers client-side data providers (lang files, models, etc.).
   */
  public static void gatherClientData(GatherDataEvent.Client event) {
    DataGenerator generator = event.getGenerator();
    PackOutput output = generator.getPackOutput();

    // Register language provider
    event.addProvider(new LynxLanguageProvider(output));

    // Additional client providers will be added here as needed
    // Examples: ItemModelProvider, BlockStateProvider
  }

  /**
   * Registers server-side data providers (recipes, loot tables, tags, etc.).
   */
  public static void gatherServerData(GatherDataEvent.Server event) {
    // DataGenerator generator = event.getGenerator();
    // PackOutput output = generator.getPackOutput();

    // Server-side data providers will be added here as needed
    // Examples: RecipeProvider, LootTableProvider, TagsProvider
  }
}
