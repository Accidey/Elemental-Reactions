package com.xulai.elementalcraft.config;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.config.ModConfig;

public class ElementalVisualConfig {

    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue FIRE_MELEE_ENABLED;
    public static final ForgeConfigSpec.BooleanValue FIRE_RANGED_ENABLED;
    public static final ForgeConfigSpec.BooleanValue NATURE_MELEE_ENABLED;
    public static final ForgeConfigSpec.BooleanValue NATURE_RANGED_ENABLED;
    public static final ForgeConfigSpec.BooleanValue THUNDER_MELEE_ENABLED;
    public static final ForgeConfigSpec.BooleanValue THUNDER_RANGED_ENABLED;

    public static final ForgeConfigSpec.BooleanValue STATIC_SHOCK_AURA_ENABLED;

    public static final ForgeConfigSpec.BooleanValue SCORCHED_AURA_ENABLED;

    public static final ForgeConfigSpec.BooleanValue FROSTBITE_AURA_ENABLED;

    public static final ForgeConfigSpec.BooleanValue PARALYSIS_VISUAL_ENABLED;
    public static final ForgeConfigSpec.IntValue PARALYSIS_SPIRAL_BASE_COUNT;
    public static final ForgeConfigSpec.IntValue PARALYSIS_SPIRAL_COUNT_PER_STACK;
    public static final ForgeConfigSpec.DoubleValue PARALYSIS_SPIRAL_RADIUS;
    public static final ForgeConfigSpec.DoubleValue PARALYSIS_SPIRAL_ROTATION_SPEED;
    public static final ForgeConfigSpec.DoubleValue PARALYSIS_SPIRAL_RISE_SPEED;
    public static final ForgeConfigSpec.DoubleValue PARALYSIS_DUST_CHANCE;
    public static final ForgeConfigSpec.IntValue PARALYSIS_DUST_COUNT_MIN;
    public static final ForgeConfigSpec.IntValue PARALYSIS_DUST_COUNT_MAX;
    public static final ForgeConfigSpec.DoubleValue PARALYSIS_DUST_SIZE;
    public static final ForgeConfigSpec.DoubleValue PARALYSIS_SPARK_CHANCE;
    public static final ForgeConfigSpec.IntValue PARALYSIS_SPARK_COUNT;

    public static final ForgeConfigSpec.BooleanValue FROST_MELEE_ENABLED;
    public static final ForgeConfigSpec.BooleanValue FROST_RANGED_ENABLED;

    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_RADIUS;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_BASE_ANGLE_DEGREES;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_ANGLE_MULTIPLIER_BASE;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_ANGLE_MULTIPLIER_PER_TIER;
    public static final ForgeConfigSpec.IntValue FROST_MELEE_PARTICLE_COUNT_BASE;
    public static final ForgeConfigSpec.IntValue FROST_MELEE_PARTICLE_COUNT_OFFSET;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_WAVE_AMPLITUDE;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_WAVE_FREQUENCY;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_GLOW_CHANCE_TIER2;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_SHARD_CHANCE_TIER3;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_MIST_CHANCE_TIER3;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_ASH_CHANCE_TIER4;
    public static final ForgeConfigSpec.BooleanValue FROST_MELEE_MIST_LINE_ENABLED;
    public static final ForgeConfigSpec.DoubleValue FROST_MELEE_MIST_LINE_STEP_FACTOR;

    public static final ForgeConfigSpec.DoubleValue FROST_RANGED_CONE_MAX_RADIUS;
    public static final ForgeConfigSpec.DoubleValue FROST_RANGED_BACK_OFFSET_START;
    public static final ForgeConfigSpec.DoubleValue FROST_RANGED_ROTATION_SPEED;
    public static final ForgeConfigSpec.IntValue FROST_RANGED_ACTIVATION_INTERVAL;
    public static final ForgeConfigSpec.IntValue FROST_RANGED_HELIX_COUNT_PER_TIER;
    public static final ForgeConfigSpec.IntValue FROST_RANGED_RING_PARTICLE_COUNT;
    public static final ForgeConfigSpec.BooleanValue FROST_RANGED_INNER_CORE_ENABLED;
    public static final ForgeConfigSpec.IntValue FROST_RANGED_INNER_CORE_COUNT;
    public static final ForgeConfigSpec.IntValue FROST_RANGED_INNER_DELAY_TICKS;
    public static final ForgeConfigSpec.DoubleValue FROST_RANGED_INNER_RADIUS_FACTOR;
    public static final ForgeConfigSpec.BooleanValue FROST_RANGED_TAIL_MIST_ENABLED;
    public static final ForgeConfigSpec.IntValue FROST_RANGED_TAIL_MIST_COUNT;
    public static final ForgeConfigSpec.DoubleValue FROST_RANGED_TAIL_MIST_SPREAD;
    public static final ForgeConfigSpec.BooleanValue FROST_RANGED_TAIL_SHARD_ENABLED;
    public static final ForgeConfigSpec.IntValue FROST_RANGED_TAIL_SHARD_COUNT;
    public static final ForgeConfigSpec.DoubleValue FROST_RANGED_TAIL_SHARD_SPREAD;

    public static final ForgeConfigSpec.IntValue FROST_IMPACT_SNOWFLAKE_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue FROST_IMPACT_SNOWFLAKE_SPREAD;
    public static final ForgeConfigSpec.DoubleValue FROST_IMPACT_SNOWFLAKE_SPEED;
    public static final ForgeConfigSpec.IntValue FROST_IMPACT_SHARD_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue FROST_IMPACT_SHARD_SPREAD;
    public static final ForgeConfigSpec.DoubleValue FROST_IMPACT_SHARD_SPEED;
    public static final ForgeConfigSpec.BooleanValue FROST_IMPACT_GLOW_ENABLED;
    public static final ForgeConfigSpec.IntValue FROST_IMPACT_GLOW_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue FROST_IMPACT_GLOW_SPREAD;
    public static final ForgeConfigSpec.BooleanValue FROST_IMPACT_MIST_ENABLED;
    public static final ForgeConfigSpec.IntValue FROST_IMPACT_MIST_COUNT;
    public static final ForgeConfigSpec.DoubleValue FROST_IMPACT_MIST_SPREAD;
    public static final ForgeConfigSpec.DoubleValue FROST_IMPACT_MIST_SPEED;
    public static final ForgeConfigSpec.BooleanValue FROST_IMPACT_BLIZZARD_ENABLED;
    public static final ForgeConfigSpec.IntValue FROST_IMPACT_BLIZZARD_RING_COUNT;
    public static final ForgeConfigSpec.DoubleValue FROST_IMPACT_BLIZZARD_RING_RADIUS;
    public static final ForgeConfigSpec.IntValue FROST_IMPACT_BLIZZARD_MIST_COUNT;

    public static final ForgeConfigSpec.IntValue FROST_COUNTER_CLOUD_INTERVAL;

    public static final ForgeConfigSpec.BooleanValue GLOBAL_VISIBILITY_CHECK_ENABLED;
    public static final ForgeConfigSpec.DoubleValue GLOBAL_VIEW_DISTANCE_MULTIPLIER;

    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_RADIUS;
    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_BASE_ANGLE_DEGREES;
    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_ANGLE_MULTIPLIER_BASE;
    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_ANGLE_MULTIPLIER_PER_TIER;
    public static final ForgeConfigSpec.IntValue FIRE_MELEE_PARTICLE_COUNT_BASE;
    public static final ForgeConfigSpec.IntValue FIRE_MELEE_PARTICLE_COUNT_OFFSET;
    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_WAVE_AMPLITUDE;
    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_WAVE_FREQUENCY;
    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_SOUL_FLAME_CHANCE;
    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_LAVA_CHANCE;
    public static final ForgeConfigSpec.DoubleValue FIRE_MELEE_SOUL_CHANCE;
    public static final ForgeConfigSpec.BooleanValue FIRE_MELEE_ENABLE_SOUL_FLAME;
    public static final ForgeConfigSpec.BooleanValue FIRE_MELEE_ENABLE_LAVA;
    public static final ForgeConfigSpec.BooleanValue FIRE_MELEE_ENABLE_SOUL;

    public static final ForgeConfigSpec.DoubleValue FIRE_RANGED_CONE_MAX_RADIUS;
    public static final ForgeConfigSpec.DoubleValue FIRE_RANGED_BACK_OFFSET_START;
    public static final ForgeConfigSpec.DoubleValue FIRE_RANGED_ROTATION_SPEED;
    public static final ForgeConfigSpec.DoubleValue FIRE_RANGED_INNER_RADIUS_FACTOR;
    public static final ForgeConfigSpec.IntValue FIRE_RANGED_INNER_DELAY_TICKS;
    public static final ForgeConfigSpec.IntValue FIRE_RANGED_ACTIVATION_INTERVAL;
    public static final ForgeConfigSpec.BooleanValue FIRE_RANGED_OUTER_REVERSE_ROTATION;
    public static final ForgeConfigSpec.BooleanValue FIRE_RANGED_INNER_REVERSE_ROTATION;
    public static final ForgeConfigSpec.IntValue FIRE_RANGED_OUTER_HELIX_COUNT_PER_TIER;
    public static final ForgeConfigSpec.IntValue FIRE_RANGED_INNER_HELIX_COUNT_PER_TIER;
    public static final ForgeConfigSpec.IntValue FIRE_RANGED_TRAIL_LAVA_PARTICLE_COUNT;
    public static final ForgeConfigSpec.IntValue FIRE_RANGED_TRAIL_SOUL_PARTICLE_COUNT;
    public static final ForgeConfigSpec.DoubleValue FIRE_RANGED_TRAIL_LAVA_SPREAD;
    public static final ForgeConfigSpec.DoubleValue FIRE_RANGED_TRAIL_SOUL_SPREAD;
    public static final ForgeConfigSpec.BooleanValue FIRE_RANGED_ENABLE_OUTER_HELIX;
    public static final ForgeConfigSpec.BooleanValue FIRE_RANGED_ENABLE_INNER_HELIX;
    public static final ForgeConfigSpec.BooleanValue FIRE_RANGED_ENABLE_TRAIL_PARTICLES;

    public static final ForgeConfigSpec.IntValue FIRE_IMPACT_FLAME_PARTICLE_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue FIRE_IMPACT_FLAME_SPREAD;
    public static final ForgeConfigSpec.BooleanValue FIRE_IMPACT_LAVA_ENABLED;
    public static final ForgeConfigSpec.IntValue FIRE_IMPACT_LAVA_PARTICLE_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue FIRE_IMPACT_LAVA_SPREAD;
    public static final ForgeConfigSpec.BooleanValue FIRE_IMPACT_SOUL_FLAME_ENABLED;
    public static final ForgeConfigSpec.IntValue FIRE_IMPACT_SOUL_FLAME_COUNT;
    public static final ForgeConfigSpec.DoubleValue FIRE_IMPACT_SOUL_FLAME_SPREAD;
    public static final ForgeConfigSpec.BooleanValue FIRE_IMPACT_CAMPFIRE_SMOKE_ENABLED;
    public static final ForgeConfigSpec.IntValue FIRE_IMPACT_SMOKE_COUNT;
    public static final ForgeConfigSpec.DoubleValue FIRE_IMPACT_SMOKE_SPREAD_XZ;
    public static final ForgeConfigSpec.DoubleValue FIRE_IMPACT_SMOKE_SPREAD_Y;

    public static final ForgeConfigSpec.BooleanValue FIRE_MOB_ENABLED;
    public static final ForgeConfigSpec.IntValue FIRE_MOB_PARTICLES_PER_TIER;
    public static final ForgeConfigSpec.BooleanValue FIRE_MOB_HIDE_WHEN_INVISIBLE;
    public static final ForgeConfigSpec.BooleanValue FIRE_MOB_HIDE_SELF_FIRST_PERSON;

    public static final ForgeConfigSpec.BooleanValue NATURE_MOB_ENABLED;
    public static final ForgeConfigSpec.IntValue NATURE_MOB_PARTICLES_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue NATURE_MOB_SPAWN_HEIGHT_OFFSET;
    public static final ForgeConfigSpec.DoubleValue NATURE_MOB_HORIZONTAL_SPEED;
    public static final ForgeConfigSpec.BooleanValue NATURE_MOB_HIDE_WHEN_INVISIBLE;
    public static final ForgeConfigSpec.BooleanValue NATURE_MOB_HIDE_SELF_FIRST_PERSON;

    public static final ForgeConfigSpec.BooleanValue THUNDER_MOB_ENABLED;
    public static final ForgeConfigSpec.IntValue THUNDER_MOB_PARTICLES_PER_TIER;
    public static final ForgeConfigSpec.IntValue THUNDER_MOB_SPAWN_INTERVAL;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MOB_RADIUS;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MOB_HEIGHT_OFFSET;
    public static final ForgeConfigSpec.BooleanValue THUNDER_MOB_HIDE_WHEN_INVISIBLE;
    public static final ForgeConfigSpec.BooleanValue THUNDER_MOB_HIDE_SELF_FIRST_PERSON;

    public static final ForgeConfigSpec.BooleanValue FROST_MOB_ENABLED;
    public static final ForgeConfigSpec.IntValue FROST_MOB_PARTICLES_PER_TIER;
    public static final ForgeConfigSpec.BooleanValue FROST_MOB_HIDE_WHEN_INVISIBLE;
    public static final ForgeConfigSpec.BooleanValue FROST_MOB_HIDE_SELF_FIRST_PERSON;

    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_RADIUS;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_BASE_ANGLE_DEGREES;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_ANGLE_MULTIPLIER_BASE;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_ANGLE_MULTIPLIER_PER_TIER;
    public static final ForgeConfigSpec.IntValue NATURE_MELEE_PARTICLE_COUNT_BASE;
    public static final ForgeConfigSpec.IntValue NATURE_MELEE_PARTICLE_COUNT_OFFSET;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_WAVE_AMPLITUDE;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_WAVE_FREQUENCY;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_COMPOSTER_SPEED_XZ;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_SPORE_BLOSSOM_CHANCE;
    public static final ForgeConfigSpec.BooleanValue NATURE_MELEE_CHERRY_LEAVES_ENABLED;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_CHERRY_LEAVES_CHANCE;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_CHERRY_LEAVES_MIN_PROGRESS;
    public static final ForgeConfigSpec.BooleanValue NATURE_MELEE_WAX_ON_ENABLED;
    public static final ForgeConfigSpec.DoubleValue NATURE_MELEE_WAX_ON_MIN_PROGRESS;

    public static final ForgeConfigSpec.DoubleValue NATURE_RANGED_CONE_MAX_RADIUS;
    public static final ForgeConfigSpec.DoubleValue NATURE_RANGED_BACK_OFFSET_START;
    public static final ForgeConfigSpec.DoubleValue NATURE_RANGED_ROTATION_SPEED;
    public static final ForgeConfigSpec.IntValue NATURE_RANGED_OUTER_HELIX_COUNT_PER_TIER;
    public static final ForgeConfigSpec.IntValue NATURE_RANGED_ACTIVATION_INTERVAL;
    public static final ForgeConfigSpec.IntValue NATURE_RANGED_TAIL_HELIX_COUNT_PER_TIER;
    public static final ForgeConfigSpec.IntValue NATURE_RANGED_TAIL_DELAY_TICKS;
    public static final ForgeConfigSpec.DoubleValue NATURE_RANGED_TAIL_RADIUS_FACTOR;
    public static final ForgeConfigSpec.BooleanValue NATURE_RANGED_OUTER_REVERSE_ROTATION;
    public static final ForgeConfigSpec.BooleanValue NATURE_RANGED_TAIL_REVERSE_ROTATION;
    public static final ForgeConfigSpec.IntValue NATURE_RANGED_MAIN_PARTICLE_COUNT;
    public static final ForgeConfigSpec.IntValue NATURE_RANGED_TAIL_PARTICLE_COUNT;
    public static final ForgeConfigSpec.BooleanValue NATURE_RANGED_CENTER_PARTICLE_ENABLED;
    public static final ForgeConfigSpec.IntValue NATURE_RANGED_CENTER_PARTICLE_COUNT;

    public static final ForgeConfigSpec.IntValue NATURE_IMPACT_HAPPY_VILLAGER_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue NATURE_IMPACT_HAPPY_VILLAGER_SPREAD;
    public static final ForgeConfigSpec.DoubleValue NATURE_IMPACT_HAPPY_VILLAGER_SPEED;
    public static final ForgeConfigSpec.BooleanValue NATURE_IMPACT_SPORE_BLOSSOM_ENABLED;
    public static final ForgeConfigSpec.IntValue NATURE_IMPACT_SPORE_BLOSSOM_COUNT;
    public static final ForgeConfigSpec.DoubleValue NATURE_IMPACT_SPORE_BLOSSOM_SPREAD_XZ;
    public static final ForgeConfigSpec.DoubleValue NATURE_IMPACT_SPORE_BLOSSOM_SPREAD_Y;
    public static final ForgeConfigSpec.DoubleValue NATURE_IMPACT_SPORE_BLOSSOM_SPEED;
    public static final ForgeConfigSpec.BooleanValue NATURE_IMPACT_CHERRY_LEAVES_ENABLED;
    public static final ForgeConfigSpec.IntValue NATURE_IMPACT_CHERRY_LEAVES_COUNT;
    public static final ForgeConfigSpec.DoubleValue NATURE_IMPACT_CHERRY_LEAVES_SPREAD_XZ;
    public static final ForgeConfigSpec.DoubleValue NATURE_IMPACT_CHERRY_LEAVES_SPREAD_Y;
    public static final ForgeConfigSpec.DoubleValue NATURE_IMPACT_CHERRY_LEAVES_SPEED;

    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_RADIUS;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_BASE_ANGLE_DEGREES;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_ANGLE_MULTIPLIER_BASE;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_ANGLE_MULTIPLIER_PER_TIER;
    public static final ForgeConfigSpec.IntValue THUNDER_MELEE_PARTICLE_COUNT_BASE;
    public static final ForgeConfigSpec.IntValue THUNDER_MELEE_PARTICLE_COUNT_OFFSET;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_FORWARD_OFFSET_FACTOR;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_FALL_SPEED;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_GLOW_CHANCE_TIER2;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_REVERSE_PORTAL_CHANCE_TIER3;
    public static final ForgeConfigSpec.BooleanValue THUNDER_MELEE_ARC_LINE_ENABLED;
    public static final ForgeConfigSpec.DoubleValue THUNDER_MELEE_ARC_LINE_STEP_FACTOR;

    public static final ForgeConfigSpec.DoubleValue THUNDER_RANGED_CONE_MAX_RADIUS;
    public static final ForgeConfigSpec.DoubleValue THUNDER_RANGED_BACK_OFFSET_START;
    public static final ForgeConfigSpec.DoubleValue THUNDER_RANGED_ROTATION_SPEED;
    public static final ForgeConfigSpec.IntValue THUNDER_RANGED_HELIX_COUNT_PER_TIER;
    public static final ForgeConfigSpec.IntValue THUNDER_RANGED_ACTIVATION_INTERVAL;
    public static final ForgeConfigSpec.IntValue THUNDER_RANGED_MAIN_PARTICLE_COUNT;
    public static final ForgeConfigSpec.BooleanValue THUNDER_RANGED_TAIL_END_ROD_ENABLED;
    public static final ForgeConfigSpec.IntValue THUNDER_RANGED_TAIL_END_ROD_COUNT;
    public static final ForgeConfigSpec.BooleanValue THUNDER_RANGED_TAIL_REVERSE_PORTAL_ENABLED;
    public static final ForgeConfigSpec.IntValue THUNDER_RANGED_TAIL_REVERSE_PORTAL_GROUPS;
    public static final ForgeConfigSpec.IntValue THUNDER_RANGED_TAIL_REVERSE_PORTAL_COUNT;
    public static final ForgeConfigSpec.DoubleValue THUNDER_RANGED_TAIL_REVERSE_PORTAL_SPREAD;
    public static final ForgeConfigSpec.BooleanValue THUNDER_RANGED_TAIL_DRAGON_BREATH_ENABLED;
    public static final ForgeConfigSpec.IntValue THUNDER_RANGED_TAIL_DRAGON_BREATH_GROUPS;
    public static final ForgeConfigSpec.IntValue THUNDER_RANGED_TAIL_DRAGON_BREATH_COUNT;
    public static final ForgeConfigSpec.DoubleValue THUNDER_RANGED_TAIL_DRAGON_BREATH_SPREAD;

    public static final ForgeConfigSpec.IntValue THUNDER_IMPACT_GLOW_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue THUNDER_IMPACT_GLOW_SPREAD;
    public static final ForgeConfigSpec.DoubleValue THUNDER_IMPACT_GLOW_SPEED;
    public static final ForgeConfigSpec.IntValue THUNDER_IMPACT_END_ROD_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue THUNDER_IMPACT_END_ROD_SPREAD;
    public static final ForgeConfigSpec.DoubleValue THUNDER_IMPACT_END_ROD_SPEED;
    public static final ForgeConfigSpec.BooleanValue THUNDER_IMPACT_EXTRA_END_ROD_ENABLED;
    public static final ForgeConfigSpec.IntValue THUNDER_IMPACT_EXTRA_END_ROD_COUNT_PER_TIER;
    public static final ForgeConfigSpec.DoubleValue THUNDER_IMPACT_EXTRA_END_ROD_HORIZONTAL_SPREAD;
    public static final ForgeConfigSpec.BooleanValue THUNDER_IMPACT_EXTRA_END_ROD_VERTICAL_RANDOM;

    public static volatile boolean fireMeleeEnabled = true;
    public static volatile boolean fireRangedEnabled = true;
    public static volatile boolean natureMeleeEnabled = true;
    public static volatile boolean natureRangedEnabled = true;
    public static volatile boolean thunderMeleeEnabled = true;
    public static volatile boolean thunderRangedEnabled = true;

    public static volatile boolean globalVisibilityCheckEnabled = true;
    public static volatile double globalViewDistanceMultiplier = 1.0;

    public static volatile double fireMeleeRadius = 2.2;
    public static volatile double fireMeleeBaseAngleDegrees = 50.0;
    public static volatile double fireMeleeAngleMultiplierBase = 0.3;
    public static volatile double fireMeleeAngleMultiplierPerTier = 0.2;
    public static volatile int fireMeleeParticleCountBase = 15;
    public static volatile int fireMeleeParticleCountOffset = 3;
    public static volatile double fireMeleeWaveAmplitude = 0.1;
    public static volatile double fireMeleeWaveFrequency = 4.0;
    public static volatile double fireMeleeSoulFlameChance = 0.4;
    public static volatile double fireMeleeLavaChance = 0.3;
    public static volatile double fireMeleeSoulChance = 0.25;
    public static volatile boolean fireMeleeEnableSoulFlame = true;
    public static volatile boolean fireMeleeEnableLava = true;
    public static volatile boolean fireMeleeEnableSoul = true;

    public static volatile double fireRangedConeMaxRadius = 2.4;
    public static volatile double fireRangedBackOffsetStart = 0.3;
    public static volatile double fireRangedRotationSpeed = 3.0;
    public static volatile double fireRangedInnerRadiusFactor = 0.5;
    public static volatile int fireRangedInnerDelayTicks = 2;
    public static volatile int fireRangedActivationInterval = 1;
    public static volatile int fireRangedOuterHelixCountPerTier = 2;
    public static volatile int fireRangedInnerHelixCountPerTier = 2;
    public static volatile int fireRangedTrailLavaParticleCount = 3;
    public static volatile int fireRangedTrailSoulParticleCount = 2;
    public static volatile double fireRangedTrailLavaSpread = 0.4;
    public static volatile double fireRangedTrailSoulSpread = 0.5;
    public static volatile boolean fireRangedEnableOuterHelix = true;
    public static volatile boolean fireRangedEnableInnerHelix = true;
    public static volatile boolean fireRangedEnableTrailParticles = true;
    public static volatile boolean fireRangedOuterReverseRotation = true;
    public static volatile boolean fireRangedInnerReverseRotation = false;

    public static volatile int fireImpactFlameParticleCountPerTier = 5;
    public static volatile double fireImpactFlameSpread = 0.3;
    public static volatile boolean fireImpactLavaEnabled = true;
    public static volatile int fireImpactLavaParticleCountPerTier = 4;
    public static volatile double fireImpactLavaSpread = 0.5;
    public static volatile boolean fireImpactSoulFlameEnabled = true;
    public static volatile int fireImpactSoulFlameCount = 15;
    public static volatile double fireImpactSoulFlameSpread = 0.4;
    public static volatile boolean fireImpactCampfireSmokeEnabled = true;
    public static volatile int fireImpactSmokeCount = 5;
    public static volatile double fireImpactSmokeSpreadXZ = 0.2;
    public static volatile double fireImpactSmokeSpreadY = 0.5;

    public static volatile boolean fireMobEnabled = true;
    public static volatile int fireMobParticlesPerTier = 1;
    public static volatile boolean fireMobHideWhenInvisible = true;
    public static volatile boolean fireMobHideSelfFirstPerson = true;

    public static volatile boolean natureMobEnabled = true;
    public static volatile int natureMobParticlesPerTier = 1;
    public static volatile double natureMobSpawnHeightOffset = 0.3;
    public static volatile double natureMobHorizontalSpeed = 0.05;
    public static volatile boolean natureMobHideWhenInvisible = true;
    public static volatile boolean natureMobHideSelfFirstPerson = true;

    public static volatile boolean thunderMobEnabled = true;
    public static volatile int thunderMobParticlesPerTier = 1;
    public static volatile int thunderMobSpawnInterval = 20;
    public static volatile double thunderMobRadius = 1.0;
    public static volatile double thunderMobHeightOffset = 0.5;
    public static volatile boolean thunderMobHideWhenInvisible = true;
    public static volatile boolean thunderMobHideSelfFirstPerson = true;

    public static volatile boolean frostMobEnabled = true;
    public static volatile int frostMobParticlesPerTier = 1;
    public static volatile boolean frostMobHideWhenInvisible = true;
    public static volatile boolean frostMobHideSelfFirstPerson = true;

    public static volatile double natureMeleeRadius = 2.2;
    public static volatile double natureMeleeBaseAngleDegrees = 50.0;
    public static volatile double natureMeleeAngleMultiplierBase = 0.3;
    public static volatile double natureMeleeAngleMultiplierPerTier = 0.2;
    public static volatile int natureMeleeParticleCountBase = 15;
    public static volatile int natureMeleeParticleCountOffset = 3;
    public static volatile double natureMeleeWaveAmplitude = 0.1;
    public static volatile double natureMeleeWaveFrequency = 4.0;
    public static volatile double natureMeleeComposterSpeedXZ = 0.1;
    public static volatile double natureMeleeSporeBlossomChance = 0.4;
    public static volatile boolean natureMeleeCherryLeavesEnabled = true;
    public static volatile double natureMeleeCherryLeavesChance = 0.5;
    public static volatile double natureMeleeCherryLeavesMinProgress = 0.3;
    public static volatile boolean natureMeleeWaxOnEnabled = true;
    public static volatile double natureMeleeWaxOnMinProgress = 0.8;

    public static volatile double natureRangedConeMaxRadius = 2.4;
    public static volatile double natureRangedBackOffsetStart = 0.3;
    public static volatile double natureRangedRotationSpeed = 3.0;
    public static volatile int natureRangedOuterHelixCountPerTier = 2;
    public static volatile int natureRangedActivationInterval = 1;
    public static volatile int natureRangedTailHelixCountPerTier = 2;
    public static volatile int natureRangedTailDelayTicks = 3;
    public static volatile double natureRangedTailRadiusFactor = 0.5;
    public static volatile boolean natureRangedOuterReverseRotation = true;
    public static volatile boolean natureRangedTailReverseRotation = false;
    public static volatile int natureRangedMainParticleCount = 2;
    public static volatile int natureRangedTailParticleCount = 2;
    public static volatile boolean natureRangedCenterParticleEnabled = true;
    public static volatile int natureRangedCenterParticleCount = 1;

    public static volatile int natureImpactHappyVillagerCountPerTier = 4;
    public static volatile double natureImpactHappyVillagerSpread = 0.4;
    public static volatile double natureImpactHappyVillagerSpeed = 0.1;
    public static volatile boolean natureImpactSporeBlossomEnabled = true;
    public static volatile int natureImpactSporeBlossomCount = 12;
    public static volatile double natureImpactSporeBlossomSpreadXZ = 0.5;
    public static volatile double natureImpactSporeBlossomSpreadY = 0.2;
    public static volatile double natureImpactSporeBlossomSpeed = 0.01;
    public static volatile boolean natureImpactCherryLeavesEnabled = true;
    public static volatile int natureImpactCherryLeavesCount = 8;
    public static volatile double natureImpactCherryLeavesSpreadXZ = 0.4;
    public static volatile double natureImpactCherryLeavesSpreadY = 0.1;
    public static volatile double natureImpactCherryLeavesSpeed = 0.05;

    public static volatile double thunderMeleeRadius = 2.2;
    public static volatile double thunderMeleeBaseAngleDegrees = 50.0;
    public static volatile double thunderMeleeAngleMultiplierBase = 0.3;
    public static volatile double thunderMeleeAngleMultiplierPerTier = 0.2;
    public static volatile int thunderMeleeParticleCountBase = 15;
    public static volatile int thunderMeleeParticleCountOffset = 3;
    public static volatile double thunderMeleeForwardOffsetFactor = 0.5;
    public static volatile double thunderMeleeFallSpeed = -0.01;
    public static volatile double thunderMeleeGlowChanceTier2 = 0.4;
    public static volatile double thunderMeleeReversePortalChanceTier3 = 0.3;
    public static volatile boolean thunderMeleeArcLineEnabled = true;
    public static volatile double thunderMeleeArcLineStepFactor = 4.0;

    public static volatile double thunderRangedConeMaxRadius = 2.4;
    public static volatile double thunderRangedBackOffsetStart = 0.3;
    public static volatile double thunderRangedRotationSpeed = 6.0;
    public static volatile int thunderRangedHelixCountPerTier = 2;
    public static volatile int thunderRangedActivationInterval = 1;
    public static volatile int thunderRangedMainParticleCount = 48;
    public static volatile boolean thunderRangedTailEndRodEnabled = true;
    public static volatile int thunderRangedTailEndRodCount = 3;
    public static volatile boolean thunderRangedTailReversePortalEnabled = true;
    public static volatile int thunderRangedTailReversePortalGroups = 3;
    public static volatile int thunderRangedTailReversePortalCount = 5;
    public static volatile double thunderRangedTailReversePortalSpread = 0.2;
    public static volatile boolean thunderRangedTailDragonBreathEnabled = true;
    public static volatile int thunderRangedTailDragonBreathGroups = 2;
    public static volatile int thunderRangedTailDragonBreathCount = 1;
    public static volatile double thunderRangedTailDragonBreathSpread = 0.3;

    public static volatile int thunderImpactGlowCountPerTier = 8;
    public static volatile double thunderImpactGlowSpread = 0.5;
    public static volatile double thunderImpactGlowSpeed = 0.1;
    public static volatile int thunderImpactEndRodCountPerTier = 4;
    public static volatile double thunderImpactEndRodSpread = 0.3;
    public static volatile double thunderImpactEndRodSpeed = 0.05;
    public static volatile boolean thunderImpactExtraEndRodEnabled = true;
    public static volatile int thunderImpactExtraEndRodCountPerTier = 4;
    public static volatile double thunderImpactExtraEndRodHorizontalSpread = 1.2;
    public static volatile boolean thunderImpactExtraEndRodVerticalRandom = true;

    public static volatile boolean staticShockAuraEnabled = true;
    public static volatile boolean scorchedAuraEnabled = true;
    public static volatile boolean frostbiteAuraEnabled = true;

    public static volatile boolean paralysisVisualEnabled = true;
    public static volatile int paralysisSpiralBaseCount = 1;
    public static volatile int paralysisSpiralCountPerStack = 1;
    public static volatile double paralysisSpiralRadius = 0.8;
    public static volatile double paralysisSpiralRotationSpeed = 0.3;
    public static volatile double paralysisSpiralRiseSpeed = 0.04;
    public static volatile double paralysisDustChance = 0.7;
    public static volatile int paralysisDustCountMin = 2;
    public static volatile int paralysisDustCountMax = 5;
    public static volatile double paralysisDustSize = 1.0;
    public static volatile double paralysisSparkChance = 0.35;
    public static volatile int paralysisSparkCount = 4;

    public static volatile boolean frostMeleeEnabled = true;
    public static volatile boolean frostRangedEnabled = true;

    public static volatile double frostMeleeRadius = 2.4;
    public static volatile double frostMeleeBaseAngleDegrees = 50.0;
    public static volatile double frostMeleeAngleMultiplierBase = 0.3;
    public static volatile double frostMeleeAngleMultiplierPerTier = 0.2;
    public static volatile int frostMeleeParticleCountBase = 15;
    public static volatile int frostMeleeParticleCountOffset = 3;
    public static volatile double frostMeleeWaveAmplitude = 0.12;
    public static volatile double frostMeleeWaveFrequency = 4.0;
    public static volatile double frostMeleeGlowChanceTier2 = 0.35;
    public static volatile double frostMeleeShardChanceTier3 = 0.3;
    public static volatile double frostMeleeMistChanceTier3 = 0.25;
    public static volatile double frostMeleeAshChanceTier4 = 0.4;
    public static volatile boolean frostMeleeMistLineEnabled = true;
    public static volatile double frostMeleeMistLineStepFactor = 3.0;

    public static volatile double frostRangedConeMaxRadius = 2.4;
    public static volatile double frostRangedBackOffsetStart = 0.3;
    public static volatile double frostRangedRotationSpeed = 3.5;
    public static volatile int frostRangedActivationInterval = 1;
    public static volatile int frostRangedHelixCountPerTier = 2;
    public static volatile int frostRangedRingParticleCount = 3;
    public static volatile boolean frostRangedInnerCoreEnabled = true;
    public static volatile int frostRangedInnerCoreCount = 2;
    public static volatile int frostRangedInnerDelayTicks = 3;
    public static volatile double frostRangedInnerRadiusFactor = 0.4;
    public static volatile boolean frostRangedTailMistEnabled = true;
    public static volatile int frostRangedTailMistCount = 4;
    public static volatile double frostRangedTailMistSpread = 0.3;
    public static volatile boolean frostRangedTailShardEnabled = true;
    public static volatile int frostRangedTailShardCount = 3;
    public static volatile double frostRangedTailShardSpread = 0.4;

    public static volatile int frostImpactSnowflakeCountPerTier = 6;
    public static volatile double frostImpactSnowflakeSpread = 0.4;
    public static volatile double frostImpactSnowflakeSpeed = 0.1;
    public static volatile int frostImpactShardCountPerTier = 4;
    public static volatile double frostImpactShardSpread = 0.3;
    public static volatile double frostImpactShardSpeed = 0.15;
    public static volatile boolean frostImpactGlowEnabled = true;
    public static volatile int frostImpactGlowCountPerTier = 4;
    public static volatile double frostImpactGlowSpread = 0.6;
    public static volatile boolean frostImpactMistEnabled = true;
    public static volatile int frostImpactMistCount = 10;
    public static volatile double frostImpactMistSpread = 0.5;
    public static volatile double frostImpactMistSpeed = 0.02;
    public static volatile boolean frostImpactBlizzardEnabled = true;
    public static volatile int frostImpactBlizzardRingCount = 16;
    public static volatile double frostImpactBlizzardRingRadius = 1.8;
    public static volatile int frostImpactBlizzardMistCount = 8;

    public static volatile int frostCounterCloudInterval = 10;

    static {
        ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

        BUILDER.comment("Elemental Visual Effects Configuration", "元素视觉特效配置")
                .push("visual_effects");

        BUILDER.comment("Global Performance & Visibility", "全局性能与可见性")
                .push("global");

        GLOBAL_VISIBILITY_CHECK_ENABLED = BUILDER
                .comment(
                        "是否在生成粒子前检查投射物是否在玩家视距内。禁用可能增加服务器负载。",
                        "Whether to check if the projectile is within players' view distance before spawning particles. Disabling may increase server load.",
                        "Default: true / 默认：true"
                )
                .define("visibility_check_enabled", true);

        BUILDER.comment(" ");

        GLOBAL_VIEW_DISTANCE_MULTIPLIER = BUILDER
                .comment(
                        "视距阈值的倍数。值越大，粒子在更远处可见。",
                        "Multiplier for the view distance threshold. Larger values make particles visible from farther away.",
                        "Default: 1.0 / 默认：1.0",
                        "Range: 0.5 ~ 3.0"
                )
                .defineInRange("view_distance_multiplier", 1.0, 0.5, 3.0);

        BUILDER.pop();

        BUILDER.comment("Fire Attribute Visuals", "赤焰属性特效")
                .push("fire_visuals");

        BUILDER.comment(" ");

        FIRE_MELEE_ENABLED = BUILDER
                .comment(
                        "是否开启赤焰属性的近战视觉特效（包含挥动轨迹和命中爆裂）。",
                        "Whether to enable Fire attribute melee visual effects (Swing Trail & Impact).",
                        "Default: true / 默认：true"
                )
                .define("fire_melee_enabled", true);

        BUILDER.comment(" ");

        FIRE_RANGED_ENABLED = BUILDER
                .comment(
                        "是否开启赤焰属性的远程视觉特效（包含弹射物飞行拖尾和命中爆裂）。",
                        "在实体较多的服务器上关闭此项可以提高性能。",
                        "Whether to enable Fire attribute ranged visual effects (Projectile Trail & Impact).",
                        "Disable this can improve performance on servers with many entities.",
                        "Default: true / 默认：true"
                )
                .define("fire_ranged_enabled", true);

        BUILDER.comment("Fire Melee Swing Visuals", "赤焰近战挥动特效")
                .push("melee");

        BUILDER.comment(" ");

        FIRE_MELEE_RADIUS = BUILDER
                .comment(
                        "近战挥动弧形的半径（方块距离）。数值越大，弧形范围越宽。",
                        "Radius of the melee swing arc (in blocks). Larger values make the arc wider.",
                        "Default: 2.2 / 默认：2.2",
                        "Range: 0.5 ~ 5.0"
                )
                .defineInRange("radius", 2.2, 0.5, 5.0);

        BUILDER.comment(" ");

        FIRE_MELEE_BASE_ANGLE_DEGREES = BUILDER
                .comment(
                        "挥动弧形的基准角度（度数）。该角度会与角度乘数相乘得到最终角度。",
                        "Base angle of the swing arc in degrees. This angle is multiplied by the angle multiplier.",
                        "Default: 50.0 / 默认：50.0",
                        "Range: 10.0 ~ 180.0"
                )
                .defineInRange("base_angle_degrees", 50.0, 10.0, 180.0);

        BUILDER.comment(" ");

        FIRE_MELEE_ANGLE_MULTIPLIER_BASE = BUILDER
                .comment(
                        "挥动角度的基础乘数。最终角度 = 基准角度 × (基础乘数 + 等级 × 每等级增量)。",
                        "Base multiplier for the swing angle. Final angle = base_angle * (base_multiplier + tier * per_tier).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.1 ~ 1.0"
                )
                .defineInRange("angle_multiplier_base", 0.3, 0.1, 1.0);

        BUILDER.comment(" ");

        FIRE_MELEE_ANGLE_MULTIPLIER_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级增加的额外角度乘数。等级越高，挥动范围越宽。",
                        "Additional angle multiplier per visual tier. Higher tiers make the swing wider.",
                        "Default: 0.2 / 默认：0.2",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("angle_multiplier_per_tier", 0.2, 0.0, 0.5);

        BUILDER.comment(" ");

        FIRE_MELEE_PARTICLE_COUNT_BASE = BUILDER
                .comment(
                        "挥动弧线上粒子的基础数量。实际数量 = 基数 × 角度乘数 + 偏移量。",
                        "Base number of particles along the swing arc. Actual count = base * angle_multiplier + offset.",
                        "Default: 15 / 默认：15",
                        "Range: 5 ~ 50"
                )
                .defineInRange("particle_count_base", 15, 5, 50);

        BUILDER.comment(" ");

        FIRE_MELEE_PARTICLE_COUNT_OFFSET = BUILDER
                .comment(
                        "粒子数量的偏移值，避免乘数过小时粒子数为零。",
                        "Offset added to the particle count. Prevents zero particles at low multipliers.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 20"
                )
                .defineInRange("particle_count_offset", 3, 0, 20);

        BUILDER.comment(" ");

        FIRE_MELEE_WAVE_AMPLITUDE = BUILDER
                .comment(
                        "沿弧形轨迹的正弦波偏移幅度，增加飘动感。",
                        "Amplitude of the sine wave offset along the arc. Adds a wavy effect.",
                        "Default: 0.1 / 默认：0.1",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("wave_amplitude", 0.1, 0.0, 0.5);

        BUILDER.comment(" ");

        FIRE_MELEE_WAVE_FREQUENCY = BUILDER
                .comment(
                        "正弦波偏移的频率（乘以π后的倍数）。值越大，波动越密集。",
                        "Frequency of the sine wave offset (multiplied by PI). Higher values create more waves.",
                        "Default: 4.0 / 默认：4.0",
                        "Range: 0.0 ~ 10.0"
                )
                .defineInRange("wave_frequency", 4.0, 0.0, 10.0);

        BUILDER.comment(" ");

        FIRE_MELEE_SOUL_FLAME_CHANCE = BUILDER
                .comment(
                        "当视觉等级 ≥ 2 时，每个粒子位置生成灵魂火焰粒子的概率（0-1）。",
                        "Probability (0-1) of spawning a Soul Flame particle per position when tier >= 2.",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("soul_flame_chance", 0.4, 0.0, 1.0);

        BUILDER.comment(" ");

        FIRE_MELEE_LAVA_CHANCE = BUILDER
                .comment(
                        "当视觉等级 ≥ 3 时，每个粒子位置生成熔岩粒子的概率（0-1）。",
                        "Probability (0-1) of spawning a Lava particle per position when tier >= 3.",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("lava_chance", 0.3, 0.0, 1.0);

        BUILDER.comment(" ");

        FIRE_MELEE_SOUL_CHANCE = BUILDER
                .comment(
                        "当视觉等级 ≥ 4 时，每个粒子位置生成灵魂粒子的概率（0-1）。",
                        "Probability (0-1) of spawning a Soul particle per position when tier >= 4.",
                        "Default: 0.25 / 默认：0.25",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("soul_chance", 0.25, 0.0, 1.0);

        BUILDER.comment(" ");

        FIRE_MELEE_ENABLE_SOUL_FLAME = BUILDER
                .comment(
                        "是否允许在近战挥动中生成灵魂火焰粒子（等级 ≥ 2）。",
                        "Whether to allow Soul Flame particles in melee swings (tier >= 2).",
                        "Default: true / 默认：true"
                )
                .define("enable_soul_flame", true);

        BUILDER.comment(" ");

        FIRE_MELEE_ENABLE_LAVA = BUILDER
                .comment(
                        "是否允许在近战挥动中生成熔岩粒子（等级 ≥ 3）。",
                        "Whether to allow Lava particles in melee swings (tier >= 3).",
                        "Default: true / 默认：true"
                )
                .define("enable_lava", true);

        BUILDER.comment(" ");

        FIRE_MELEE_ENABLE_SOUL = BUILDER
                .comment(
                        "是否允许在近战挥动中生成灵魂粒子（等级 ≥ 4）。",
                        "Whether to allow Soul particles in melee swings (tier >= 4).",
                        "Default: true / 默认：true"
                )
                .define("enable_soul", true);

        BUILDER.pop();

        BUILDER.comment("Fire Ranged Projectile Trail Visuals", "赤焰远程投射物拖尾特效")
                .push("ranged");

        BUILDER.comment("Helix Geometry", "螺旋线几何参数")
                .push("geometry");

        BUILDER.comment(" ");

        FIRE_RANGED_OUTER_REVERSE_ROTATION = BUILDER
                .comment(
                        "外圈螺旋线是否反向旋转（顺时针）。",
                        "Whether the outer helix rotates in reverse direction (clockwise).",
                        "Default: true / 默认：true"
                )
                .define("outer_reverse_rotation", true);

        BUILDER.comment(" ");

        FIRE_RANGED_INNER_REVERSE_ROTATION = BUILDER
                .comment(
                        "内圈螺旋线是否反向旋转。",
                        "Whether the inner helix rotates in reverse direction.",
                        "Default: false / 默认：false"
                )
                .define("inner_reverse_rotation", false);

        BUILDER.comment(" ");

        FIRE_RANGED_CONE_MAX_RADIUS = BUILDER
                .comment(
                        "外圈螺旋线的最大半径（方块）。",
                        "Maximum radius of the outer helix (in blocks).",
                        "Default: 2.4 / 默认：2.4",
                        "Range: 0.5 ~ 5.0"
                )
                .defineInRange("cone_max_radius", 2.4, 0.5, 5.0);

        BUILDER.comment(" ");

        FIRE_RANGED_BACK_OFFSET_START = BUILDER
                .comment(
                        "螺旋线起点位于投射物后方的偏移距离（方块）。",
                        "Offset distance behind the projectile where the helix starts (in blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 2.0"
                )
                .defineInRange("back_offset_start", 0.3, 0.0, 2.0);

        BUILDER.comment(" ");

        FIRE_RANGED_ROTATION_SPEED = BUILDER
                .comment(
                        "螺旋线的旋转角速度（弧度/ tick）。值越大旋转越快。",
                        "Rotation speed of the helix (radians per tick). Higher values spin faster.",
                        "Default: 3.0 / 默认：3.0",
                        "Range: 0.5 ~ 10.0"
                )
                .defineInRange("rotation_speed", 3.0, 0.5, 10.0);

        BUILDER.comment(" ");

        FIRE_RANGED_INNER_RADIUS_FACTOR = BUILDER
                .comment(
                        "内圈螺旋线半径相对于外圈半径的因子（内圈半径 = 外圈半径 × 因子）。",
                        "Factor applied to outer radius to get inner helix radius (inner = outer * factor).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.1 ~ 1.0"
                )
                .defineInRange("inner_radius_factor", 0.5, 0.1, 1.0);

        BUILDER.comment(" ");

        FIRE_RANGED_INNER_DELAY_TICKS = BUILDER
                .comment(
                        "内圈螺旋线开始出现的延迟时间（tick）。",
                        "Delay in ticks before the inner helix starts to appear.",
                        "Default: 2 / 默认：2",
                        "Range: 0 ~ 20"
                )
                .defineInRange("inner_delay_ticks", 2, 0, 20);

        BUILDER.comment(" ");

        FIRE_RANGED_ACTIVATION_INTERVAL = BUILDER
                .comment(
                        "激活额外螺旋线的间隔（tick）。",
                        "How many ticks between activating additional helix strands.",
                        "Default: 1 / 默认：1",
                        "Range: 1 ~ 10"
                )
                .defineInRange("activation_interval", 1, 1, 10);

        BUILDER.pop();

        BUILDER.comment("Particle Density", "粒子密度参数")
                .push("density");

        BUILDER.comment(" ");

        FIRE_RANGED_OUTER_HELIX_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的外圈螺旋线条数。总线条数 = 等级 × 此值。",
                        "Number of outer helix strands per visual tier. Total strands = tier * this value.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 8"
                )
                .defineInRange("outer_helix_count_per_tier", 2, 1, 8);

        BUILDER.comment(" ");

        FIRE_RANGED_INNER_HELIX_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的内圈螺旋线条数。总线条数 = 等级 × 此值。",
                        "Number of inner helix strands per visual tier. Total strands = tier * this value.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 8"
                )
                .defineInRange("inner_helix_count_per_tier", 2, 1, 8);

        BUILDER.comment(" ");

        FIRE_RANGED_TRAIL_LAVA_PARTICLE_COUNT = BUILDER
                .comment(
                        "每 tick 在尾部生成的熔岩粒子数量。",
                        "Number of lava particles emitted at the tail each tick.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 10"
                )
                .defineInRange("trail_lava_particle_count", 3, 0, 10);

        BUILDER.comment(" ");

        FIRE_RANGED_TRAIL_SOUL_PARTICLE_COUNT = BUILDER
                .comment(
                        "每 tick 在尾部生成的灵魂粒子数量。",
                        "Number of soul particles emitted at the tail each tick.",
                        "Default: 2 / 默认：2",
                        "Range: 0 ~ 10"
                )
                .defineInRange("trail_soul_particle_count", 2, 0, 10);

        BUILDER.comment(" ");

        FIRE_RANGED_TRAIL_LAVA_SPREAD = BUILDER
                .comment(
                        "熔岩粒子的随机偏移范围（方块）。",
                        "Random spread range for lava particles (blocks).",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("trail_lava_spread", 0.4, 0.0, 1.0);

        BUILDER.comment(" ");

        FIRE_RANGED_TRAIL_SOUL_SPREAD = BUILDER
                .comment(
                        "灵魂粒子的随机偏移范围（方块）。",
                        "Random spread range for soul particles (blocks).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("trail_soul_spread", 0.5, 0.0, 1.0);

        BUILDER.comment(" ");

        FIRE_RANGED_ENABLE_OUTER_HELIX = BUILDER
                .comment(
                        "是否生成外圈螺旋线（火焰粒子）。",
                        "Whether to generate the outer helix (fire particles).",
                        "Default: true / 默认：true"
                )
                .define("enable_outer_helix", true);

        BUILDER.comment(" ");

        FIRE_RANGED_ENABLE_INNER_HELIX = BUILDER
                .comment(
                        "是否生成内圈螺旋线（灵魂火焰粒子）。",
                        "Whether to generate the inner helix (soul fire particles).",
                        "Default: true / 默认：true"
                )
                .define("enable_inner_helix", true);

        BUILDER.comment(" ");

        FIRE_RANGED_ENABLE_TRAIL_PARTICLES = BUILDER
                .comment(
                        "是否生成尾部散落粒子（熔岩和灵魂）。",
                        "Whether to generate the tail scattered particles (lava and soul).",
                        "Default: true / 默认：true"
                )
                .define("enable_trail_particles", true);

        BUILDER.pop();
        BUILDER.pop();

        BUILDER.comment("Fire Impact Explosion Visuals", "赤焰命中爆裂特效")
                .push("impact");

        BUILDER.comment(" ");

        FIRE_IMPACT_FLAME_PARTICLE_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的火焰粒子数量。总数 = 等级 × 此值。",
                        "Number of flame particles per visual tier. Total = tier * this value.",
                        "Default: 5 / 默认：5",
                        "Range: 1 ~ 30"
                )
                .defineInRange("flame_particle_count_per_tier", 5, 1, 30);

        BUILDER.comment(" ");

        FIRE_IMPACT_FLAME_SPREAD = BUILDER
                .comment(
                        "火焰粒子的扩散半径（方块）。",
                        "Spread radius of flame particles (blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.1 ~ 1.0"
                )
                .defineInRange("flame_spread", 0.3, 0.1, 1.0);

        BUILDER.comment(" ");

        FIRE_IMPACT_LAVA_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 3 时，是否在命中时生成熔岩粒子。",
                        "Whether to enable lava particles on impact when tier >= 3.",
                        "Default: true / 默认：true"
                )
                .define("lava_enabled", true);

        BUILDER.comment(" ");

        FIRE_IMPACT_LAVA_PARTICLE_COUNT_PER_TIER = BUILDER
                .comment(
                        "当等级 ≥ 3 时，每个视觉等级的熔岩粒子数量。总数 = 等级 × 此值。",
                        "Number of lava particles per visual tier when tier >= 3. Total = tier * this value.",
                        "Default: 4 / 默认：4",
                        "Range: 1 ~ 20"
                )
                .defineInRange("lava_particle_count_per_tier", 4, 1, 20);

        BUILDER.comment(" ");

        FIRE_IMPACT_LAVA_SPREAD = BUILDER
                .comment(
                        "熔岩粒子的扩散半径（方块）。",
                        "Spread radius of lava particles (blocks).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.1 ~ 1.5"
                )
                .defineInRange("lava_spread", 0.5, 0.1, 1.5);

        BUILDER.comment(" ");

        FIRE_IMPACT_SOUL_FLAME_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 3 时，是否在命中时生成灵魂火焰粒子。",
                        "Whether to enable soul flame particles on impact when tier >= 3.",
                        "Default: true / 默认：true"
                )
                .define("soul_flame_enabled", true);

        BUILDER.comment(" ");

        FIRE_IMPACT_SOUL_FLAME_COUNT = BUILDER
                .comment(
                        "当等级 ≥ 3 时，命中时生成的灵魂火焰粒子固定数量。",
                        "Fixed number of soul flame particles on impact when tier >= 3.",
                        "Default: 15 / 默认：15",
                        "Range: 0 ~ 50"
                )
                .defineInRange("soul_flame_count", 15, 0, 50);

        BUILDER.comment(" ");

        FIRE_IMPACT_SOUL_FLAME_SPREAD = BUILDER
                .comment(
                        "灵魂火焰粒子的扩散半径（方块）。",
                        "Spread radius of soul flame particles (blocks).",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.1 ~ 1.5"
                )
                .defineInRange("soul_flame_spread", 0.4, 0.1, 1.5);

        BUILDER.comment(" ");

        FIRE_IMPACT_CAMPFIRE_SMOKE_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 3 时，是否在命中时生成篝火烟雾粒子。",
                        "Whether to enable campfire smoke particles on impact when tier >= 3.",
                        "Default: true / 默认：true"
                )
                .define("campfire_smoke_enabled", true);

        BUILDER.comment(" ");

        FIRE_IMPACT_SMOKE_COUNT = BUILDER
                .comment(
                        "当等级 ≥ 3 时，命中时生成的烟雾粒子固定数量。",
                        "Fixed number of smoke particles on impact when tier >= 3.",
                        "Default: 5 / 默认：5",
                        "Range: 0 ~ 20"
                )
                .defineInRange("smoke_count", 5, 0, 20);

        BUILDER.comment(" ");

        FIRE_IMPACT_SMOKE_SPREAD_XZ = BUILDER
                .comment(
                        "烟雾粒子的水平扩散半径（方块）。",
                        "Horizontal spread radius of smoke particles (blocks).",
                        "Default: 0.2 / 默认：0.2",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("smoke_spread_xz", 0.2, 0.0, 1.0);

        BUILDER.comment(" ");

        FIRE_IMPACT_SMOKE_SPREAD_Y = BUILDER
                .comment(
                        "烟雾粒子的垂直扩散半径（方块）。",
                        "Vertical spread radius of smoke particles (blocks).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.0 ~ 1.5"
                )
                .defineInRange("smoke_spread_y", 0.5, 0.0, 1.5);

        BUILDER.comment("Fire Mob Footprint Visuals", "赤焰生物移动足迹特效")
                .push("mob_aura");

        BUILDER.comment(" ");

        FIRE_MOB_ENABLED = BUILDER
                .comment(
                        "是否开启赤焰生物移动足迹特效：赤焰属性生物移动时脚下生成火焰粒子，形成火焰足迹，用于远距离识别赤焰属性生物及其强化等级。",
                        "Whether to enable the Fire mob footprint: flame particles spawn at a moving Fire-attribute creature's feet, leaving a fiery trail that marks the creature and its enhancement tier from afar.",
                        "Default: true / 默认：true"
                )
                .define("fire_mob_enabled", true);

        BUILDER.comment(" ");

        FIRE_MOB_PARTICLES_PER_TIER = BUILDER
                .comment(
                        "赤焰生物移动时每 tick 每等级生成的火焰粒子数。每 tick 总数 = 每等级粒子数 × 等级。",
                        "Flame particles spawned per tick per tier while the creature is moving. Total per tick = particles_per_tier * tier.",
                        "Default: 1 / 默认：1",
                        "Range: 1 ~ 8"
                )
                .defineInRange("particles_per_tier", 1, 1, 8);

        BUILDER.comment(" ");

        FIRE_MOB_HIDE_WHEN_INVISIBLE = BUILDER
                .comment(
                        "是否在生物拥有隐形效果时隐藏特效。",
                        "Whether to hide the effect on entities with the Invisibility effect.",
                        "Default: true / 默认：true"
                )
                .define("hide_when_invisible", true);

        BUILDER.comment(" ");

        FIRE_MOB_HIDE_SELF_FIRST_PERSON = BUILDER
                .comment(
                        "是否仅在第一人称下隐藏本地玩家自己的特效。第三人称仍正常渲染。",
                        "Whether to hide the effect on the local player in first-person view. Third-person view still renders it.",
                        "Default: true / 默认：true"
                )
                .define("hide_self_first_person", true);

        BUILDER.pop();
        BUILDER.pop();

        BUILDER.comment("Nature Attribute Visuals", "自然属性特效")
                .push("nature_visuals");

        BUILDER.comment(" ");

        NATURE_MELEE_ENABLED = BUILDER
                .comment(
                        "是否开启自然属性的近战视觉特效（包含落英斩和极速生长）。",
                        "Whether to enable Nature attribute melee visual effects (Blossom Sever & Impact).",
                        "Default: true / 默认：true"
                )
                .define("nature_melee_enabled", true);

        BUILDER.comment(" ");

        NATURE_RANGED_ENABLED = BUILDER
                .comment(
                        "是否开启自然属性的远程视觉特效（包含花神之箭双螺旋轨迹）。",
                        "在实体较多的服务器上关闭此项可以提高性能。",
                        "Whether to enable Nature attribute ranged visual effects (Flora Bolt).",
                        "Disable this can improve performance on servers with many entities.",
                        "Default: true / 默认：true"
                )
                .define("nature_ranged_enabled", true);

        BUILDER.comment("Nature Mob Falling Petals Visuals", "自然属性生物移动飘花特效")
                .push("mob_aura");

        BUILDER.comment(" ");

        NATURE_MOB_ENABLED = BUILDER
                .comment(
                        "是否开启自然属性生物移动飘花特效：自然属性生物移动时身上随机位置飘落樱花花瓣，用于远距离识别自然属性生物及其强化等级。",
                        "Whether to enable the Nature mob falling petals: cherry blossom petals spawn at random positions on a moving Nature-attribute creature's body and drift down, marking the creature and its enhancement tier from afar.",
                        "Default: true / 默认：true"
                )
                .define("nature_mob_enabled", true);

        BUILDER.comment(" ");

        NATURE_MOB_PARTICLES_PER_TIER = BUILDER
                .comment(
                        "自然属性生物移动时每 tick 生成的樱花花瓣固定数量。该值不再随强化等级增加。",
                        "Fixed number of petals spawned per tick while the creature is moving. This value no longer scales with tier.",
                        "Default: 1 / 默认：1",
                        "Range: 1 ~ 8"
                )
                .defineInRange("particles_per_tier", 1, 1, 8);

        BUILDER.comment(" ");

        NATURE_MOB_SPAWN_HEIGHT_OFFSET = BUILDER
                .comment(
                        "花瓣生成点的额外垂直扩展范围（方块）。花瓣在生物包围盒内的随机位置生成，并额外向上扩展此高度。",
                        "Extra vertical extension above the entity's body where petals can spawn, in blocks. Petals spawn at random positions within the body bounding box plus this extra extension.",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 3.0"
                )
                .defineInRange("spawn_height_offset", 0.3, 0.0, 3.0);

        BUILDER.comment(" ");

        NATURE_MOB_HORIZONTAL_SPEED = BUILDER
                .comment(
                        "花瓣生成时获得的随机水平速度上限（方块/tick）。带来轻微向外飘散。",
                        "Maximum random horizontal speed given to spawned petals (blocks/tick). Adds a gentle outward drift.",
                        "Default: 0.05 / 默认：0.05",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("horizontal_speed", 0.05, 0.0, 0.5);

        BUILDER.comment(" ");

        NATURE_MOB_HIDE_WHEN_INVISIBLE = BUILDER
                .comment(
                        "是否在生物拥有隐形效果时隐藏特效。",
                        "Whether to hide the effect on entities with the Invisibility effect.",
                        "Default: true / 默认：true"
                )
                .define("hide_when_invisible", true);

        BUILDER.comment(" ");

        NATURE_MOB_HIDE_SELF_FIRST_PERSON = BUILDER
                .comment(
                        "是否仅在第一人称下隐藏本地玩家自己的特效。第三人称仍正常渲染。",
                        "Whether to hide the effect on the local player in first-person view. Third-person view still renders it.",
                        "Default: true / 默认：true"
                )
                .define("hide_self_first_person", true);

        BUILDER.pop();

        BUILDER.comment("Nature Melee Swing Visuals", "自然近战挥动特效")
                .push("melee");

        BUILDER.comment(" ");

        NATURE_MELEE_RADIUS = BUILDER
                .comment(
                        "近战挥动弧形的半径（方块）。",
                        "Radius of the melee swing arc (in blocks).",
                        "Default: 2.2 / 默认：2.2",
                        "Range: 0.5 ~ 5.0"
                )
                .defineInRange("radius", 2.2, 0.5, 5.0);

        BUILDER.comment(" ");

        NATURE_MELEE_BASE_ANGLE_DEGREES = BUILDER
                .comment(
                        "挥动弧形的基准角度（度数）。",
                        "Base angle of the swing arc in degrees.",
                        "Default: 50.0 / 默认：50.0",
                        "Range: 10.0 ~ 180.0"
                )
                .defineInRange("base_angle_degrees", 50.0, 10.0, 180.0);

        BUILDER.comment(" ");

        NATURE_MELEE_ANGLE_MULTIPLIER_BASE = BUILDER
                .comment(
                        "挥动角度的基础乘数。",
                        "Base multiplier for the swing angle. Final angle = base_angle * (base_multiplier + tier * per_tier).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.1 ~ 1.0"
                )
                .defineInRange("angle_multiplier_base", 0.3, 0.1, 1.0);

        BUILDER.comment(" ");

        NATURE_MELEE_ANGLE_MULTIPLIER_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级增加的额外角度乘数。",
                        "Additional angle multiplier per visual tier.",
                        "Default: 0.2 / 默认：0.2",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("angle_multiplier_per_tier", 0.2, 0.0, 0.5);

        BUILDER.comment(" ");

        NATURE_MELEE_PARTICLE_COUNT_BASE = BUILDER
                .comment(
                        "挥动弧线上粒子的基础数量。",
                        "Base number of particles along the swing arc. Actual count = base * angle_multiplier + offset.",
                        "Default: 15 / 默认：15",
                        "Range: 5 ~ 50"
                )
                .defineInRange("particle_count_base", 15, 5, 50);

        BUILDER.comment(" ");

        NATURE_MELEE_PARTICLE_COUNT_OFFSET = BUILDER
                .comment(
                        "粒子数量的偏移值。",
                        "Offset added to the particle count.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 20"
                )
                .defineInRange("particle_count_offset", 3, 0, 20);

        BUILDER.comment(" ");

        NATURE_MELEE_WAVE_AMPLITUDE = BUILDER
                .comment(
                        "正弦波偏移幅度。",
                        "Amplitude of the sine wave offset along the arc.",
                        "Default: 0.1 / 默认：0.1",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("wave_amplitude", 0.1, 0.0, 0.5);

        BUILDER.comment(" ");

        NATURE_MELEE_WAVE_FREQUENCY = BUILDER
                .comment(
                        "正弦波偏移的频率（乘以π）。",
                        "Frequency of the sine wave offset (multiplied by PI).",
                        "Default: 4.0 / 默认：4.0",
                        "Range: 0.0 ~ 10.0"
                )
                .defineInRange("wave_frequency", 4.0, 0.0, 10.0);

        BUILDER.comment(" ");

        NATURE_MELEE_COMPOSTER_SPEED_XZ = BUILDER
                .comment(
                        "堆肥粒子的水平速度系数（乘以视线方向）。",
                        "Horizontal speed multiplier for composter particles (multiplied by look direction).",
                        "Default: 0.1 / 默认：0.1",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("composter_speed_xz", 0.1, 0.0, 0.5);

        BUILDER.comment(" ");

        NATURE_MELEE_SPORE_BLOSSOM_CHANCE = BUILDER
                .comment(
                        "每个粒子位置生成孢子花粒子的概率（0-1）。",
                        "Probability (0-1) of spawning a spore blossom particle per position.",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("spore_blossom_chance", 0.4, 0.0, 1.0);

        BUILDER.comment(" ");

        NATURE_MELEE_CHERRY_LEAVES_ENABLED = BUILDER
                .comment(
                        "是否允许樱花叶粒子（等级 ≥ 3）。",
                        "Whether to allow cherry leaves particles (tier >= 3).",
                        "Default: true / 默认：true"
                )
                .define("cherry_leaves_enabled", true);

        BUILDER.comment(" ");

        NATURE_MELEE_CHERRY_LEAVES_CHANCE = BUILDER
                .comment(
                        "樱花叶粒子生成概率（等级 ≥ 3 且进度大于最小进度）。",
                        "Probability (0-1) of spawning a cherry leaves particle when tier >= 3 and progress > min_progress.",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("cherry_leaves_chance", 0.5, 0.0, 1.0);

        BUILDER.comment(" ");

        NATURE_MELEE_CHERRY_LEAVES_MIN_PROGRESS = BUILDER
                .comment(
                        "樱花叶粒子出现的最小进度（0-1）。",
                        "Minimum progress (0-1) along the arc for cherry leaves particles to appear.",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("cherry_leaves_min_progress", 0.3, 0.0, 1.0);

        BUILDER.comment(" ");

        NATURE_MELEE_WAX_ON_ENABLED = BUILDER
                .comment(
                        "是否允许打蜡粒子（等级 ≥ 4）。",
                        "Whether to allow wax on particles (tier >= 4).",
                        "Default: true / 默认：true"
                )
                .define("wax_on_enabled", true);

        BUILDER.comment(" ");

        NATURE_MELEE_WAX_ON_MIN_PROGRESS = BUILDER
                .comment(
                        "打蜡粒子出现的最小进度（0-1）。",
                        "Minimum progress (0-1) along the arc for wax on particles to appear.",
                        "Default: 0.8 / 默认：0.8",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("wax_on_min_progress", 0.8, 0.0, 1.0);

        BUILDER.pop();

        BUILDER.comment("Nature Ranged Projectile Trail Visuals", "自然远程投射物拖尾特效")
                .push("ranged");

        BUILDER.comment("Helix Geometry", "螺旋线几何参数")
                .push("geometry");

        BUILDER.comment(" ");

        NATURE_RANGED_CONE_MAX_RADIUS = BUILDER
                .comment(
                        "主螺旋线的最大半径（方块）。",
                        "Maximum radius of the main helix (in blocks).",
                        "Default: 2.4 / 默认：2.4",
                        "Range: 0.5 ~ 5.0"
                )
                .defineInRange("cone_max_radius", 2.4, 0.5, 5.0);

        BUILDER.comment(" ");

        NATURE_RANGED_BACK_OFFSET_START = BUILDER
                .comment(
                        "螺旋线起点位于投射物后方的偏移距离（方块）。",
                        "Offset distance behind the projectile where the helix starts (in blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 2.0"
                )
                .defineInRange("back_offset_start", 0.3, 0.0, 2.0);

        BUILDER.comment(" ");

        NATURE_RANGED_ROTATION_SPEED = BUILDER
                .comment(
                        "螺旋线的旋转角速度（弧度/tick）。",
                        "Rotation speed of the helix (radians per tick).",
                        "Default: 3.0 / 默认：3.0",
                        "Range: 0.5 ~ 10.0"
                )
                .defineInRange("rotation_speed", 3.0, 0.5, 10.0);

        BUILDER.comment(" ");

        NATURE_RANGED_OUTER_HELIX_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的主螺旋线条数。总线条数 = 等级 × 此值。",
                        "Number of main helix strands per visual tier. Total strands = tier * this value.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 8"
                )
                .defineInRange("outer_helix_count_per_tier", 2, 1, 8);

        BUILDER.comment(" ");

        NATURE_RANGED_ACTIVATION_INTERVAL = BUILDER
                .comment(
                        "激活额外螺旋线的间隔（tick）。",
                        "How many ticks between activating additional helix strands.",
                        "Default: 1 / 默认：1",
                        "Range: 1 ~ 10"
                )
                .defineInRange("activation_interval", 1, 1, 10);

        BUILDER.comment(" ");

        NATURE_RANGED_TAIL_HELIX_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的尾部螺旋线条数。",
                        "Number of tail helix strands per visual tier.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 8"
                )
                .defineInRange("tail_helix_count_per_tier", 2, 1, 8);

        BUILDER.comment(" ");

        NATURE_RANGED_TAIL_DELAY_TICKS = BUILDER
                .comment(
                        "尾部螺旋线开始出现的延迟时间（tick）。",
                        "Delay in ticks before the tail helix starts to appear.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 20"
                )
                .defineInRange("tail_delay_ticks", 3, 0, 20);

        BUILDER.comment(" ");

        NATURE_RANGED_TAIL_RADIUS_FACTOR = BUILDER
                .comment(
                        "尾部螺旋线半径相对于主半径的因子（尾部半径 = 主半径 × 因子）。",
                        "Factor applied to main radius to get tail helix radius (tail = main * factor).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.1 ~ 1.0"
                )
                .defineInRange("tail_radius_factor", 0.5, 0.1, 1.0);

        BUILDER.comment(" ");

        NATURE_RANGED_OUTER_REVERSE_ROTATION = BUILDER
                .comment(
                        "主螺旋线是否反向旋转（顺时针）。",
                        "Whether the main helix rotates in reverse direction (clockwise).",
                        "Default: true / 默认：true"
                )
                .define("outer_reverse_rotation", true);

        BUILDER.comment(" ");

        NATURE_RANGED_TAIL_REVERSE_ROTATION = BUILDER
                .comment(
                        "尾部螺旋线是否反向旋转。",
                        "Whether the tail helix rotates in reverse direction.",
                        "Default: false / 默认：false"
                )
                .define("tail_reverse_rotation", false);

        BUILDER.pop();

        BUILDER.comment("Particle Density", "粒子密度参数")
                .push("density");

        BUILDER.comment(" ");

        NATURE_RANGED_MAIN_PARTICLE_COUNT = BUILDER
                .comment(
                        "主螺旋线每个点生成的粒子数。",
                        "Number of particles spawned per main helix point.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 10"
                )
                .defineInRange("main_particle_count", 2, 1, 10);

        BUILDER.comment(" ");

        NATURE_RANGED_TAIL_PARTICLE_COUNT = BUILDER
                .comment(
                        "尾部螺旋线每个点生成的粒子数。",
                        "Number of particles spawned per tail helix point.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 10"
                )
                .defineInRange("tail_particle_count", 2, 1, 10);

        BUILDER.comment(" ");

        NATURE_RANGED_CENTER_PARTICLE_ENABLED = BUILDER
                .comment(
                        "是否在尾部中心生成额外粒子。",
                        "Whether to spawn an extra particle at the tail center.",
                        "Default: true / 默认：true"
                )
                .define("center_particle_enabled", true);

        BUILDER.comment(" ");

        NATURE_RANGED_CENTER_PARTICLE_COUNT = BUILDER
                .comment(
                        "尾部中心生成的粒子数量。",
                        "Number of particles spawned at the tail center.",
                        "Default: 1 / 默认：1",
                        "Range: 0 ~ 5"
                )
                .defineInRange("center_particle_count", 1, 0, 5);

        BUILDER.pop();
        BUILDER.pop();

        BUILDER.comment("Nature Impact Explosion Visuals", "自然命中爆裂特效")
                .push("impact");

        BUILDER.comment(" ");

        NATURE_IMPACT_HAPPY_VILLAGER_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的 Happy Villager 粒子数量。总数 = 等级 × 此值。",
                        "Number of happy villager particles per visual tier. Total = tier * this value.",
                        "Default: 4 / 默认：4",
                        "Range: 1 ~ 30"
                )
                .defineInRange("happy_villager_count_per_tier", 4, 1, 30);

        BUILDER.comment(" ");

        NATURE_IMPACT_HAPPY_VILLAGER_SPREAD = BUILDER
                .comment(
                        "Happy Villager 粒子的扩散半径（方块）。",
                        "Spread radius of happy villager particles (blocks).",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.1 ~ 1.5"
                )
                .defineInRange("happy_villager_spread", 0.4, 0.1, 1.5);

        BUILDER.comment(" ");

        NATURE_IMPACT_HAPPY_VILLAGER_SPEED = BUILDER
                .comment(
                        "Happy Villager 粒子的速度。",
                        "Speed of happy villager particles.",
                        "Default: 0.1 / 默认：0.1",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("happy_villager_speed", 0.1, 0.0, 0.5);

        BUILDER.comment(" ");

        NATURE_IMPACT_SPORE_BLOSSOM_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 3 时，是否在命中时生成孢子花粒子。",
                        "Whether to spawn spore blossom particles on impact when tier >= 3.",
                        "Default: true / 默认：true"
                )
                .define("spore_blossom_enabled", true);

        BUILDER.comment(" ");

        NATURE_IMPACT_SPORE_BLOSSOM_COUNT = BUILDER
                .comment(
                        "当等级 ≥ 3 时，孢子花粒子数量。",
                        "Number of spore blossom particles on impact when tier >= 3.",
                        "Default: 12 / 默认：12",
                        "Range: 0 ~ 50"
                )
                .defineInRange("spore_blossom_count", 12, 0, 50);

        BUILDER.comment(" ");

        NATURE_IMPACT_SPORE_BLOSSOM_SPREAD_XZ = BUILDER
                .comment(
                        "孢子花粒子的水平扩散半径（方块）。",
                        "Horizontal spread radius of spore blossom particles (blocks).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.0 ~ 1.5"
                )
                .defineInRange("spore_blossom_spread_xz", 0.5, 0.0, 1.5);

        BUILDER.comment(" ");

        NATURE_IMPACT_SPORE_BLOSSOM_SPREAD_Y = BUILDER
                .comment(
                        "孢子花粒子的垂直扩散半径（方块）。",
                        "Vertical spread radius of spore blossom particles (blocks).",
                        "Default: 0.2 / 默认：0.2",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("spore_blossom_spread_y", 0.2, 0.0, 1.0);

        BUILDER.comment(" ");

        NATURE_IMPACT_SPORE_BLOSSOM_SPEED = BUILDER
                .comment(
                        "孢子花粒子的速度。",
                        "Speed of spore blossom particles.",
                        "Default: 0.01 / 默认：0.01",
                        "Range: 0.0 ~ 0.2"
                )
                .defineInRange("spore_blossom_speed", 0.01, 0.0, 0.2);

        BUILDER.comment(" ");

        NATURE_IMPACT_CHERRY_LEAVES_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 3 时，是否在命中时生成樱花叶粒子。",
                        "Whether to spawn cherry leaves particles on impact when tier >= 3.",
                        "Default: true / 默认：true"
                )
                .define("cherry_leaves_enabled", true);

        BUILDER.comment(" ");

        NATURE_IMPACT_CHERRY_LEAVES_COUNT = BUILDER
                .comment(
                        "当等级 ≥ 3 时，樱花叶粒子数量。",
                        "Number of cherry leaves particles on impact when tier >= 3.",
                        "Default: 8 / 默认：8",
                        "Range: 0 ~ 50"
                )
                .defineInRange("cherry_leaves_count", 8, 0, 50);

        BUILDER.comment(" ");

        NATURE_IMPACT_CHERRY_LEAVES_SPREAD_XZ = BUILDER
                .comment(
                        "樱花叶粒子的水平扩散半径（方块）。",
                        "Horizontal spread radius of cherry leaves particles (blocks).",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.0 ~ 1.5"
                )
                .defineInRange("cherry_leaves_spread_xz", 0.4, 0.0, 1.5);

        BUILDER.comment(" ");

        NATURE_IMPACT_CHERRY_LEAVES_SPREAD_Y = BUILDER
                .comment(
                        "樱花叶粒子的垂直扩散半径（方块）。",
                        "Vertical spread radius of cherry leaves particles (blocks).",
                        "Default: 0.1 / 默认：0.1",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("cherry_leaves_spread_y", 0.1, 0.0, 1.0);

        BUILDER.comment(" ");

        NATURE_IMPACT_CHERRY_LEAVES_SPEED = BUILDER
                .comment(
                        "樱花叶粒子的速度。",
                        "Speed of cherry leaves particles.",
                        "Default: 0.05 / 默认：0.05",
                        "Range: 0.0 ~ 0.2"
                )
                .defineInRange("cherry_leaves_speed", 0.05, 0.0, 0.2);

        BUILDER.pop();
        BUILDER.pop();

        BUILDER.comment("Paralysis Visuals", "麻痹特效")
                .push("paralysis_visual");

        BUILDER.comment(" ");

        PARALYSIS_VISUAL_ENABLED = BUILDER
                .comment(
                        "是否开启麻痹视觉特效（闪电粒子环绕生物螺旋上升）。",
                        "Whether to enable paralysis visual effects (spiral thunder sparks around entity).",
                        "Default: true / 默认：true"
                )
                .define("enabled", true);

        BUILDER.comment(" ");

        PARALYSIS_SPIRAL_BASE_COUNT = BUILDER
                .comment(
                        "1层麻痹时的基础螺旋线条数。",
                        "Base number of spiral strands at 1 stack.",
                        "Default: 1 / 默认：1",
                        "Range: 0 ~ 8"
                )
                .defineInRange("spiral_base_count", 1, 0, 8);

        BUILDER.comment(" ");

        PARALYSIS_SPIRAL_COUNT_PER_STACK = BUILDER
                .comment(
                        "每层麻痹额外增加的螺旋线条数。总数 = 基础 + 每层 × 层数。",
                        "Additional spiral strands per paralysis stack. Total = base + per_stack * stacks.",
                        "Default: 1 / 默认：1",
                        "Range: 0 ~ 4"
                )
                .defineInRange("spiral_count_per_stack", 1, 0, 4);

        BUILDER.comment(" ");

        PARALYSIS_SPIRAL_RADIUS = BUILDER
                .comment(
                        "螺旋环绕半径（方块）。",
                        "Radius of the spiral around the entity (blocks).",
                        "Default: 0.8 / 默认：0.8",
                        "Range: 0.3 ~ 3.0"
                )
                .defineInRange("spiral_radius", 0.8, 0.3, 3.0);

        BUILDER.comment(" ");

        PARALYSIS_SPIRAL_ROTATION_SPEED = BUILDER
                .comment(
                        "螺旋旋转速度（弧度/tick）。",
                        "Rotation speed of the spiral (radians per tick).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.05 ~ 2.0"
                )
                .defineInRange("spiral_rotation_speed", 0.3, 0.05, 2.0);

        BUILDER.comment(" ");

        PARALYSIS_SPIRAL_RISE_SPEED = BUILDER
                .comment(
                        "螺旋粒子的向上飘动速度。",
                        "Upward drift speed of spiral particles.",
                        "Default: 0.04 / 默认：0.04",
                        "Range: 0.005 ~ 0.2"
                )
                .defineInRange("spiral_rise_speed", 0.04, 0.005, 0.2);

        BUILDER.comment(" ");

        PARALYSIS_DUST_CHANCE = BUILDER
                .comment(
                        "每tick生成黄白电光尘埃粒子的概率（0-1）。",
                        "Probability (0-1) of spawning yellow dust particles per tick.",
                        "Default: 0.7 / 默认：0.7",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("dust_chance", 0.7, 0.0, 1.0);

        BUILDER.comment(" ");

        PARALYSIS_DUST_COUNT_MIN = BUILDER
                .comment(
                        "每次生成尘埃粒子的最小数量。",
                        "Minimum dust particles per spawn.",
                        "Default: 2 / 默认：2",
                        "Range: 0 ~ 10"
                )
                .defineInRange("dust_count_min", 2, 0, 10);

        BUILDER.comment(" ");

        PARALYSIS_DUST_COUNT_MAX = BUILDER
                .comment(
                        "每次生成尘埃粒子的最大数量（不含，类似 Random.nextInt(max)）。",
                        "Maximum dust particles per spawn (exclusive, like Random.nextInt(max)).",
                        "Default: 5 / 默认：5",
                        "Range: 1 ~ 15"
                )
                .defineInRange("dust_count_max", 5, 1, 15);

        BUILDER.comment(" ");

        PARALYSIS_DUST_SIZE = BUILDER
                .comment(
                        "黄白电光尘埃粒子的大小。",
                        "Size of the yellow dust particles.",
                        "Default: 1.0 / 默认：1.0",
                        "Range: 0.3 ~ 3.0"
                )
                .defineInRange("dust_size", 1.0, 0.3, 3.0);

        BUILDER.comment(" ");

        PARALYSIS_SPARK_CHANCE = BUILDER
                .comment(
                        "每tick生成电火花爆发的概率（0-1）。",
                        "Probability (0-1) of spawning electric spark burst per tick.",
                        "Default: 0.35 / 默认：0.35",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("spark_chance", 0.35, 0.0, 1.0);

        BUILDER.comment(" ");

        PARALYSIS_SPARK_COUNT = BUILDER
                .comment(
                        "每次电火花爆发的粒子数量。",
                        "Number of electric sparks per burst.",
                        "Default: 4 / 默认：4",
                        "Range: 0 ~ 15"
                )
                .defineInRange("spark_count", 4, 0, 15);

        BUILDER.pop();

        BUILDER.comment("Thunder Attribute Visuals", "雷霆属性特效")
                .push("thunder_visuals");

        BUILDER.comment(" ");

        THUNDER_MELEE_ENABLED = BUILDER
                .comment(
                        "是否开启雷霆属性的近战视觉特效（包含电弧挥动和命中爆裂）。",
                        "Whether to enable Thunder attribute melee visual effects (Arc Swing & Impact).",
                        "Default: true / 默认：true"
                )
                .define("thunder_melee_enabled", true);

        BUILDER.comment(" ");

        THUNDER_RANGED_ENABLED = BUILDER
                .comment(
                        "是否开启雷霆属性的远程视觉特效（包含螺旋闪电拖尾）。",
                        "在实体较多的服务器上关闭此项可以提高性能。",
                        "Whether to enable Thunder attribute ranged visual effects (Spiral Lightning Trail).",
                        "Disable this can improve performance on servers with many entities.",
                        "Default: true / 默认：true"
                )
                .define("thunder_ranged_enabled", true);

        BUILDER.comment("Thunder Mob Spark Visuals", "雷霆生物电火花特效")
                .push("mob_aura");

        BUILDER.comment(" ");

        THUNDER_MOB_ENABLED = BUILDER
                .comment(
                        "是否开启雷霆生物电火花特效：雷霆属性生物身体周围随机位置间歇闪现电火花，用于识别雷霆属性生物及其强化等级。",
                        "Whether to enable the Thunder mob spark effect: electric sparks intermittently flash at random positions around a Thunder-attribute creature's body, marking the creature and its enhancement tier.",
                        "Default: true / 默认：true"
                )
                .define("thunder_mob_enabled", true);

        BUILDER.comment(" ");

        THUNDER_MOB_PARTICLES_PER_TIER = BUILDER
                .comment(
                        "每次生成时每等级的电火花数量。每批总数 = 每等级火花数 × 等级。",
                        "Sparks spawned per batch per tier. Total per batch = particles_per_tier * tier.",
                        "Default: 1 / 默认：1",
                        "Range: 1 ~ 8"
                )
                .defineInRange("particles_per_tier", 1, 1, 8);

        BUILDER.comment(" ");

        THUNDER_MOB_SPAWN_INTERVAL = BUILDER
                .comment(
                        "每隔多少 tick 生成一批电火花。数值越大，电火花越少。",
                        "How many ticks between each spark batch. Larger values mean fewer sparks.",
                        "Default: 20 / 默认：20",
                        "Range: 1 ~ 200"
                )
                .defineInRange("spawn_interval", 20, 1, 200);

        BUILDER.comment(" ");

        THUNDER_MOB_RADIUS = BUILDER
                .comment(
                        "电火花在生物周围的水平生成半径（方块）。火花悬浮在此半径的圆柱形空间内。",
                        "Horizontal radius around the creature where sparks are spawned, in blocks. Sparks float in a cylinder of this radius.",
                        "Default: 1.0 / 默认：1.0",
                        "Range: 0.2 ~ 4.0"
                )
                .defineInRange("radius", 1.0, 0.2, 4.0);

        BUILDER.comment(" ");

        THUNDER_MOB_HEIGHT_OFFSET = BUILDER
                .comment(
                        "电火花可生成在生物头顶之上的额外高度（方块）。火花在脚底到头顶加上此偏移的高度范围内随机出现。",
                        "Extra height above the creature's head where sparks may spawn, in blocks. Sparks appear at random heights from the feet up to head height plus this offset.",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.0 ~ 3.0"
                )
                .defineInRange("height_offset", 0.5, 0.0, 3.0);

        BUILDER.comment(" ");

        THUNDER_MOB_HIDE_WHEN_INVISIBLE = BUILDER
                .comment(
                        "是否在生物拥有隐形效果时隐藏特效。",
                        "Whether to hide the effect on entities with the Invisibility effect.",
                        "Default: true / 默认：true"
                )
                .define("hide_when_invisible", true);

        BUILDER.comment(" ");

        THUNDER_MOB_HIDE_SELF_FIRST_PERSON = BUILDER
                .comment(
                        "是否仅在第一人称下隐藏本地玩家自己的特效。第三人称仍正常渲染。",
                        "Whether to hide the effect on the local player in first-person view. Third-person view still renders it.",
                        "Default: true / 默认：true"
                )
                .define("hide_self_first_person", true);

        BUILDER.pop();

        BUILDER.comment("Thunder Melee Swing Visuals", "雷霆近战挥动特效")
                .push("melee");

        BUILDER.comment(" ");

        THUNDER_MELEE_RADIUS = BUILDER
                .comment(
                        "近战挥动弧形的半径（方块）。",
                        "Radius of the melee swing arc (in blocks).",
                        "Default: 2.2 / 默认：2.2",
                        "Range: 0.5 ~ 5.0"
                )
                .defineInRange("radius", 2.2, 0.5, 5.0);

        BUILDER.comment(" ");

        THUNDER_MELEE_BASE_ANGLE_DEGREES = BUILDER
                .comment(
                        "挥动弧形的基准角度（度数）。",
                        "Base angle of the swing arc in degrees.",
                        "Default: 50.0 / 默认：50.0",
                        "Range: 10.0 ~ 180.0"
                )
                .defineInRange("base_angle_degrees", 50.0, 10.0, 180.0);

        BUILDER.comment(" ");

        THUNDER_MELEE_ANGLE_MULTIPLIER_BASE = BUILDER
                .comment(
                        "挥动角度的基础乘数。",
                        "Base multiplier for the swing angle. Final angle = base_angle * (base_multiplier + tier * per_tier).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.1 ~ 1.0"
                )
                .defineInRange("angle_multiplier_base", 0.3, 0.1, 1.0);

        BUILDER.comment(" ");

        THUNDER_MELEE_ANGLE_MULTIPLIER_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级增加的额外角度乘数。",
                        "Additional angle multiplier per visual tier.",
                        "Default: 0.2 / 默认：0.2",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("angle_multiplier_per_tier", 0.2, 0.0, 0.5);

        BUILDER.comment(" ");

        THUNDER_MELEE_PARTICLE_COUNT_BASE = BUILDER
                .comment(
                        "挥动弧线上粒子的基础数量。",
                        "Base number of particles along the swing arc. Actual count = base * angle_multiplier + offset.",
                        "Default: 15 / 默认：15",
                        "Range: 5 ~ 50"
                )
                .defineInRange("particle_count_base", 15, 5, 50);

        BUILDER.comment(" ");

        THUNDER_MELEE_PARTICLE_COUNT_OFFSET = BUILDER
                .comment(
                        "粒子数量的偏移值。",
                        "Offset added to the particle count.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 20"
                )
                .defineInRange("particle_count_offset", 3, 0, 20);

        BUILDER.comment(" ");

        THUNDER_MELEE_FORWARD_OFFSET_FACTOR = BUILDER
                .comment(
                        "粒子位置的前向偏移系数（乘以 cos(angle) * radius）。",
                        "Forward offset factor for particle positions (multiplied by cos(angle) * radius).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.2 ~ 1.0"
                )
                .defineInRange("forward_offset_factor", 0.5, 0.2, 1.0);

        BUILDER.comment(" ");

        THUNDER_MELEE_FALL_SPEED = BUILDER
                .comment(
                        "粒子的垂直下落速度（负值表示向下）。",
                        "Vertical fall speed of particles (negative = downward).",
                        "Default: -0.01 / 默认：-0.01",
                        "Range: -0.1 ~ 0.1"
                )
                .defineInRange("fall_speed", -0.01, -0.1, 0.1);

        BUILDER.comment(" ");

        THUNDER_MELEE_GLOW_CHANCE_TIER2 = BUILDER
                .comment(
                        "当等级 ≥ 2 时，每个粒子位置额外生成 GLOW 粒子的概率（0-1）。",
                        "Probability (0-1) of spawning an extra GLOW particle per position when tier >= 2.",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("glow_chance_tier2", 0.4, 0.0, 1.0);

        BUILDER.comment(" ");

        THUNDER_MELEE_REVERSE_PORTAL_CHANCE_TIER3 = BUILDER
                .comment(
                        "当等级 ≥ 3 时，每个粒子位置生成 REVERSE_PORTAL 粒子的概率（0-1）。",
                        "Probability (0-1) of spawning a REVERSE_PORTAL particle per position when tier >= 3.",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("reverse_portal_chance_tier3", 0.3, 0.0, 1.0);

        BUILDER.comment(" ");

        THUNDER_MELEE_ARC_LINE_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 4 时，是否在挥动两端生成弧形连线粒子。",
                        "Whether to spawn arc line particles at the swing ends when tier >= 4.",
                        "Default: true / 默认：true"
                )
                .define("arc_line_enabled", true);

        BUILDER.comment(" ");

        THUNDER_MELEE_ARC_LINE_STEP_FACTOR = BUILDER
                .comment(
                        "弧形连线粒子的步数密度因子。步数 = 距离 × 因子。",
                        "Step density factor for arc line particles. Number of steps = distance * factor.",
                        "Default: 4.0 / 默认：4.0",
                        "Range: 1.0 ~ 10.0"
                )
                .defineInRange("arc_line_step_factor", 4.0, 1.0, 10.0);

        BUILDER.pop();

        BUILDER.comment("Thunder Ranged Projectile Trail Visuals", "雷霆远程投射物拖尾特效")
                .push("ranged");

        BUILDER.comment("Helix Geometry", "螺旋线几何参数")
                .push("geometry");

        BUILDER.comment(" ");

        THUNDER_RANGED_CONE_MAX_RADIUS = BUILDER
                .comment(
                        "螺旋线的最大半径（方块）。",
                        "Maximum radius of the helix (in blocks).",
                        "Default: 2.4 / 默认：2.4",
                        "Range: 0.5 ~ 5.0"
                )
                .defineInRange("cone_max_radius", 2.4, 0.5, 5.0);

        BUILDER.comment(" ");

        THUNDER_RANGED_BACK_OFFSET_START = BUILDER
                .comment(
                        "螺旋线起点位于投射物后方的偏移距离（方块）。",
                        "Offset distance behind the projectile where the helix starts (in blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 2.0"
                )
                .defineInRange("back_offset_start", 0.3, 0.0, 2.0);

        BUILDER.comment(" ");

        THUNDER_RANGED_ROTATION_SPEED = BUILDER
                .comment(
                        "螺旋线的旋转角速度（弧度/tick）。",
                        "Rotation speed of the helix (radians per tick).",
                        "Default: 6.0 / 默认：6.0",
                        "Range: 0.5 ~ 15.0"
                )
                .defineInRange("rotation_speed", 6.0, 0.5, 15.0);

        BUILDER.comment(" ");

        THUNDER_RANGED_HELIX_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的螺旋线条数。总线条数 = 等级 × 此值。",
                        "Number of helix strands per visual tier. Total strands = tier * this value.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 8"
                )
                .defineInRange("helix_count_per_tier", 2, 1, 8);

        BUILDER.comment(" ");

        THUNDER_RANGED_ACTIVATION_INTERVAL = BUILDER
                .comment(
                        "激活额外螺旋线的间隔（tick）。",
                        "How many ticks between activating additional helix strands.",
                        "Default: 1 / 默认：1",
                        "Range: 1 ~ 10"
                )
                .defineInRange("activation_interval", 1, 1, 10);

        BUILDER.pop();

        BUILDER.comment("Particle Density", "粒子密度参数")
                .push("density");

        BUILDER.comment(" ");

        THUNDER_RANGED_MAIN_PARTICLE_COUNT = BUILDER
                .comment(
                        "每个螺旋线点生成的粒子数量（雷电火花粒子）。",
                        "Number of particles spawned per helix point (Thunder Spark particle).",
                        "Default: 48 / 默认：48",
                        "Range: 1 ~ 100"
                )
                .defineInRange("main_particle_count", 1, 1, 100);

        BUILDER.pop();

        BUILDER.comment("Tail Particles", "尾部粒子")
                .push("tail");

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_END_ROD_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 2 时，是否在尾部生成 END_ROD 粒子。",
                        "Whether to spawn END_ROD particles at the tail when tier >= 2.",
                        "Default: true / 默认：true"
                )
                .define("tail_end_rod_enabled", true);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_END_ROD_COUNT = BUILDER
                .comment(
                        "尾部生成的 END_ROD 粒子数量。",
                        "Number of END_ROD particles spawned at the tail.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 20"
                )
                .defineInRange("tail_end_rod_count", 3, 0, 20);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_REVERSE_PORTAL_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 3 时，是否在尾部生成 REVERSE_PORTAL 粒子。",
                        "Whether to spawn REVERSE_PORTAL particles at the tail when tier >= 3.",
                        "Default: true / 默认：true"
                )
                .define("tail_reverse_portal_enabled", true);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_REVERSE_PORTAL_GROUPS = BUILDER
                .comment(
                        "REVERSE_PORTAL 粒子的组数。",
                        "Number of groups of REVERSE_PORTAL particles.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 10"
                )
                .defineInRange("tail_reverse_portal_groups", 3, 0, 10);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_REVERSE_PORTAL_COUNT = BUILDER
                .comment(
                        "每组 REVERSE_PORTAL 粒子的数量。",
                        "Number of particles per REVERSE_PORTAL group.",
                        "Default: 5 / 默认：5",
                        "Range: 0 ~ 20"
                )
                .defineInRange("tail_reverse_portal_count", 5, 0, 20);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_REVERSE_PORTAL_SPREAD = BUILDER
                .comment(
                        "REVERSE_PORTAL 粒子的随机偏移范围（方块）。",
                        "Random spread range for REVERSE_PORTAL particles (blocks).",
                        "Default: 0.2 / 默认：0.2",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("tail_reverse_portal_spread", 0.2, 0.0, 1.0);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_DRAGON_BREATH_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 4 时，是否在尾部生成 DRAGON_BREATH 粒子。",
                        "Whether to spawn DRAGON_BREATH particles at the tail when tier >= 4.",
                        "Default: true / 默认：true"
                )
                .define("tail_dragon_breath_enabled", true);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_DRAGON_BREATH_GROUPS = BUILDER
                .comment(
                        "DRAGON_BREATH 粒子的组数。",
                        "Number of groups of DRAGON_BREATH particles.",
                        "Default: 2 / 默认：2",
                        "Range: 0 ~ 10"
                )
                .defineInRange("tail_dragon_breath_groups", 2, 0, 10);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_DRAGON_BREATH_COUNT = BUILDER
                .comment(
                        "每组 DRAGON_BREATH 粒子的数量。",
                        "Number of particles per DRAGON_BREATH group.",
                        "Default: 1 / 默认：1",
                        "Range: 0 ~ 10"
                )
                .defineInRange("tail_dragon_breath_count", 1, 0, 10);

        BUILDER.comment(" ");

        THUNDER_RANGED_TAIL_DRAGON_BREATH_SPREAD = BUILDER
                .comment(
                        "DRAGON_BREATH 粒子的随机偏移范围（方块）。",
                        "Random spread range for DRAGON_BREATH particles (blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("tail_dragon_breath_spread", 0.3, 0.0, 1.0);

        BUILDER.pop();
        BUILDER.pop();

        BUILDER.comment("Thunder Impact Explosion Visuals", "雷霆命中爆裂特效")
                .push("impact");

        BUILDER.comment(" ");

        THUNDER_IMPACT_GLOW_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的 GLOW 粒子数量。总数 = 等级 × 此值。",
                        "Number of GLOW particles per visual tier. Total = tier * this value.",
                        "Default: 8 / 默认：8",
                        "Range: 1 ~ 50"
                )
                .defineInRange("glow_count_per_tier", 8, 1, 50);

        BUILDER.comment(" ");

        THUNDER_IMPACT_GLOW_SPREAD = BUILDER
                .comment(
                        "GLOW 粒子的扩散半径（方块）。",
                        "Spread radius of GLOW particles (blocks).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.1 ~ 1.5"
                )
                .defineInRange("glow_spread", 0.5, 0.1, 1.5);

        BUILDER.comment(" ");

        THUNDER_IMPACT_GLOW_SPEED = BUILDER
                .comment(
                        "GLOW 粒子的速度。",
                        "Speed of GLOW particles.",
                        "Default: 0.1 / 默认：0.1",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("glow_speed", 0.1, 0.0, 0.5);

        BUILDER.comment(" ");

        THUNDER_IMPACT_END_ROD_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的 END_ROD 粒子数量。总数 = 等级 × 此值。",
                        "Number of END_ROD particles per visual tier. Total = tier * this value.",
                        "Default: 4 / 默认：4",
                        "Range: 0 ~ 50"
                )
                .defineInRange("end_rod_count_per_tier", 4, 0, 50);

        BUILDER.comment(" ");

        THUNDER_IMPACT_END_ROD_SPREAD = BUILDER
                .comment(
                        "END_ROD 粒子的扩散半径（方块）。",
                        "Spread radius of END_ROD particles (blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 1.5"
                )
                .defineInRange("end_rod_spread", 0.3, 0.0, 1.5);

        BUILDER.comment(" ");

        THUNDER_IMPACT_END_ROD_SPEED = BUILDER
                .comment(
                        "END_ROD 粒子的速度。",
                        "Speed of END_ROD particles.",
                        "Default: 0.05 / 默认：0.05",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("end_rod_speed", 0.05, 0.0, 0.5);

        BUILDER.comment(" ");

        THUNDER_IMPACT_EXTRA_END_ROD_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 2 时，是否在目标周围生成额外的 END_ROD 粒子。",
                        "Whether to spawn extra END_ROD particles around the target when tier >= 2.",
                        "Default: true / 默认：true"
                )
                .define("extra_end_rod_enabled", true);

        BUILDER.comment(" ");

        THUNDER_IMPACT_EXTRA_END_ROD_COUNT_PER_TIER = BUILDER
                .comment(
                        "每等级的额外 END_ROD 粒子数量。总数 = 等级 × 此值。",
                        "Number of extra END_ROD particles per visual tier. Total = tier * this value.",
                        "Default: 4 / 默认：4",
                        "Range: 0 ~ 30"
                )
                .defineInRange("extra_end_rod_count_per_tier", 4, 0, 30);

        BUILDER.comment(" ");

        THUNDER_IMPACT_EXTRA_END_ROD_HORIZONTAL_SPREAD = BUILDER
                .comment(
                        "额外 END_ROD 粒子的水平扩散范围（方块）。",
                        "Horizontal spread range for extra END_ROD particles (blocks).",
                        "Default: 1.2 / 默认：1.2",
                        "Range: 0.0 ~ 3.0"
                )
                .defineInRange("extra_end_rod_horizontal_spread", 1.2, 0.0, 3.0);

        BUILDER.comment(" ");

        THUNDER_IMPACT_EXTRA_END_ROD_VERTICAL_RANDOM = BUILDER
                .comment(
                        "是否随机化额外 END_ROD 粒子的垂直位置（否则固定在半高）。",
                        "Whether to randomize vertical position of extra END_ROD particles (otherwise fixed at half height).",
                        "Default: true / 默认：true"
                )
                .define("extra_end_rod_vertical_random", true);

        BUILDER.pop();
        BUILDER.pop();

        BUILDER.comment("Frost Attribute Visuals", "冰霜属性特效")
                .push("frost_visuals");

        BUILDER.comment(" ");

        FROST_MELEE_ENABLED = BUILDER
                .comment(
                        "是否开启冰霜属性的近战视觉特效（包含挥动轨迹和命中爆裂）。",
                        "Whether to enable Frost attribute melee visual effects (Swing Trail & Impact).",
                        "Default: true / 默认：true"
                )
                .define("frost_melee_enabled", true);

        BUILDER.comment(" ");

        FROST_RANGED_ENABLED = BUILDER
                .comment(
                        "是否开启冰霜属性的远程视觉特效（包含弹射物飞行拖尾和命中爆裂）。",
                        "在实体较多的服务器上关闭此项可以提高性能。",
                        "Whether to enable Frost attribute ranged visual effects (Projectile Trail & Impact).",
                        "Disable this can improve performance on servers with many entities.",
                        "Default: true / 默认：true"
                )
                .define("frost_ranged_enabled", true);

        BUILDER.comment("Frost Mob Footprint Visuals", "冰霜生物移动足迹特效")
                .push("mob_aura");

        BUILDER.comment(" ");

        FROST_MOB_ENABLED = BUILDER
                .comment(
                        "是否开启冰霜生物移动足迹特效：冰霜属性生物移动时脚下生成雪花粒子，形成霜雪足迹，用于远距离识别冰霜属性生物及其强化等级。",
                        "Whether to enable the Frost mob footprint: snowflake particles spawn at a moving Frost-attribute creature's feet, leaving a frosty trail that marks the creature and its enhancement tier from afar.",
                        "Default: true / 默认：true"
                )
                .define("frost_mob_enabled", true);

        BUILDER.comment(" ");

        FROST_MOB_PARTICLES_PER_TIER = BUILDER
                .comment(
                        "冰霜属性生物移动时每 tick 每等级生成的雪花粒子数。每 tick 总数 = 每等级粒子数 × 等级。",
                        "Snowflake particles spawned per tick per tier while the creature is moving. Total per tick = particles_per_tier * tier.",
                        "Default: 1 / 默认：1",
                        "Range: 1 ~ 8"
                )
                .defineInRange("particles_per_tier", 1, 1, 8);

        BUILDER.comment(" ");

        FROST_MOB_HIDE_WHEN_INVISIBLE = BUILDER
                .comment(
                        "是否在生物拥有隐形效果时隐藏特效。",
                        "Whether to hide the effect on entities with the Invisibility effect.",
                        "Default: true / 默认：true"
                )
                .define("hide_when_invisible", true);

        BUILDER.comment(" ");

        FROST_MOB_HIDE_SELF_FIRST_PERSON = BUILDER
                .comment(
                        "是否仅在第一人称下隐藏本地玩家自己的特效。第三人称仍正常渲染。",
                        "Whether to hide the effect on the local player in first-person view. Third-person view still renders it.",
                        "Default: true / 默认：true"
                )
                .define("hide_self_first_person", true);

        BUILDER.pop();

        BUILDER.comment("Frost Melee Swing Visuals", "冰霜近战挥动特效")
                .push("melee");

        BUILDER.comment(" ");

        FROST_MELEE_RADIUS = BUILDER
                .comment(
                        "近战挥动弧形的半径（方块）。",
                        "Radius of the melee swing arc (in blocks).",
                        "Default: 2.4 / 默认：2.4",
                        "Range: 0.5 ~ 5.0"
                )
                .defineInRange("radius", 2.4, 0.5, 5.0);

        BUILDER.comment(" ");

        FROST_MELEE_BASE_ANGLE_DEGREES = BUILDER
                .comment(
                        "挥动弧形的基准角度（度数）。",
                        "Base angle of the swing arc in degrees.",
                        "Default: 50.0 / 默认：50.0",
                        "Range: 10.0 ~ 180.0"
                )
                .defineInRange("base_angle_degrees", 50.0, 10.0, 180.0);

        BUILDER.comment(" ");

        FROST_MELEE_ANGLE_MULTIPLIER_BASE = BUILDER
                .comment(
                        "挥动角度的基础乘数。",
                        "Base multiplier for the swing angle. Final angle = base_angle * (base_multiplier + tier * per_tier).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.1 ~ 1.0"
                )
                .defineInRange("angle_multiplier_base", 0.3, 0.1, 1.0);

        BUILDER.comment(" ");

        FROST_MELEE_ANGLE_MULTIPLIER_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级增加的额外角度乘数。",
                        "Additional angle multiplier per visual tier.",
                        "Default: 0.2 / 默认：0.2",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("angle_multiplier_per_tier", 0.2, 0.0, 0.5);

        BUILDER.comment(" ");

        FROST_MELEE_PARTICLE_COUNT_BASE = BUILDER
                .comment(
                        "挥动弧线上粒子的基础数量。",
                        "Base number of particles along the swing arc. Actual count = base * angle_multiplier + offset.",
                        "Default: 15 / 默认：15",
                        "Range: 5 ~ 50"
                )
                .defineInRange("particle_count_base", 15, 5, 50);

        BUILDER.comment(" ");

        FROST_MELEE_PARTICLE_COUNT_OFFSET = BUILDER
                .comment(
                        "粒子数量的偏移值。",
                        "Offset added to the particle count.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 20"
                )
                .defineInRange("particle_count_offset", 3, 0, 20);

        BUILDER.comment(" ");

        FROST_MELEE_WAVE_AMPLITUDE = BUILDER
                .comment(
                        "正弦波偏移幅度。",
                        "Amplitude of the sine wave offset along the arc.",
                        "Default: 0.12 / 默认：0.12",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("wave_amplitude", 0.12, 0.0, 0.5);

        BUILDER.comment(" ");

        FROST_MELEE_WAVE_FREQUENCY = BUILDER
                .comment(
                        "正弦波偏移的频率（乘以π）。",
                        "Frequency of the sine wave offset (multiplied by PI).",
                        "Default: 4.0 / 默认：4.0",
                        "Range: 0.0 ~ 10.0"
                )
                .defineInRange("wave_frequency", 4.0, 0.0, 10.0);

        BUILDER.comment(" ");

        FROST_MELEE_GLOW_CHANCE_TIER2 = BUILDER
                .comment(
                        "当等级 ≥ 2 时，每个粒子位置生成自定义冰霜雪花粒子的概率（0-1）。",
                        "Probability (0-1) of spawning a custom frost snowflake particle per position when tier >= 2.",
                        "Default: 0.35 / 默认：0.35",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("glow_chance_tier2", 0.35, 0.0, 1.0);

        BUILDER.comment(" ");

        FROST_MELEE_SHARD_CHANCE_TIER3 = BUILDER
                .comment(
                        "当等级 ≥ 3 时，每个粒子位置生成雪球（碎片）粒子的概率（0-1）。",
                        "Probability (0-1) of spawning a snowball (shard) particle per position when tier >= 3.",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("shard_chance_tier3", 0.3, 0.0, 1.0);

        BUILDER.comment(" ");

        FROST_MELEE_MIST_CHANCE_TIER3 = BUILDER
                .comment(
                        "当等级 ≥ 3 时，每个粒子位置生成云雾粒子的概率（0-1）。",
                        "Probability (0-1) of spawning a CLOUD (mist) particle per position when tier >= 3.",
                        "Default: 0.25 / 默认：0.25",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("mist_chance_tier3", 0.25, 0.0, 1.0);

        BUILDER.comment(" ");

        FROST_MELEE_ASH_CHANCE_TIER4 = BUILDER
                .comment(
                        "当等级 ≥ 4 时，每个粒子位置生成额外雪花粒子的概率（0-1）。",
                        "Probability (0-1) of spawning an extra snowflake particle per position when tier >= 4.",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("ash_chance_tier4", 0.4, 0.0, 1.0);

        BUILDER.comment(" ");

        FROST_MELEE_MIST_LINE_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 4 时，是否在挥动两端之间生成云雾连线。",
                        "Whether to spawn CLOUD (mist) line between swing ends when tier >= 4.",
                        "Default: true / 默认：true"
                )
                .define("mist_line_enabled", true);

        BUILDER.comment(" ");

        FROST_MELEE_MIST_LINE_STEP_FACTOR = BUILDER
                .comment(
                        "云雾连线粒子的步数密度因子。步数 = 距离 × 因子。",
                        "Step density factor for mist line particles. Number of steps = distance * factor.",
                        "Default: 3.0 / 默认：3.0",
                        "Range: 1.0 ~ 10.0"
                )
                .defineInRange("mist_line_step_factor", 3.0, 1.0, 10.0);

        BUILDER.pop();

        BUILDER.comment("Frost Ranged Projectile Trail Visuals", "冰霜远程投射物拖尾特效")
                .push("ranged");

        BUILDER.comment("Helix Geometry", "螺旋线几何参数")
                .push("geometry");

        BUILDER.comment(" ");

        FROST_RANGED_CONE_MAX_RADIUS = BUILDER
                .comment(
                        "外圈螺旋线的最大半径（方块）。",
                        "Maximum radius of the outer helix (in blocks).",
                        "Default: 2.4 / 默认：2.4",
                        "Range: 0.5 ~ 5.0"
                )
                .defineInRange("cone_max_radius", 2.4, 0.5, 5.0);

        BUILDER.comment(" ");

        FROST_RANGED_BACK_OFFSET_START = BUILDER
                .comment(
                        "螺旋线起点位于投射物后方的偏移距离（方块）。",
                        "Offset distance behind the projectile where the helix starts (in blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 2.0"
                )
                .defineInRange("back_offset_start", 0.3, 0.0, 2.0);

        BUILDER.comment(" ");

        FROST_RANGED_ROTATION_SPEED = BUILDER
                .comment(
                        "螺旋线的旋转角速度（弧度/tick）。",
                        "Rotation speed of the helix (radians per tick).",
                        "Default: 3.5 / 默认：3.5",
                        "Range: 0.5 ~ 10.0"
                )
                .defineInRange("rotation_speed", 3.5, 0.5, 10.0);

        BUILDER.comment(" ");

        FROST_RANGED_ACTIVATION_INTERVAL = BUILDER
                .comment(
                        "激活额外螺旋线的间隔（tick）。",
                        "How many ticks between activating additional helix strands.",
                        "Default: 1 / 默认：1",
                        "Range: 1 ~ 10"
                )
                .defineInRange("activation_interval", 1, 1, 10);

        BUILDER.comment(" ");

        FROST_RANGED_HELIX_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的外圈螺旋线条数。总线条数 = 等级 × 此值。",
                        "Number of outer helix strands per visual tier. Total strands = tier * this value.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 8"
                )
                .defineInRange("helix_count_per_tier", 2, 1, 8);

        BUILDER.comment(" ");

        FROST_RANGED_RING_PARTICLE_COUNT = BUILDER
                .comment(
                        "外圈螺旋线每个点生成的云雾粒子数量。",
                        "Number of CLOUD particles per outer helix point.",
                        "Default: 3 / 默认：3",
                        "Range: 1 ~ 10"
                )
                .defineInRange("ring_particle_count", 3, 1, 10);

        BUILDER.comment(" ");

        FROST_RANGED_INNER_CORE_ENABLED = BUILDER
                .comment(
                        "是否开启内圈螺旋线。",
                        "Whether to enable the inner core helix.",
                        "Default: true / 默认：true"
                )
                .define("inner_core_enabled", true);

        BUILDER.comment(" ");

        FROST_RANGED_INNER_CORE_COUNT = BUILDER
                .comment(
                        "内圈螺旋线每个点生成的自定义冰霜雪花粒子数量。",
                        "Number of custom frost snowflake particles per inner helix point.",
                        "Default: 2 / 默认：2",
                        "Range: 1 ~ 10"
                )
                .defineInRange("inner_core_count", 2, 1, 10);

        BUILDER.comment(" ");

        FROST_RANGED_INNER_DELAY_TICKS = BUILDER
                .comment(
                        "内圈螺旋线开始出现的延迟时间（tick）。",
                        "Delay in ticks before the inner core helix starts to appear.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 20"
                )
                .defineInRange("inner_delay_ticks", 3, 0, 20);

        BUILDER.comment(" ");

        FROST_RANGED_INNER_RADIUS_FACTOR = BUILDER
                .comment(
                        "内圈螺旋线半径相对于外圈半径的因子（内圈半径 = 外圈半径 × 因子）。",
                        "Factor applied to outer radius to get inner helix radius (inner = outer * factor).",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.1 ~ 1.0"
                )
                .defineInRange("inner_radius_factor", 0.4, 0.1, 1.0);

        BUILDER.pop();

        BUILDER.comment("Tail Particles", "尾部粒子")
                .push("tail");

        BUILDER.comment(" ");

        FROST_RANGED_TAIL_MIST_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 2 时，是否在尾部生成云雾粒子。",
                        "Whether to spawn CLOUD (mist) particles at the tail when tier >= 2.",
                        "Default: true / 默认：true"
                )
                .define("tail_mist_enabled", true);

        BUILDER.comment(" ");

        FROST_RANGED_TAIL_MIST_COUNT = BUILDER
                .comment(
                        "当等级 ≥ 2 时，尾部生成的云雾粒子数量。",
                        "Number of CLOUD particles spawned at the tail when tier >= 2.",
                        "Default: 4 / 默认：4",
                        "Range: 0 ~ 20"
                )
                .defineInRange("tail_mist_count", 4, 0, 20);

        BUILDER.comment(" ");

        FROST_RANGED_TAIL_MIST_SPREAD = BUILDER
                .comment(
                        "尾部云雾粒子的随机偏移范围（方块）。",
                        "Random spread range for tail mist particles (blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("tail_mist_spread", 0.3, 0.0, 1.0);

        BUILDER.comment(" ");

        FROST_RANGED_TAIL_SHARD_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 3 时，是否在尾部生成雪球（碎片）粒子。",
                        "Whether to spawn snowball (shard) particles at the tail when tier >= 3.",
                        "Default: true / 默认：true"
                )
                .define("tail_shard_enabled", true);

        BUILDER.comment(" ");

        FROST_RANGED_TAIL_SHARD_COUNT = BUILDER
                .comment(
                        "当等级 ≥ 3 时，尾部生成的雪球粒子数量。",
                        "Number of snowball particles spawned at the tail when tier >= 3.",
                        "Default: 3 / 默认：3",
                        "Range: 0 ~ 20"
                )
                .defineInRange("tail_shard_count", 3, 0, 20);

        BUILDER.comment(" ");

        FROST_RANGED_TAIL_SHARD_SPREAD = BUILDER
                .comment(
                        "尾部碎片粒子的随机偏移范围（方块）。",
                        "Random spread range for tail shard particles (blocks).",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.0 ~ 1.0"
                )
                .defineInRange("tail_shard_spread", 0.4, 0.0, 1.0);

        BUILDER.pop();
        BUILDER.pop();

        BUILDER.comment("Frost Impact Explosion Visuals", "冰霜命中爆裂特效")
                .push("impact");

        BUILDER.comment(" ");

        FROST_IMPACT_SNOWFLAKE_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的雪花粒子数量。总数 = 等级 × 此值。",
                        "Number of snowflake particles per visual tier. Total = tier * this value.",
                        "Default: 6 / 默认：6",
                        "Range: 1 ~ 30"
                )
                .defineInRange("snowflake_count_per_tier", 6, 1, 30);

        BUILDER.comment(" ");

        FROST_IMPACT_SNOWFLAKE_SPREAD = BUILDER
                .comment(
                        "雪花粒子的扩散半径（方块）。",
                        "Spread radius of snowflake particles (blocks).",
                        "Default: 0.4 / 默认：0.4",
                        "Range: 0.1 ~ 1.5"
                )
                .defineInRange("snowflake_spread", 0.4, 0.1, 1.5);

        BUILDER.comment(" ");

        FROST_IMPACT_SNOWFLAKE_SPEED = BUILDER
                .comment(
                        "雪花粒子的速度。",
                        "Speed of snowflake particles.",
                        "Default: 0.1 / 默认：0.1",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("snowflake_speed", 0.1, 0.0, 0.5);

        BUILDER.comment(" ");

        FROST_IMPACT_SHARD_COUNT_PER_TIER = BUILDER
                .comment(
                        "每个视觉等级的雪球（碎片）粒子数量。总数 = 等级 × 此值。",
                        "Number of snowball (shard) particles per visual tier. Total = tier * this value.",
                        "Default: 4 / 默认：4",
                        "Range: 1 ~ 20"
                )
                .defineInRange("shard_count_per_tier", 4, 1, 20);

        BUILDER.comment(" ");

        FROST_IMPACT_SHARD_SPREAD = BUILDER
                .comment(
                        "雪球粒子的扩散半径（方块）。",
                        "Spread radius of snowball particles (blocks).",
                        "Default: 0.3 / 默认：0.3",
                        "Range: 0.1 ~ 1.5"
                )
                .defineInRange("shard_spread", 0.3, 0.1, 1.5);

        BUILDER.comment(" ");

        FROST_IMPACT_SHARD_SPEED = BUILDER
                .comment(
                        "雪球粒子的速度。",
                        "Speed of snowball particles.",
                        "Default: 0.15 / 默认：0.15",
                        "Range: 0.0 ~ 0.5"
                )
                .defineInRange("shard_speed", 0.15, 0.0, 0.5);

        BUILDER.comment(" ");

        FROST_IMPACT_GLOW_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 2 时，是否在命中时生成自定义冰霜雪花粒子。",
                        "Whether to enable custom frost snowflake particles on impact when tier >= 2.",
                        "Default: true / 默认：true"
                )
                .define("glow_enabled", true);

        BUILDER.comment(" ");

        FROST_IMPACT_GLOW_COUNT_PER_TIER = BUILDER
                .comment(
                        "当等级 ≥ 2 时，每个视觉等级的自定义冰霜雪花粒子数量。总数 = 等级 × 此值。",
                        "Number of custom frost snowflake particles per visual tier when tier >= 2. Total = tier * this value.",
                        "Default: 4 / 默认：4",
                        "Range: 1 ~ 30"
                )
                .defineInRange("glow_count_per_tier", 4, 1, 30);

        BUILDER.comment(" ");

        FROST_IMPACT_GLOW_SPREAD = BUILDER
                .comment(
                        "自定义冰霜雪花粒子的扩散半径（方块）。",
                        "Spread radius of custom frost snowflake particles (blocks).",
                        "Default: 0.6 / 默认：0.6",
                        "Range: 0.1 ~ 1.5"
                )
                .defineInRange("glow_spread", 0.6, 0.1, 1.5);

        BUILDER.comment(" ");

        FROST_IMPACT_MIST_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 3 时，是否在命中时生成云雾粒子。",
                        "Whether to enable CLOUD (mist) particles on impact when tier >= 3.",
                        "Default: true / 默认：true"
                )
                .define("mist_enabled", true);

        BUILDER.comment(" ");

        FROST_IMPACT_MIST_COUNT = BUILDER
                .comment(
                        "当等级 ≥ 3 时，命中时生成的云雾粒子固定数量。",
                        "Fixed number of CLOUD particles on impact when tier >= 3.",
                        "Default: 10 / 默认：10",
                        "Range: 0 ~ 50"
                )
                .defineInRange("mist_count", 10, 0, 50);

        BUILDER.comment(" ");

        FROST_IMPACT_MIST_SPREAD = BUILDER
                .comment(
                        "云雾粒子的扩散半径（方块）。",
                        "Spread radius of mist particles (blocks).",
                        "Default: 0.5 / 默认：0.5",
                        "Range: 0.1 ~ 1.5"
                )
                .defineInRange("mist_spread", 0.5, 0.1, 1.5);

        BUILDER.comment(" ");

        FROST_IMPACT_MIST_SPEED = BUILDER
                .comment(
                        "云雾粒子的速度。",
                        "Speed of mist particles.",
                        "Default: 0.02 / 默认：0.02",
                        "Range: 0.0 ~ 0.2"
                )
                .defineInRange("mist_speed", 0.02, 0.0, 0.2);

        BUILDER.comment(" ");

        FROST_IMPACT_BLIZZARD_ENABLED = BUILDER
                .comment(
                        "当等级 ≥ 4 时，是否在命中时生成暴风雪环效果。",
                        "Whether to enable blizzard ring effects on impact when tier >= 4.",
                        "Default: true / 默认：true"
                )
                .define("blizzard_enabled", true);

        BUILDER.comment(" ");

        FROST_IMPACT_BLIZZARD_RING_COUNT = BUILDER
                .comment(
                        "暴风雪环的粒子数量。",
                        "Number of particles in the blizzard ring.",
                        "Default: 16 / 默认：16",
                        "Range: 4 ~ 60"
                )
                .defineInRange("blizzard_ring_count", 16, 4, 60);

        BUILDER.comment(" ");

        FROST_IMPACT_BLIZZARD_RING_RADIUS = BUILDER
                .comment(
                        "暴风雪环的半径（方块）。",
                        "Radius of the blizzard ring (blocks).",
                        "Default: 1.8 / 默认：1.8",
                        "Range: 0.5 ~ 4.0"
                )
                .defineInRange("blizzard_ring_radius", 1.8, 0.5, 4.0);

        BUILDER.comment(" ");

        FROST_IMPACT_BLIZZARD_MIST_COUNT = BUILDER
                .comment(
                        "暴风雪环内散布的云雾粒子数量。",
                        "Number of mist (CLOUD) particles to scatter within the blizzard ring.",
                        "Default: 8 / 默认：8",
                        "Range: 0 ~ 30"
                )
                .defineInRange("blizzard_mist_count", 8, 0, 30);

        BUILDER.pop();

        BUILDER.comment("Ice Burst (Frost Counter) Visuals", "冰暴（冰霜反制）特效")
                .push("ice_burst");

        BUILDER.comment(" ");

        FROST_COUNTER_CLOUD_INTERVAL = BUILDER
                .comment(
                        "冰暴生成低温蒸汽云粒子的间隔时间（刻）。",
                        "Interval (in ticks) between each cold steam cloud particle generation.",
                        "Default: 10 / 默认：10",
                        "Range: 1 ~ 100"
                )
                .defineInRange("cloud_interval", 10, 1, 100);

        BUILDER.pop();

        BUILDER.pop();

        BUILDER.comment("Scorched Aura Visuals", "灼烧光环特效")
                .push("scorched_aura");

        BUILDER.comment(" ");

        SCORCHED_AURA_ENABLED = BUILDER
                .comment(
                        "是否开启灼烧光环视觉特效（赤焰强化足够的灼烧实体脚底显示火焰光环）。",
                        "Whether to enable scorched aura visual effects (flame ring at feet of scorched entities with sufficient fire power).",
                        "Default: true / 默认：true"
                )
                .define("enabled", true);

        BUILDER.pop();

        BUILDER.comment("Static Shock Aura Visuals", "静电光环特效")
                .push("static_shock_aura");

        BUILDER.comment(" ");

        STATIC_SHOCK_AURA_ENABLED = BUILDER
                .comment(
                        "是否开启静电光环视觉特效（拥有静电层数的实体周围显示电网光环）。",
                        "Whether to enable static shock aura visual effects (electric ring around entity with shock stacks).",
                        "Default: true / 默认：true"
                )
                .define("enabled", true);

        BUILDER.pop();

        BUILDER.comment("Frostbite Aura Visuals", "霜冻光环特效")
                .push("frostbite_aura");

        BUILDER.comment(" ");

        FROSTBITE_AURA_ENABLED = BUILDER
                .comment(
                        "是否开启霜冻光环视觉特效（拥有霜冻层数的实体周围显示冰霜光环和雪花粒子）。",
                        "Whether to enable frostbite aura visual effects (frost ring and snowflake particles around entity with frostbite stacks).",
                        "Default: true / 默认：true"
                )
                .define("enabled", true);

        BUILDER.pop();

        BUILDER.pop();

        SPEC = BUILDER.build();
    }

    public static void register() {
        register("elemental-visuals.toml");
    }

    public static void register(String configPath) {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SPEC, configPath);
    }

    public static void refreshCache() {
        globalVisibilityCheckEnabled = GLOBAL_VISIBILITY_CHECK_ENABLED.get();
        globalViewDistanceMultiplier = GLOBAL_VIEW_DISTANCE_MULTIPLIER.get();

        fireMeleeEnabled = FIRE_MELEE_ENABLED.get();
        fireRangedEnabled = FIRE_RANGED_ENABLED.get();
        natureMeleeEnabled = NATURE_MELEE_ENABLED.get();
        natureRangedEnabled = NATURE_RANGED_ENABLED.get();
        thunderMeleeEnabled = THUNDER_MELEE_ENABLED.get();
        thunderRangedEnabled = THUNDER_RANGED_ENABLED.get();

        staticShockAuraEnabled = STATIC_SHOCK_AURA_ENABLED.get();

        scorchedAuraEnabled = SCORCHED_AURA_ENABLED.get();

        frostbiteAuraEnabled = FROSTBITE_AURA_ENABLED.get();

        paralysisVisualEnabled = PARALYSIS_VISUAL_ENABLED.get();
        paralysisSpiralBaseCount = PARALYSIS_SPIRAL_BASE_COUNT.get();
        paralysisSpiralCountPerStack = PARALYSIS_SPIRAL_COUNT_PER_STACK.get();
        paralysisSpiralRadius = PARALYSIS_SPIRAL_RADIUS.get();
        paralysisSpiralRotationSpeed = PARALYSIS_SPIRAL_ROTATION_SPEED.get();
        paralysisSpiralRiseSpeed = PARALYSIS_SPIRAL_RISE_SPEED.get();
        paralysisDustChance = PARALYSIS_DUST_CHANCE.get();
        paralysisDustCountMin = PARALYSIS_DUST_COUNT_MIN.get();
        paralysisDustCountMax = PARALYSIS_DUST_COUNT_MAX.get();
        paralysisDustSize = PARALYSIS_DUST_SIZE.get();
        paralysisSparkChance = PARALYSIS_SPARK_CHANCE.get();
        paralysisSparkCount = PARALYSIS_SPARK_COUNT.get();

        fireMeleeRadius = FIRE_MELEE_RADIUS.get();
        fireMeleeBaseAngleDegrees = FIRE_MELEE_BASE_ANGLE_DEGREES.get();
        fireMeleeAngleMultiplierBase = FIRE_MELEE_ANGLE_MULTIPLIER_BASE.get();
        fireMeleeAngleMultiplierPerTier = FIRE_MELEE_ANGLE_MULTIPLIER_PER_TIER.get();
        fireMeleeParticleCountBase = FIRE_MELEE_PARTICLE_COUNT_BASE.get();
        fireMeleeParticleCountOffset = FIRE_MELEE_PARTICLE_COUNT_OFFSET.get();
        fireMeleeWaveAmplitude = FIRE_MELEE_WAVE_AMPLITUDE.get();
        fireMeleeWaveFrequency = FIRE_MELEE_WAVE_FREQUENCY.get();
        fireMeleeSoulFlameChance = FIRE_MELEE_SOUL_FLAME_CHANCE.get();
        fireMeleeLavaChance = FIRE_MELEE_LAVA_CHANCE.get();
        fireMeleeSoulChance = FIRE_MELEE_SOUL_CHANCE.get();
        fireMeleeEnableSoulFlame = FIRE_MELEE_ENABLE_SOUL_FLAME.get();
        fireMeleeEnableLava = FIRE_MELEE_ENABLE_LAVA.get();
        fireMeleeEnableSoul = FIRE_MELEE_ENABLE_SOUL.get();

        fireRangedConeMaxRadius = FIRE_RANGED_CONE_MAX_RADIUS.get();
        fireRangedBackOffsetStart = FIRE_RANGED_BACK_OFFSET_START.get();
        fireRangedRotationSpeed = FIRE_RANGED_ROTATION_SPEED.get();
        fireRangedInnerRadiusFactor = FIRE_RANGED_INNER_RADIUS_FACTOR.get();
        fireRangedInnerDelayTicks = FIRE_RANGED_INNER_DELAY_TICKS.get();
        fireRangedActivationInterval = FIRE_RANGED_ACTIVATION_INTERVAL.get();
        fireRangedOuterHelixCountPerTier = FIRE_RANGED_OUTER_HELIX_COUNT_PER_TIER.get();
        fireRangedInnerHelixCountPerTier = FIRE_RANGED_INNER_HELIX_COUNT_PER_TIER.get();
        fireRangedTrailLavaParticleCount = FIRE_RANGED_TRAIL_LAVA_PARTICLE_COUNT.get();
        fireRangedTrailSoulParticleCount = FIRE_RANGED_TRAIL_SOUL_PARTICLE_COUNT.get();
        fireRangedTrailLavaSpread = FIRE_RANGED_TRAIL_LAVA_SPREAD.get();
        fireRangedTrailSoulSpread = FIRE_RANGED_TRAIL_SOUL_SPREAD.get();
        fireRangedEnableOuterHelix = FIRE_RANGED_ENABLE_OUTER_HELIX.get();
        fireRangedEnableInnerHelix = FIRE_RANGED_ENABLE_INNER_HELIX.get();
        fireRangedEnableTrailParticles = FIRE_RANGED_ENABLE_TRAIL_PARTICLES.get();
        fireRangedOuterReverseRotation = FIRE_RANGED_OUTER_REVERSE_ROTATION.get();
        fireRangedInnerReverseRotation = FIRE_RANGED_INNER_REVERSE_ROTATION.get();

        fireImpactFlameParticleCountPerTier = FIRE_IMPACT_FLAME_PARTICLE_COUNT_PER_TIER.get();
        fireImpactFlameSpread = FIRE_IMPACT_FLAME_SPREAD.get();
        fireImpactLavaEnabled = FIRE_IMPACT_LAVA_ENABLED.get();
        fireImpactLavaParticleCountPerTier = FIRE_IMPACT_LAVA_PARTICLE_COUNT_PER_TIER.get();
        fireImpactLavaSpread = FIRE_IMPACT_LAVA_SPREAD.get();
        fireImpactSoulFlameEnabled = FIRE_IMPACT_SOUL_FLAME_ENABLED.get();
        fireImpactSoulFlameCount = FIRE_IMPACT_SOUL_FLAME_COUNT.get();
        fireImpactSoulFlameSpread = FIRE_IMPACT_SOUL_FLAME_SPREAD.get();
        fireImpactCampfireSmokeEnabled = FIRE_IMPACT_CAMPFIRE_SMOKE_ENABLED.get();
        fireImpactSmokeCount = FIRE_IMPACT_SMOKE_COUNT.get();
        fireImpactSmokeSpreadXZ = FIRE_IMPACT_SMOKE_SPREAD_XZ.get();
        fireImpactSmokeSpreadY = FIRE_IMPACT_SMOKE_SPREAD_Y.get();

        fireMobEnabled = FIRE_MOB_ENABLED.get();
        fireMobParticlesPerTier = FIRE_MOB_PARTICLES_PER_TIER.get();
        fireMobHideWhenInvisible = FIRE_MOB_HIDE_WHEN_INVISIBLE.get();
        fireMobHideSelfFirstPerson = FIRE_MOB_HIDE_SELF_FIRST_PERSON.get();

        natureMobEnabled = NATURE_MOB_ENABLED.get();
        natureMobParticlesPerTier = NATURE_MOB_PARTICLES_PER_TIER.get();
        natureMobSpawnHeightOffset = NATURE_MOB_SPAWN_HEIGHT_OFFSET.get();
        natureMobHorizontalSpeed = NATURE_MOB_HORIZONTAL_SPEED.get();
        natureMobHideWhenInvisible = NATURE_MOB_HIDE_WHEN_INVISIBLE.get();
        natureMobHideSelfFirstPerson = NATURE_MOB_HIDE_SELF_FIRST_PERSON.get();

        thunderMobEnabled = THUNDER_MOB_ENABLED.get();
        thunderMobParticlesPerTier = THUNDER_MOB_PARTICLES_PER_TIER.get();
        thunderMobSpawnInterval = THUNDER_MOB_SPAWN_INTERVAL.get();
        thunderMobRadius = THUNDER_MOB_RADIUS.get();
        thunderMobHeightOffset = THUNDER_MOB_HEIGHT_OFFSET.get();
        thunderMobHideWhenInvisible = THUNDER_MOB_HIDE_WHEN_INVISIBLE.get();
        thunderMobHideSelfFirstPerson = THUNDER_MOB_HIDE_SELF_FIRST_PERSON.get();

        frostMobEnabled = FROST_MOB_ENABLED.get();
        frostMobParticlesPerTier = FROST_MOB_PARTICLES_PER_TIER.get();
        frostMobHideWhenInvisible = FROST_MOB_HIDE_WHEN_INVISIBLE.get();
        frostMobHideSelfFirstPerson = FROST_MOB_HIDE_SELF_FIRST_PERSON.get();

        natureMeleeRadius = NATURE_MELEE_RADIUS.get();
        natureMeleeBaseAngleDegrees = NATURE_MELEE_BASE_ANGLE_DEGREES.get();
        natureMeleeAngleMultiplierBase = NATURE_MELEE_ANGLE_MULTIPLIER_BASE.get();
        natureMeleeAngleMultiplierPerTier = NATURE_MELEE_ANGLE_MULTIPLIER_PER_TIER.get();
        natureMeleeParticleCountBase = NATURE_MELEE_PARTICLE_COUNT_BASE.get();
        natureMeleeParticleCountOffset = NATURE_MELEE_PARTICLE_COUNT_OFFSET.get();
        natureMeleeWaveAmplitude = NATURE_MELEE_WAVE_AMPLITUDE.get();
        natureMeleeWaveFrequency = NATURE_MELEE_WAVE_FREQUENCY.get();
        natureMeleeComposterSpeedXZ = NATURE_MELEE_COMPOSTER_SPEED_XZ.get();
        natureMeleeSporeBlossomChance = NATURE_MELEE_SPORE_BLOSSOM_CHANCE.get();
        natureMeleeCherryLeavesEnabled = NATURE_MELEE_CHERRY_LEAVES_ENABLED.get();
        natureMeleeCherryLeavesChance = NATURE_MELEE_CHERRY_LEAVES_CHANCE.get();
        natureMeleeCherryLeavesMinProgress = NATURE_MELEE_CHERRY_LEAVES_MIN_PROGRESS.get();
        natureMeleeWaxOnEnabled = NATURE_MELEE_WAX_ON_ENABLED.get();
        natureMeleeWaxOnMinProgress = NATURE_MELEE_WAX_ON_MIN_PROGRESS.get();

        natureRangedConeMaxRadius = NATURE_RANGED_CONE_MAX_RADIUS.get();
        natureRangedBackOffsetStart = NATURE_RANGED_BACK_OFFSET_START.get();
        natureRangedRotationSpeed = NATURE_RANGED_ROTATION_SPEED.get();
        natureRangedOuterHelixCountPerTier = NATURE_RANGED_OUTER_HELIX_COUNT_PER_TIER.get();
        natureRangedActivationInterval = NATURE_RANGED_ACTIVATION_INTERVAL.get();
        natureRangedTailHelixCountPerTier = NATURE_RANGED_TAIL_HELIX_COUNT_PER_TIER.get();
        natureRangedTailDelayTicks = NATURE_RANGED_TAIL_DELAY_TICKS.get();
        natureRangedTailRadiusFactor = NATURE_RANGED_TAIL_RADIUS_FACTOR.get();
        natureRangedOuterReverseRotation = NATURE_RANGED_OUTER_REVERSE_ROTATION.get();
        natureRangedTailReverseRotation = NATURE_RANGED_TAIL_REVERSE_ROTATION.get();
        natureRangedMainParticleCount = NATURE_RANGED_MAIN_PARTICLE_COUNT.get();
        natureRangedTailParticleCount = NATURE_RANGED_TAIL_PARTICLE_COUNT.get();
        natureRangedCenterParticleEnabled = NATURE_RANGED_CENTER_PARTICLE_ENABLED.get();
        natureRangedCenterParticleCount = NATURE_RANGED_CENTER_PARTICLE_COUNT.get();

        natureImpactHappyVillagerCountPerTier = NATURE_IMPACT_HAPPY_VILLAGER_COUNT_PER_TIER.get();
        natureImpactHappyVillagerSpread = NATURE_IMPACT_HAPPY_VILLAGER_SPREAD.get();
        natureImpactHappyVillagerSpeed = NATURE_IMPACT_HAPPY_VILLAGER_SPEED.get();
        natureImpactSporeBlossomEnabled = NATURE_IMPACT_SPORE_BLOSSOM_ENABLED.get();
        natureImpactSporeBlossomCount = NATURE_IMPACT_SPORE_BLOSSOM_COUNT.get();
        natureImpactSporeBlossomSpreadXZ = NATURE_IMPACT_SPORE_BLOSSOM_SPREAD_XZ.get();
        natureImpactSporeBlossomSpreadY = NATURE_IMPACT_SPORE_BLOSSOM_SPREAD_Y.get();
        natureImpactSporeBlossomSpeed = NATURE_IMPACT_SPORE_BLOSSOM_SPEED.get();
        natureImpactCherryLeavesEnabled = NATURE_IMPACT_CHERRY_LEAVES_ENABLED.get();
        natureImpactCherryLeavesCount = NATURE_IMPACT_CHERRY_LEAVES_COUNT.get();
        natureImpactCherryLeavesSpreadXZ = NATURE_IMPACT_CHERRY_LEAVES_SPREAD_XZ.get();
        natureImpactCherryLeavesSpreadY = NATURE_IMPACT_CHERRY_LEAVES_SPREAD_Y.get();
        natureImpactCherryLeavesSpeed = NATURE_IMPACT_CHERRY_LEAVES_SPEED.get();

        thunderMeleeRadius = THUNDER_MELEE_RADIUS.get();
        thunderMeleeBaseAngleDegrees = THUNDER_MELEE_BASE_ANGLE_DEGREES.get();
        thunderMeleeAngleMultiplierBase = THUNDER_MELEE_ANGLE_MULTIPLIER_BASE.get();
        thunderMeleeAngleMultiplierPerTier = THUNDER_MELEE_ANGLE_MULTIPLIER_PER_TIER.get();
        thunderMeleeParticleCountBase = THUNDER_MELEE_PARTICLE_COUNT_BASE.get();
        thunderMeleeParticleCountOffset = THUNDER_MELEE_PARTICLE_COUNT_OFFSET.get();
        thunderMeleeForwardOffsetFactor = THUNDER_MELEE_FORWARD_OFFSET_FACTOR.get();
        thunderMeleeFallSpeed = THUNDER_MELEE_FALL_SPEED.get();
        thunderMeleeGlowChanceTier2 = THUNDER_MELEE_GLOW_CHANCE_TIER2.get();
        thunderMeleeReversePortalChanceTier3 = THUNDER_MELEE_REVERSE_PORTAL_CHANCE_TIER3.get();
        thunderMeleeArcLineEnabled = THUNDER_MELEE_ARC_LINE_ENABLED.get();
        thunderMeleeArcLineStepFactor = THUNDER_MELEE_ARC_LINE_STEP_FACTOR.get();

        thunderRangedConeMaxRadius = THUNDER_RANGED_CONE_MAX_RADIUS.get();
        thunderRangedBackOffsetStart = THUNDER_RANGED_BACK_OFFSET_START.get();
        thunderRangedRotationSpeed = THUNDER_RANGED_ROTATION_SPEED.get();
        thunderRangedHelixCountPerTier = THUNDER_RANGED_HELIX_COUNT_PER_TIER.get();
        thunderRangedActivationInterval = THUNDER_RANGED_ACTIVATION_INTERVAL.get();
        thunderRangedMainParticleCount = THUNDER_RANGED_MAIN_PARTICLE_COUNT.get();
        thunderRangedTailEndRodEnabled = THUNDER_RANGED_TAIL_END_ROD_ENABLED.get();
        thunderRangedTailEndRodCount = THUNDER_RANGED_TAIL_END_ROD_COUNT.get();
        thunderRangedTailReversePortalEnabled = THUNDER_RANGED_TAIL_REVERSE_PORTAL_ENABLED.get();
        thunderRangedTailReversePortalGroups = THUNDER_RANGED_TAIL_REVERSE_PORTAL_GROUPS.get();
        thunderRangedTailReversePortalCount = THUNDER_RANGED_TAIL_REVERSE_PORTAL_COUNT.get();
        thunderRangedTailReversePortalSpread = THUNDER_RANGED_TAIL_REVERSE_PORTAL_SPREAD.get();
        thunderRangedTailDragonBreathEnabled = THUNDER_RANGED_TAIL_DRAGON_BREATH_ENABLED.get();
        thunderRangedTailDragonBreathGroups = THUNDER_RANGED_TAIL_DRAGON_BREATH_GROUPS.get();
        thunderRangedTailDragonBreathCount = THUNDER_RANGED_TAIL_DRAGON_BREATH_COUNT.get();
        thunderRangedTailDragonBreathSpread = THUNDER_RANGED_TAIL_DRAGON_BREATH_SPREAD.get();

        thunderImpactGlowCountPerTier = THUNDER_IMPACT_GLOW_COUNT_PER_TIER.get();
        thunderImpactGlowSpread = THUNDER_IMPACT_GLOW_SPREAD.get();
        thunderImpactGlowSpeed = THUNDER_IMPACT_GLOW_SPEED.get();
        thunderImpactEndRodCountPerTier = THUNDER_IMPACT_END_ROD_COUNT_PER_TIER.get();
        thunderImpactEndRodSpread = THUNDER_IMPACT_END_ROD_SPREAD.get();
        thunderImpactEndRodSpeed = THUNDER_IMPACT_END_ROD_SPEED.get();
        thunderImpactExtraEndRodEnabled = THUNDER_IMPACT_EXTRA_END_ROD_ENABLED.get();
        thunderImpactExtraEndRodCountPerTier = THUNDER_IMPACT_EXTRA_END_ROD_COUNT_PER_TIER.get();
        thunderImpactExtraEndRodHorizontalSpread = THUNDER_IMPACT_EXTRA_END_ROD_HORIZONTAL_SPREAD.get();
        thunderImpactExtraEndRodVerticalRandom = THUNDER_IMPACT_EXTRA_END_ROD_VERTICAL_RANDOM.get();

        frostMeleeEnabled = FROST_MELEE_ENABLED.get();
        frostRangedEnabled = FROST_RANGED_ENABLED.get();

        frostMeleeRadius = FROST_MELEE_RADIUS.get();
        frostMeleeBaseAngleDegrees = FROST_MELEE_BASE_ANGLE_DEGREES.get();
        frostMeleeAngleMultiplierBase = FROST_MELEE_ANGLE_MULTIPLIER_BASE.get();
        frostMeleeAngleMultiplierPerTier = FROST_MELEE_ANGLE_MULTIPLIER_PER_TIER.get();
        frostMeleeParticleCountBase = FROST_MELEE_PARTICLE_COUNT_BASE.get();
        frostMeleeParticleCountOffset = FROST_MELEE_PARTICLE_COUNT_OFFSET.get();
        frostMeleeWaveAmplitude = FROST_MELEE_WAVE_AMPLITUDE.get();
        frostMeleeWaveFrequency = FROST_MELEE_WAVE_FREQUENCY.get();
        frostMeleeGlowChanceTier2 = FROST_MELEE_GLOW_CHANCE_TIER2.get();
        frostMeleeShardChanceTier3 = FROST_MELEE_SHARD_CHANCE_TIER3.get();
        frostMeleeMistChanceTier3 = FROST_MELEE_MIST_CHANCE_TIER3.get();
        frostMeleeAshChanceTier4 = FROST_MELEE_ASH_CHANCE_TIER4.get();
        frostMeleeMistLineEnabled = FROST_MELEE_MIST_LINE_ENABLED.get();
        frostMeleeMistLineStepFactor = FROST_MELEE_MIST_LINE_STEP_FACTOR.get();

        frostRangedConeMaxRadius = FROST_RANGED_CONE_MAX_RADIUS.get();
        frostRangedBackOffsetStart = FROST_RANGED_BACK_OFFSET_START.get();
        frostRangedRotationSpeed = FROST_RANGED_ROTATION_SPEED.get();
        frostRangedActivationInterval = FROST_RANGED_ACTIVATION_INTERVAL.get();
        frostRangedHelixCountPerTier = FROST_RANGED_HELIX_COUNT_PER_TIER.get();
        frostRangedRingParticleCount = FROST_RANGED_RING_PARTICLE_COUNT.get();
        frostRangedInnerCoreEnabled = FROST_RANGED_INNER_CORE_ENABLED.get();
        frostRangedInnerCoreCount = FROST_RANGED_INNER_CORE_COUNT.get();
        frostRangedInnerDelayTicks = FROST_RANGED_INNER_DELAY_TICKS.get();
        frostRangedInnerRadiusFactor = FROST_RANGED_INNER_RADIUS_FACTOR.get();
        frostRangedTailMistEnabled = FROST_RANGED_TAIL_MIST_ENABLED.get();
        frostRangedTailMistCount = FROST_RANGED_TAIL_MIST_COUNT.get();
        frostRangedTailMistSpread = FROST_RANGED_TAIL_MIST_SPREAD.get();
        frostRangedTailShardEnabled = FROST_RANGED_TAIL_SHARD_ENABLED.get();
        frostRangedTailShardCount = FROST_RANGED_TAIL_SHARD_COUNT.get();
        frostRangedTailShardSpread = FROST_RANGED_TAIL_SHARD_SPREAD.get();

        frostImpactSnowflakeCountPerTier = FROST_IMPACT_SNOWFLAKE_COUNT_PER_TIER.get();
        frostImpactSnowflakeSpread = FROST_IMPACT_SNOWFLAKE_SPREAD.get();
        frostImpactSnowflakeSpeed = FROST_IMPACT_SNOWFLAKE_SPEED.get();
        frostImpactShardCountPerTier = FROST_IMPACT_SHARD_COUNT_PER_TIER.get();
        frostImpactShardSpread = FROST_IMPACT_SHARD_SPREAD.get();
        frostImpactShardSpeed = FROST_IMPACT_SHARD_SPEED.get();
        frostImpactGlowEnabled = FROST_IMPACT_GLOW_ENABLED.get();
        frostImpactGlowCountPerTier = FROST_IMPACT_GLOW_COUNT_PER_TIER.get();
        frostImpactGlowSpread = FROST_IMPACT_GLOW_SPREAD.get();
        frostImpactMistEnabled = FROST_IMPACT_MIST_ENABLED.get();
        frostImpactMistCount = FROST_IMPACT_MIST_COUNT.get();
        frostImpactMistSpread = FROST_IMPACT_MIST_SPREAD.get();
        frostImpactMistSpeed = FROST_IMPACT_MIST_SPEED.get();
        frostImpactBlizzardEnabled = FROST_IMPACT_BLIZZARD_ENABLED.get();
        frostImpactBlizzardRingCount = FROST_IMPACT_BLIZZARD_RING_COUNT.get();
        frostImpactBlizzardRingRadius = FROST_IMPACT_BLIZZARD_RING_RADIUS.get();
        frostImpactBlizzardMistCount = FROST_IMPACT_BLIZZARD_MIST_COUNT.get();

        frostCounterCloudInterval = FROST_COUNTER_CLOUD_INTERVAL.get();
    }
}

