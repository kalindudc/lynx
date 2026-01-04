package com.kdecosta.lynx.data.lang;

import com.kdecosta.lynx.Lynx;
import com.kdecosta.lynx.rarity.LynxRarity;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

/**
 * Data provider for generating language files (en_us.json).
 * Generates translations for rarity names and lore templates.
 */
public class LynxLanguageProvider extends LanguageProvider {

  public LynxLanguageProvider(PackOutput output) {
    super(output, Lynx.MODID, "en_us");
  }

  @Override
  protected void addTranslations() {
    // Add rarity tier names
    add(LynxRarity.STANDARD.getTranslationKey(), "Standard");
    add(LynxRarity.UNCOMMON.getTranslationKey(), "Uncommon");
    add(LynxRarity.REFINED.getTranslationKey(), "Refined");
    add(LynxRarity.EXCEPTIONAL.getTranslationKey(), "Exceptional");
    add(LynxRarity.LEGENDARY.getTranslationKey(), "Legendary");
    add(LynxRarity.EXOTIC.getTranslationKey(), "Exotic");

    // Add lore templates for each rarity tier
    // Standard lore
    add(LynxRarity.STANDARD.getLoreKey(1), "A basic item of standard quality.");
    add(LynxRarity.STANDARD.getLoreKey(2), "Common and reliable.");
    add(LynxRarity.STANDARD.getLoreKey(3), "Nothing special, but it gets the job done.");

    // Uncommon lore
    add(LynxRarity.UNCOMMON.getLoreKey(1), "A slightly enhanced item.");
    add(LynxRarity.UNCOMMON.getLoreKey(2), "Better than average quality.");
    add(LynxRarity.UNCOMMON.getLoreKey(3), "Crafted with care and attention.");

    // Refined lore
    add(LynxRarity.REFINED.getLoreKey(1), "A well-crafted item of superior quality.");
    add(LynxRarity.REFINED.getLoreKey(2), "Expertly forged and balanced.");
    add(LynxRarity.REFINED.getLoreKey(3), "Shows signs of masterful craftsmanship.");

    // Exceptional lore
    add(LynxRarity.EXCEPTIONAL.getLoreKey(1), "An item of exceptional quality and power.");
    add(LynxRarity.EXCEPTIONAL.getLoreKey(2), "Imbued with extraordinary properties.");
    add(LynxRarity.EXCEPTIONAL.getLoreKey(3), "Few have seen its equal.");

    // Legendary lore
    add(LynxRarity.LEGENDARY.getLoreKey(1), "A legendary item of immense power.");
    add(LynxRarity.LEGENDARY.getLoreKey(2), "Stories are told of this magnificent artifact.");
    add(LynxRarity.LEGENDARY.getLoreKey(3), "Forged in the fires of legend itself.");

    // Exotic lore
    add(LynxRarity.EXOTIC.getLoreKey(1), "An exotic item beyond comprehension.");
    add(LynxRarity.EXOTIC.getLoreKey(2), "Its power defies explanation.");
    add(LynxRarity.EXOTIC.getLoreKey(3), "Wielders of this item become legends.");
  }
}
