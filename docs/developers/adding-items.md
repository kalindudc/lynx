# Adding Items

## Quick Start

Add an item with rarity in `LynxItems.java`:

```java
public static final DeferredItem<Item> MY_ITEM =
    registerWithRarity("my_item", LynxRarity.REFINED);
```

This automatically gives the item rarity tooltips and color-coded display.

## Steps

1. **Register** in `LynxItems.java`
2. **Add translation** in `LynxLanguageProvider.java`
3. **Run data gen**: `./gradlew runData`
4. **Test**: `./gradlew runClient`

## Custom Items

For custom behavior, implement `IRarityItem`:

```java
public class CustomItem extends Item implements IRarityItem {
    private final LynxRarity rarity;

    public CustomItem(Properties properties, LynxRarity rarity) {
        super(properties);
        this.rarity = rarity;
    }

    @Override
    public LynxRarity getRarity() {
        return rarity;
    }
}
```

Register:

```java
public static final DeferredItem<Item> CUSTOM =
    ITEMS.register("custom_item",
        () -> new CustomItem(new Item.Properties(), LynxRarity.LEGENDARY));
```

## Rarity Tiers

- **STANDARD**: Vanilla-equivalent
- **UNCOMMON**: Slightly better
- **REFINED**: Notably improved
- **EXCEPTIONAL**: Significantly powerful
- **LEGENDARY**: Very rare and powerful
- **EXOTIC**: Game-changing

## Creative Tabs

Add items in `LynxCreativeTabs.java`:

```java
.displayItems((parameters, output) -> {
    output.accept(LynxItems.MY_ITEM.get());
})
```

## Examples

Food item:
```java
public static final DeferredItem<Item> EXOTIC_APPLE =
    registerWithRarity("exotic_apple", LynxRarity.EXOTIC);
```

Tool with custom class:
```java
public static final DeferredItem<SwordItem> LEGENDARY_SWORD =
    ITEMS.register("legendary_sword",
        () -> new SwordItem(Tiers.DIAMOND, ...) implements IRarityItem { ... });
```
