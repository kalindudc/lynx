package com.kdecosta.lynx.config;

import net.neoforged.neoforge.common.ModConfigSpec;

/**
 * Configuration for the RPG stats system.
 * <p>
 * Defines all configurable values including:
 * - General settings (max level, system enable/disable)
 * - Per-stat XP costs and scaling factors
 * - Difficulty multipliers
 * - Starting stat values
 * <p>
 * Config file location: config/lynx-stats.toml
 */
public class StatsConfig {
  private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

  // ========== General Settings ==========

  public static final ModConfigSpec.BooleanValue ENABLE_STATS_SYSTEM;
  public static final ModConfigSpec.IntValue MAX_STAT_LEVEL;

  static {
    BUILDER.push("general");

    ENABLE_STATS_SYSTEM = BUILDER
            .comment("Enable or disable the entire stats system")
            .define("enableStatsSystem", true);

    MAX_STAT_LEVEL = BUILDER
            .comment("Maximum level cap for each stat (default: 256, like Dark Souls)")
            .defineInRange("maxStatLevel", 256, 1, 999);

    BUILDER.pop();
  }

  // ========== XP Costs ==========

  // Vitality
  public static final ModConfigSpec.IntValue VITALITY_BASE_COST;
  public static final ModConfigSpec.DoubleValue VITALITY_SCALING_FACTOR;

  // Endurance
  public static final ModConfigSpec.IntValue ENDURANCE_BASE_COST;
  public static final ModConfigSpec.DoubleValue ENDURANCE_SCALING_FACTOR;

  // Strength
  public static final ModConfigSpec.IntValue STRENGTH_BASE_COST;
  public static final ModConfigSpec.DoubleValue STRENGTH_SCALING_FACTOR;

  // Dexterity
  public static final ModConfigSpec.IntValue DEXTERITY_BASE_COST;
  public static final ModConfigSpec.DoubleValue DEXTERITY_SCALING_FACTOR;

  // Resistance
  public static final ModConfigSpec.IntValue RESISTANCE_BASE_COST;
  public static final ModConfigSpec.DoubleValue RESISTANCE_SCALING_FACTOR;

  // Intelligence
  public static final ModConfigSpec.IntValue INTELLIGENCE_BASE_COST;
  public static final ModConfigSpec.DoubleValue INTELLIGENCE_SCALING_FACTOR;

  // Empathy
  public static final ModConfigSpec.IntValue EMPATHY_BASE_COST;
  public static final ModConfigSpec.DoubleValue EMPATHY_SCALING_FACTOR;

  static {
    BUILDER.push("xpCosts");
    BUILDER.comment("XP cost formula: baseCost * (scalingFactor ^ currentLevel) * difficultyMultiplier");

    // Vitality
    BUILDER.push("vitality");
    VITALITY_BASE_COST = BUILDER
            .comment("Base XP cost for leveling up Vitality (default: 5)")
            .defineInRange("baseCost", 5, 1, 100);
    VITALITY_SCALING_FACTOR = BUILDER
            .comment("Scaling factor for Vitality XP costs (default: 1.05)")
            .defineInRange("scalingFactor", 1.05, 1.0, 2.0);
    BUILDER.pop();

    // Endurance
    BUILDER.push("endurance");
    ENDURANCE_BASE_COST = BUILDER
            .comment("Base XP cost for leveling up Endurance (default: 5)")
            .defineInRange("baseCost", 5, 1, 100);
    ENDURANCE_SCALING_FACTOR = BUILDER
            .comment("Scaling factor for Endurance XP costs (default: 1.05)")
            .defineInRange("scalingFactor", 1.05, 1.0, 2.0);
    BUILDER.pop();

    // Strength
    BUILDER.push("strength");
    STRENGTH_BASE_COST = BUILDER
            .comment("Base XP cost for leveling up Strength (default: 5)")
            .defineInRange("baseCost", 5, 1, 100);
    STRENGTH_SCALING_FACTOR = BUILDER
            .comment("Scaling factor for Strength XP costs (default: 1.05)")
            .defineInRange("scalingFactor", 1.05, 1.0, 2.0);
    BUILDER.pop();

    // Dexterity
    BUILDER.push("dexterity");
    DEXTERITY_BASE_COST = BUILDER
            .comment("Base XP cost for leveling up Dexterity (default: 5)")
            .defineInRange("baseCost", 5, 1, 100);
    DEXTERITY_SCALING_FACTOR = BUILDER
            .comment("Scaling factor for Dexterity XP costs (default: 1.05)")
            .defineInRange("scalingFactor", 1.05, 1.0, 2.0);
    BUILDER.pop();

    // Resistance
    BUILDER.push("resistance");
    RESISTANCE_BASE_COST = BUILDER
            .comment("Base XP cost for leveling up Resistance (default: 5)")
            .defineInRange("baseCost", 5, 1, 100);
    RESISTANCE_SCALING_FACTOR = BUILDER
            .comment("Scaling factor for Resistance XP costs (default: 1.05)")
            .defineInRange("scalingFactor", 1.05, 1.0, 2.0);
    BUILDER.pop();

    // Intelligence
    BUILDER.push("intelligence");
    INTELLIGENCE_BASE_COST = BUILDER
            .comment("Base XP cost for leveling up Intelligence (default: 5)")
            .defineInRange("baseCost", 5, 1, 100);
    INTELLIGENCE_SCALING_FACTOR = BUILDER
            .comment("Scaling factor for Intelligence XP costs (default: 1.05)")
            .defineInRange("scalingFactor", 1.05, 1.0, 2.0);
    BUILDER.pop();

    // Empathy
    BUILDER.push("empathy");
    EMPATHY_BASE_COST = BUILDER
            .comment("Base XP cost for leveling up Empathy (default: 5)")
            .defineInRange("baseCost", 5, 1, 100);
    EMPATHY_SCALING_FACTOR = BUILDER
            .comment("Scaling factor for Empathy XP costs (default: 1.05)")
            .defineInRange("scalingFactor", 1.05, 1.0, 2.0);
    BUILDER.pop();

    BUILDER.pop(); // xpCosts
  }

  // ========== Difficulty Multipliers ==========

  public static final ModConfigSpec.DoubleValue DIFFICULTY_PEACEFUL;
  public static final ModConfigSpec.DoubleValue DIFFICULTY_EASY;
  public static final ModConfigSpec.DoubleValue DIFFICULTY_NORMAL;
  public static final ModConfigSpec.DoubleValue DIFFICULTY_HARD;

  static {
    BUILDER.push("difficulty");
    BUILDER.comment("XP cost multipliers based on world difficulty");

    DIFFICULTY_PEACEFUL = BUILDER
            .comment("XP cost multiplier for Peaceful difficulty (default: 0.8)")
            .defineInRange("peaceful", 0.8, 0.1, 10.0);

    DIFFICULTY_EASY = BUILDER
            .comment("XP cost multiplier for Easy difficulty (default: 1.0)")
            .defineInRange("easy", 1.0, 0.1, 10.0);

    DIFFICULTY_NORMAL = BUILDER
            .comment("XP cost multiplier for Normal difficulty (default: 1.2)")
            .defineInRange("normal", 1.2, 0.1, 10.0);

    DIFFICULTY_HARD = BUILDER
            .comment("XP cost multiplier for Hard difficulty (default: 1.5)")
            .defineInRange("hard", 1.5, 0.1, 10.0);

    BUILDER.pop();
  }

  // ========== Starting Values ==========

  public static final ModConfigSpec.IntValue STARTING_VITALITY;
  public static final ModConfigSpec.IntValue STARTING_ENDURANCE;
  public static final ModConfigSpec.IntValue STARTING_STRENGTH;
  public static final ModConfigSpec.IntValue STARTING_DEXTERITY;
  public static final ModConfigSpec.IntValue STARTING_RESISTANCE;
  public static final ModConfigSpec.IntValue STARTING_INTELLIGENCE;
  public static final ModConfigSpec.IntValue STARTING_EMPATHY;

  static {
    BUILDER.push("starting");
    BUILDER.comment("Starting values for each stat (default: 0 for all stats)");

    STARTING_VITALITY = BUILDER
            .comment("Starting Vitality level (default: 0)")
            .defineInRange("vitality", 0, 0, 999);

    STARTING_ENDURANCE = BUILDER
            .comment("Starting Endurance level (default: 0)")
            .defineInRange("endurance", 0, 0, 999);

    STARTING_STRENGTH = BUILDER
            .comment("Starting Strength level (default: 0)")
            .defineInRange("strength", 0, 0, 999);

    STARTING_DEXTERITY = BUILDER
            .comment("Starting Dexterity level (default: 0)")
            .defineInRange("dexterity", 0, 0, 999);

    STARTING_RESISTANCE = BUILDER
            .comment("Starting Resistance level (default: 0)")
            .defineInRange("resistance", 0, 0, 999);

    STARTING_INTELLIGENCE = BUILDER
            .comment("Starting Intelligence level (default: 0)")
            .defineInRange("intelligence", 0, 0, 999);

    STARTING_EMPATHY = BUILDER
            .comment("Starting Empathy level (default: 0)")
            .defineInRange("empathy", 0, 0, 999);

    BUILDER.pop();
  }

  // ========== Build Spec ==========

  public static final ModConfigSpec SPEC = BUILDER.build();

  /**
   * Gets the base XP cost for a stat by name.
   *
   * @param statName The stat name (lowercase)
   * @return The base XP cost config value
   */
  public static ModConfigSpec.IntValue getBaseCost(String statName) {
    return switch (statName.toLowerCase()) {
      case "vitality" -> VITALITY_BASE_COST;
      case "endurance" -> ENDURANCE_BASE_COST;
      case "strength" -> STRENGTH_BASE_COST;
      case "dexterity" -> DEXTERITY_BASE_COST;
      case "resistance" -> RESISTANCE_BASE_COST;
      case "intelligence" -> INTELLIGENCE_BASE_COST;
      case "empathy" -> EMPATHY_BASE_COST;
      default -> throw new IllegalArgumentException("Unknown stat: " + statName);
    };
  }

  /**
   * Gets the scaling factor for a stat by name.
   *
   * @param statName The stat name (lowercase)
   * @return The scaling factor config value
   */
  public static ModConfigSpec.DoubleValue getScalingFactor(String statName) {
    return switch (statName.toLowerCase()) {
      case "vitality" -> VITALITY_SCALING_FACTOR;
      case "endurance" -> ENDURANCE_SCALING_FACTOR;
      case "strength" -> STRENGTH_SCALING_FACTOR;
      case "dexterity" -> DEXTERITY_SCALING_FACTOR;
      case "resistance" -> RESISTANCE_SCALING_FACTOR;
      case "intelligence" -> INTELLIGENCE_SCALING_FACTOR;
      case "empathy" -> EMPATHY_SCALING_FACTOR;
      default -> throw new IllegalArgumentException("Unknown stat: " + statName);
    };
  }

  /**
   * Gets the starting value for a stat by name.
   *
   * @param statName The stat name (lowercase)
   * @return The starting value config value
   */
  public static ModConfigSpec.IntValue getStartingValue(String statName) {
    return switch (statName.toLowerCase()) {
      case "vitality" -> STARTING_VITALITY;
      case "endurance" -> STARTING_ENDURANCE;
      case "strength" -> STARTING_STRENGTH;
      case "dexterity" -> STARTING_DEXTERITY;
      case "resistance" -> STARTING_RESISTANCE;
      case "intelligence" -> STARTING_INTELLIGENCE;
      case "empathy" -> STARTING_EMPATHY;
      default -> throw new IllegalArgumentException("Unknown stat: " + statName);
    };
  }

  /**
   * Gets the difficulty multiplier for a difficulty level.
   *
   * @param difficulty The difficulty name (lowercase)
   * @return The difficulty multiplier
   */
  public static double getDifficultyMultiplier(String difficulty) {
    return switch (difficulty.toLowerCase()) {
      case "peaceful" -> DIFFICULTY_PEACEFUL.get();
      case "easy" -> DIFFICULTY_EASY.get();
      case "normal" -> DIFFICULTY_NORMAL.get();
      case "hard" -> DIFFICULTY_HARD.get();
      default -> 1.0; // Default fallback
    };
  }
}
