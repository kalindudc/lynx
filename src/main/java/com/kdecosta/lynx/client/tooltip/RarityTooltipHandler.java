package com.kdecosta.lynx.client.tooltip;

import com.kdecosta.lynx.Lynx;
import com.kdecosta.lynx.rarity.IRarityItem;
import com.kdecosta.lynx.rarity.LynxRarity;
import com.kdecosta.lynx.registry.LynxDataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Handles tooltip rendering for items with rarity.
 * <p>
 * Rarity resolution priority:
 * 1. RARITY DataComponent on the ItemStack (allows any item including vanilla to have rarity)
 * 2. IRarityItem interface (built-in rarity for Lynx mod items)
 * <p>
 * Item names are prefixed with rarity tier (e.g., "Exotic Diamond Sword").
 * Lore is only displayed if the item has been explicitly tagged with a LORE_VARIANT component.
 */
@EventBusSubscriber(modid = Lynx.MODID, value = Dist.CLIENT)
public class RarityTooltipHandler {

  @SubscribeEvent
  public static void onItemTooltip(ItemTooltipEvent event) {
    ItemStack stack = event.getItemStack();

    // Resolve rarity from DataComponent or IRarityItem interface
    LynxRarity rarity = resolveRarity(stack);
    if (rarity == null) {
      return; // No rarity associated with this item
    }

    List<Component> tooltip = event.getToolTip();

    // Prepend rarity to item name (first line) - entire name in rarity color
    if (!tooltip.isEmpty()) {
      Component originalName = tooltip.get(0);
      MutableComponent newName = Component.translatable(rarity.getTranslationKey())
              .append(" ")
              .append(originalName.copy().withStyle(Style.EMPTY))
              .withStyle(rarity.getColor());
      tooltip.set(0, newName);
    }

    // Only add lore if the item has been explicitly tagged with a variant
    Integer loreVariant = stack.get(LynxDataComponents.LORE_VARIANT.get());
    if (loreVariant != null && loreVariant > 0) {
      Component lore = RarityLoreResolver.getLore(rarity, loreVariant);
      if (lore != null) {
        tooltip.add(lore.copy().withStyle(rarity.getColor()));
      }
    }
  }

  /**
   * Resolves the rarity for an ItemStack.
   * <p>
   * Priority:
   * 1. RARITY DataComponent (allows tagging any item with rarity)
   * 2. IRarityItem interface (built-in rarity for mod items)
   *
   * @param stack The ItemStack to check
   * @return The resolved LynxRarity, or null if no rarity is associated
   */
  @Nullable
  public static LynxRarity resolveRarity(ItemStack stack) {
    // Priority 1: Check for RARITY DataComponent
    LynxRarity componentRarity = stack.get(LynxDataComponents.RARITY.get());
    if (componentRarity != null) {
      return componentRarity;
    }

    // Priority 2: Check if item implements IRarityItem
    Item item = stack.getItem();
    if (item instanceof IRarityItem rarityItem) {
      return rarityItem.getRarity();
    }

    return null;
  }
}
