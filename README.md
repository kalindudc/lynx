# Lynx

An exploration and looting-focused Minecraft mod for NeoForge that introduces a comprehensive rarity system and data-driven item customization.

## Features

- **Six-Tier Rarity System**: From Standard to Exotic, each rarity tier provides unique visual styling and lore
- **Data-Driven Design**: Customize lore and rarity properties through resource packs
- **NeoForge 1.21.4**: Built on NeoForge 21.4.147
- **Extensible Architecture**: Clean, modular codebase following NeoForge best practices

## Rarity Tiers

| Tier            | Color  | Description                   |
|-----------------|--------|-------------------------------|
| **Standard**    | White  | Vanilla-equivalent items      |
| **Uncommon**    | Aqua   | Slightly improved items       |
| **Refined**     | Blue   | Well-crafted items            |
| **Exceptional** | Purple | Superior quality              |
| **Legendary**   | Gold   | Rare and powerful             |
| **Exotic**      | Red    | Unique and extremely powerful |

## Quick Start

### For Users

**Requirements:**
- Minecraft 1.21.4
- NeoForge 21.4.147 or later
- Java 21

**Installation:**
1. Download the latest release from the releases page
2. Place the `.jar` file in your `mods/` folder
3. Launch Minecraft with NeoForge

**Documentation:**
- [User Guide](docs/users/README.md) - Installation and gameplay information
- [Rarity Guide](docs/users/rarity-guide.md) - Understanding the rarity system

### For Developers

**Quick Setup:**
```bash
git clone https://github.com/kalindudc/lynx.git
cd lynx
./gradlew build
./gradlew runClient
```

**Common Commands:**
```bash
./gradlew build          # Build the mod
./gradlew runClient      # Run client in development
./gradlew runServer      # Run server in development
./gradlew runData        # Generate data (lang files, models, etc.)
./gradlew test           # Run tests (currently disabled)
./gradlew runGameTestServer  # Run GameTests
```

**Documentation:**
- [Developer Guide](docs/developers/README.md) - Architecture and contribution guidelines
- [Architecture](docs/developers/architecture.md) - System design and package organization
- [Code Standards](docs/developers/code-standards.md) - Coding conventions
- [Rarity System](docs/developers/rarity-system.md) - Technical implementation details
- [Adding Items](docs/developers/adding-items.md) - How to add new items
- [Adding Blocks](docs/developers/adding-blocks.md) - How to add new blocks
- [Data Generation](docs/developers/data-generation.md) - Working with data generators
- [Testing](docs/developers/testing.md) - Writing and running tests

## Architecture Overview

### Package Structure

```
com.kdecosta.lynx/
├── Lynx.java                  # Main mod entry point
├── LynxClient.java            # Client-side initialization
├── registry/                  # DeferredRegister registries
│   ├── LynxItems.java         # Item registry with registerWithRarity()
│   ├── LynxBlocks.java        # Block registry with registerWithRarity()
│   ├── LynxDataComponents.java # RARITY and LORE_VARIANT components
│   └── LynxCreativeTabs.java
├── rarity/                    # Rarity system core
│   ├── LynxRarity.java        # Enum with 6 tiers
│   └── IRarityItem.java       # Interface for items with rarity
├── item/LynxItem.java         # Base item implementing IRarityItem
├── block/                     # Block classes
│   ├── LynxBlock.java
│   └── LynxBlockItem.java
├── client/tooltip/            # Client-side tooltip rendering
├── data/                      # Data generation providers
└── entity/, lib/, util/
```

### Key Systems

**Registry Pattern:**
- Items: `LynxItems.registerWithRarity(name, rarity)` - creates LynxItem automatically
- Blocks: `LynxBlocks.registerWithRarity(name, rarity, properties)` - creates LynxBlock
- BlockItems: Register separately in LynxItems using `LynxBlockItem`

**Rarity System:**
1. **LynxRarity Enum**: Six tiers with ChatFormatting colors
2. **IRarityItem Interface**: Items implement `getRarity()` for built-in rarity
3. **DataComponents**: RARITY and LORE_VARIANT for runtime tagging
4. **RarityTooltipHandler**: Forge bus event handler that:
   - Resolves rarity priority: DataComponent > IRarityItem interface
   - Prepends rarity tier to item name (e.g., "Exotic Diamond Sword")
   - Only shows lore if LORE_VARIANT DataComponent is set

**Data Generation:**
- Providers in `data/` package, registered via `@EventBusSubscriber`
- Run `./gradlew runData` to generate lang files, models, etc.
- Generated files in `src/generated/resources/` are auto-included in builds

## Code Standards

**Naming:**
- Classes: `<Name>Item`, `<Name>Block`, `Lynx<Type>s` for registries
- Fields/Methods: camelCase
- Constants: UPPER_SNAKE_CASE
- Registry Names: snake_case (e.g., `shard_legendary`)

**Translation Keys:**
- Items: `item.lynx.<name>`
- Blocks: `block.lynx.<name>`
- Rarities: `rarity.lynx.<tier>`
- Lore: `lore.lynx.<rarity>.<variant>` (e.g., `lore.lynx.exotic.1`)

**Code Style:**
- 2 spaces indentation, 120 char line length, K&R braces
- Javadoc for all public classes/methods
- Client-only code in `client/` package

## Project Configuration

- **Mod ID**: `lynx`
- **Version**: `0.1.0`
- **Minecraft**: `1.21.4`
- **NeoForge**: `21.4.147`
- **Java**: `21`
- **Package**: `com.kdecosta.lynx`

## Testing

Unit tests are currently disabled in `build.gradle` (line 209) due to NeoForge test framework issues. Tests exist in `src/test/java/` but cannot run until the framework is fixed.

GameTests work: `./gradlew runGameTestServer`

## License

This project is licensed under the GNU General Public License v3.0 - see the LICENSE file for details.

## Contributing

Contributions are welcome! Please read our [code standards](docs/developers/code-standards.md) and [architecture overview](docs/developers/architecture.md) before submitting pull requests.
