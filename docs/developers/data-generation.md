# Data Generation

## Quick Start

```bash
./gradlew runData
```

Generated files appear in `src/generated/resources/` and are automatically included in builds.

## NeoForge 1.21.4 Changes

**Important:** In NeoForge 1.21.4, data generation events were split:
- `GatherDataEvent.Client` - for client assets (lang files, models, textures)
- `GatherDataEvent.Server` - for server data (recipes, loot tables, tags)

## Registration

In `LynxDataGenerators.java`:

```java
public static void gatherClientData(GatherDataEvent.Client event) {
    event.addProvider(new LynxLanguageProvider(event.getGenerator().getPackOutput()));
    event.addProvider(new LynxItemModelProvider(event.getGenerator().getPackOutput(),
        event.getExistingFileHelper()));
}

public static void gatherServerData(GatherDataEvent.Server event) {
    event.addProvider(new LynxRecipeProvider(event.getGenerator().getPackOutput()));
}
```

Register in `Lynx.java` constructor:
```java
modEventBus.addListener(LynxDataGenerators::gatherClientData);
modEventBus.addListener(LynxDataGenerators::gatherServerData);
```

## Language Provider

In `LynxLanguageProvider.java`:

```java
@Override
protected void addTranslations() {
    add("item.lynx.my_item", "My Item");
    add(LynxRarity.LEGENDARY.getTranslationKey(), "Legendary");
    add(LynxRarity.LEGENDARY.getLoreKey(1), "Lore text here");
}
```

## Adding Providers

Block states:
```java
public class LynxBlockStateProvider extends BlockStateProvider {
    @Override
    protected void registerStatesAndModels() {
        simpleBlock(LynxBlocks.MY_BLOCK.get());
    }
}
```

Item models:
```java
public class LynxItemModelProvider extends ItemModelProvider {
    @Override
    protected void registerModels() {
        basicItem(LynxItems.MY_ITEM.get());
    }
}
```

Recipes:
```java
public class LynxRecipeProvider extends RecipeProvider {
    @Override
    protected void buildRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, LynxItems.MY_ITEM.get())
            .pattern("###")
            .define('#', Items.IRON_INGOT)
            .unlockedBy("has_iron", has(Items.IRON_INGOT))
            .save(output);
    }
}
```

## Output Location

```
src/generated/resources/
├── assets/lynx/
│   ├── lang/en_us.json
│   ├── models/
│   └── blockstates/
└── data/lynx/
    ├── loot_tables/
    ├── recipes/
    └── tags/
```
