# Rarity System

Technical details about the six-tier rarity system implementation.

## Rarity Tiers

| Tier        | Enum Value    | Color  | ChatFormatting | Ordinal |
|-------------|---------------|--------|----------------|---------|
| Standard    | `STANDARD`    | White  | `WHITE`        | 0       |
| Uncommon    | `UNCOMMON`    | Aqua   | `AQUA`         | 1       |
| Refined     | `REFINED`     | Blue   | `BLUE`         | 2       |
| Exceptional | `EXCEPTIONAL` | Purple | `LIGHT_PURPLE` | 3       |
| Legendary   | `LEGENDARY`   | Gold   | `GOLD`         | 4       |
| Exotic      | `EXOTIC`      | Red    | `RED`          | 5       |

## Components

### LynxRarity Enum
Defines six tiers with colors and translation keys (`rarity/LynxRarity.java`).

### IRarityItem Interface
Items implement this to have built-in rarity:
```java
public interface IRarityItem {
    LynxRarity getRarity();
}
```

### Rarity Resolution Priority

`RarityTooltipHandler` resolves rarity in this order:
1. **RARITY DataComponent** on ItemStack (allows tagging any item, including vanilla)
2. **IRarityItem interface** (built-in rarity for mod items)

### Tooltip Behavior

- Item name is prefixed with rarity tier (e.g., "Exotic Diamond Sword")
- Entire name appears in rarity color
- Lore only shows if item has **LORE_VARIANT DataComponent** set

### RarityLoreResolver

Resolves lore from translation keys:
```java
Component lore = RarityLoreResolver.getLore(LynxRarity.LEGENDARY, 1);
```

Checks for keys like `lore.lynx.legendary.1`, `lore.lynx.legendary.2`, etc.

## Assigning Rarity

Using `LynxItem`:
```java
public static final DeferredItem<Item> MY_ITEM =
    LynxItems.registerWithRarity("my_item", LynxRarity.LEGENDARY);
```

Custom classes implement `IRarityItem`:
```java
public class CustomSword extends SwordItem implements IRarityItem {
    private final LynxRarity rarity;

    public CustomSword(Properties properties, LynxRarity rarity) {
        super(properties);
        this.rarity = rarity;
    }

    @Override
    public LynxRarity getRarity() {
        return rarity;
    }
}
```

Using DataComponents (for any item):
```java
ItemStack stack = new ItemStack(Items.DIAMOND_SWORD);
stack.set(LynxDataComponents.RARITY.get(), LynxRarity.EXOTIC);
stack.set(LynxDataComponents.LORE_VARIANT.get(), 1); // Optional: show lore
```

## Lore Customization

Translation key format: `lore.lynx.<rarity>.<variant>`

Examples:
- `lore.lynx.legendary.1`: "A legendary item of immense power."
- `lore.lynx.legendary.2`: "Stories are told of this magnificent artifact."

Add in `LynxLanguageProvider`:
```java
add(LynxRarity.LEGENDARY.getLoreKey(1), "Custom lore text");
```

Then run `./gradlew runData`.
