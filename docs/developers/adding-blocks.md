# Adding Blocks

## Quick Start

Register block in `LynxBlocks.java`:

```java
public static final DeferredBlock<Block> MY_BLOCK =
    registerWithRarity("my_block", LynxRarity.REFINED,
        Block.Properties.of().strength(3.0f));
```

Then register BlockItem in `LynxItems.java`:

```java
public static final DeferredItem<BlockItem> MY_BLOCK_ITEM =
    ITEMS.register("my_block",
        () -> new LynxBlockItem(LynxBlocks.MY_BLOCK.get(),
            new Item.Properties(), LynxRarity.REFINED));
```

## Steps

1. **Register block** in `LynxBlocks.java`
2. **Register BlockItem** in `LynxItems.java` using `LynxBlockItem`
3. **Add translation** in `LynxLanguageProvider.java`
4. **Run data gen**: `./gradlew runData`

## Custom Blocks

For custom behavior, extend `LynxBlock` or use `Block` with rarity field:

```java
public class CustomBlock extends LynxBlock {
    public CustomBlock(Properties properties, LynxRarity rarity) {
        super(properties, rarity);
        // Add custom behavior
    }
}
```

## Examples

Ore block:
```java
public static final DeferredBlock<Block> LEGENDARY_ORE =
    registerWithRarity("legendary_ore", LynxRarity.LEGENDARY,
        Block.Properties.of().strength(5.0f).requiresCorrectToolForDrops());
```

Glowing block:
```java
public static final DeferredBlock<Block> LIGHT_BLOCK =
    registerWithRarity("light_block", LynxRarity.UNCOMMON,
        Block.Properties.of().lightLevel(state -> 15));
```

## BlockItem with Rarity

Use `LynxBlockItem` (already implements `IRarityItem`):

```java
public static final DeferredItem<BlockItem> MY_BLOCK_ITEM =
    ITEMS.register("my_block", () ->
        new LynxBlockItem(LynxBlocks.MY_BLOCK.get(),
            new Item.Properties(), LynxRarity.REFINED));
```
