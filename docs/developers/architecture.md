# Architecture

## Package Structure

```
com.kdecosta.lynx/
├── Lynx.java                      # Main mod entry point
├── LynxClient.java                # Client-side initialization
├── LynxConfig.java                # Configuration
├── registry/                      # DeferredRegister registries
│   ├── LynxItems.java
│   ├── LynxBlocks.java
│   ├── LynxDataComponents.java
│   └── LynxCreativeTabs.java
├── rarity/                        # Rarity system core
│   ├── LynxRarity.java            # Enum with 6 tiers
│   └── IRarityItem.java           # Interface for items with rarity
├── item/                          # Item classes
│   └── LynxItem.java              # Base item with IRarityItem
├── block/                         # Block classes
│   ├── LynxBlock.java             # Base block with rarity
│   └── LynxBlockItem.java         # BlockItem with IRarityItem
├── client/tooltip/                # Client-side tooltip rendering
│   ├── RarityTooltipHandler.java
│   └── RarityLoreResolver.java
├── data/                          # Data generation providers
│   ├── LynxDataGenerators.java
│   └── lang/LynxLanguageProvider.java
├── entity/
├── lib/
└── util/
```

## Key Systems

### Registry Pattern
Uses `DeferredRegister` for all content:
- `LynxItems`: Item registry with `registerWithRarity()` helper
- `LynxBlocks`: Block registry with `registerWithRarity()` helper
- `LynxDataComponents`: Custom data components (RARITY, LORE_VARIANT)
- Registered in `Lynx.java` constructor via `register(IEventBus)`

### Rarity System
1. **LynxRarity enum**: 6 tiers (Standard → Exotic) with ChatFormatting colors
2. **IRarityItem interface**: Items implement `getRarity()`
3. **DataComponents**: RARITY and LORE_VARIANT for runtime tagging
4. **RarityTooltipHandler**: Forge bus event handler (client-side) for tooltips
5. **RarityLoreResolver**: Resolves lore from lang files

Rarity resolution priority: DataComponent > IRarityItem interface

### Data Generation
- `LynxDataGenerators`: Registers providers via `@EventBusSubscriber`
- `LynxLanguageProvider`: Generates `en_us.json`
- Run: `./gradlew runData`

## Event Handling
- **Mod bus**: Registered in `Lynx.java` constructor
- **Forge bus**: `@EventBusSubscriber` annotation (e.g., `RarityTooltipHandler`)

## Design Principles
1. Data-driven (lang files, not hardcoded strings)
2. Client/server separation (client code in `client/` package)
3. DeferredRegister pattern for all registries
