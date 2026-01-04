package com.kdecosta.lynx.client.tooltip;

import com.kdecosta.lynx.Lynx;
import com.kdecosta.lynx.rarity.LynxRarity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;

/**
 * Handles tooltip texture customization based on item rarity.
 * <p>
 * Subscribes to RenderTooltipEvent.Texture to apply rarity-specific textures
 * to tooltip backgrounds for any item with a rarity.
 * <p>
 * STANDARD rarity uses the default tooltip texture.
 */
@EventBusSubscriber(modid = Lynx.MODID, value = Dist.CLIENT)
public class RarityTooltipColorHandler {

  @SubscribeEvent
  public static void onRenderTooltipTexture(RenderTooltipEvent.Texture event) {
    ItemStack stack = event.getItemStack();
    LynxRarity rarity = RarityTooltipHandler.resolveRarity(stack);

    // Skip STANDARD rarity - use default tooltip
    if (rarity != null && rarity != LynxRarity.STANDARD) {
      // NeoForge prefixes with "tooltip/" and suffixes with "_background" and "_frame"
      // So "uncommon" becomes tooltip/uncommon_background and tooltip/uncommon_frame
      ResourceLocation texture = ResourceLocation.fromNamespaceAndPath(
              Lynx.MODID,
              rarity.name().toLowerCase()
      );
      event.setTexture(texture);
    }
  }
}
