# Testing

## Running Tests

Unit tests (currently disabled due to NeoForge test framework issues):
```bash
./gradlew test
./gradlew test --tests "LynxRarityTest"
./gradlew test --tests "LynxRarityTest.testOrdinals"
```

GameTests:
```bash
./gradlew runGameTestServer
```

## Writing Unit Tests

Test structure in `src/test/java/` matching package structure:

```java
package com.kdecosta.lynx.rarity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LynxRarityTest {
    @Test
    void testColorMappings() {
        assertEquals(ChatFormatting.WHITE, LynxRarity.STANDARD.getColor());
    }
}
```

Naming: `testMethodName_condition_expectedResult`

## Writing GameTests

```java
package com.kdecosta.lynx.gametest;

import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.neoforge.gametest.GameTestHolder;

@GameTestHolder(Lynx.MODID)
public class RarityGameTests {
    @GameTest
    public static void testItemWithRarity(GameTestHelper helper) {
        // Test implementation
        helper.succeed();
    }

    @GameTest(timeoutTicks = 200)
    public static void longerTest(GameTestHelper helper) {
        helper.runAtTickTime(100, () -> {
            helper.succeed();
        });
    }
}
```

## What to Test

**Always test:**
- Public API methods
- Rarity assignments
- Registry entries

**Don't test:**
- Private methods (test through public API)
- Framework code
- Trivial getters/setters

## Note

Unit tests are disabled in `build.gradle` due to NeoForge test framework mod loading issues. Tests exist but cannot run until framework is fixed.
