# Developer Guide

This section contains technical documentation for developers working on the Lynx mod.

## Getting Started

1. Clone and run `./gradlew build`
2. Read [Architecture](architecture.md) and [Code Standards](code-standards.md)
3. See specific guides below for adding content

## Key Documentation

- **[Architecture Overview](architecture.md)** - Understand how the mod is organized
- **[Code Standards](code-standards.md)** - Follow our coding conventions
- **[Rarity System](rarity-system.md)** - Deep dive into the rarity implementation
- **[Adding Items](adding-items.md)** - Step-by-step guide for adding items
- **[Adding Blocks](adding-blocks.md)** - Step-by-step guide for adding blocks
- **[Data Generation](data-generation.md)** - Using NeoForge's data generation
- **[Testing](testing.md)** - Writing unit tests and GameTests

## Workflow

1. Create feature branch
2. Implement changes
3. Run `./gradlew build`
4. Submit PR

## Commands

```bash
./gradlew build          # Build
./gradlew runClient      # Run client
./gradlew runData        # Generate data
./gradlew test           # Run tests (currently disabled)
```
