# Code Standards

## Naming Conventions

**Classes:**
- Items: `<Name>Item`
- Blocks: `<Name>Block`
- Registries: `Lynx<Type>s`

**Fields/Methods:**
- Constants: `UPPER_SNAKE_CASE`
- Fields/Methods: `camelCase`

**Registry Names:**
- `snake_case` (e.g., `refined_sword`)

**Translation Keys:**
- Items: `item.lynx.<name>`
- Blocks: `block.lynx.<name>`
- Rarities: `rarity.lynx.<tier>`
- Lore: `lore.lynx.<rarity>.<variant>`

## Code Style

- **Indentation**: 2 spaces
- **Line Length**: Max 120 characters
- **Braces**: K&R style (opening brace on same line)
- **Javadoc**: All public classes and methods
- **Client code**: Must be in `client/` package

## Registration

Items:
```java
public static final DeferredItem<Item> EXAMPLE =
    LynxItems.registerWithRarity("example", LynxRarity.UNCOMMON);
```

Blocks:
```java
public static final DeferredBlock<Block> EXAMPLE_BLOCK =
    LynxBlocks.registerWithRarity("example_block", LynxRarity.REFINED,
        Block.Properties.of());
```
