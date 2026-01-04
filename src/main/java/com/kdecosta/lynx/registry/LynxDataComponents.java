package com.kdecosta.lynx.registry;

import com.kdecosta.lynx.Lynx;
import com.kdecosta.lynx.rarity.LynxRarity;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

/**
 * Registry for custom data components.
 * Data components are used to store custom data on ItemStacks (replacing NBT in 1.21+).
 */
public class LynxDataComponents {

    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Lynx.MODID);

    // Codec for LynxRarity - stores as lowercase string (e.g., "legendary")
    private static final Codec<LynxRarity> RARITY_CODEC = Codec.STRING.xmap(
            name -> LynxRarity.valueOf(name.toUpperCase()),
            rarity -> rarity.name().toLowerCase()
    );

    // StreamCodec for LynxRarity - uses ordinal for efficiency
    private static final StreamCodec<ByteBuf, LynxRarity> RARITY_STREAM_CODEC = ByteBufCodecs.INT.map(
            ordinal -> LynxRarity.values()[ordinal],
            LynxRarity::ordinal
    );

    /**
     * Rarity component - stores the rarity tier of an item.
     * This allows any item (including vanilla items) to have a rarity assigned.
     * When present, this takes priority over IRarityItem interface.
     */
    public static final Supplier<DataComponentType<LynxRarity>> RARITY =
            DATA_COMPONENTS.registerComponentType(
                    "rarity",
                    builder -> builder
                            .persistent(RARITY_CODEC)
                            .networkSynchronized(RARITY_STREAM_CODEC)
            );

    /**
     * Lore variant component - stores which lore variant (1-based) is assigned to an item.
     * When present, the item will display the specific lore variant in its tooltip.
     * When absent, no lore is displayed (item is "untagged").
     */
    public static final Supplier<DataComponentType<Integer>> LORE_VARIANT =
            DATA_COMPONENTS.registerComponentType(
                    "lore_variant",
                    builder -> builder
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.INT)
            );

    public static void register(IEventBus modEventBus) {
        DATA_COMPONENTS.register(modEventBus);
    }
}
