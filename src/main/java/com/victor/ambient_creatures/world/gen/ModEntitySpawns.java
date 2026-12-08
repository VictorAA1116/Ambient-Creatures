package com.victor.ambient_creatures.world.gen;

import com.victor.ambient_creatures.world.entity.ModEntities;
import com.victor.ambient_creatures.world.entity.animal.Capybara;
import com.victor.ambient_creatures.world.entity.animal.Owl;
import com.victor.ambient_creatures.world.entity.animal.Penguin;
import com.victor.ambient_creatures.world.entity.animal.Raccoon;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;

public class ModEntitySpawns
{
    public static boolean canCapybaraSpawn(EntityType<Capybara> type, ServerLevelAccessor level, EntitySpawnReason spawnReason, BlockPos blockPos, RandomSource random)
    {

        if (Capybara.checkCapybaraSpawnRules(type, level,spawnReason, blockPos, random))
        {
            return true;
        }

        if (level.getBlockState(blockPos).getBlock() == Blocks.WATER && level.getBlockState(blockPos.above()).isAir())
        {
            return true;
        }

        return false;
    }

    public static boolean canOwlSpawn(EntityType<Owl> type, ServerLevelAccessor level, EntitySpawnReason spawnReason, BlockPos blockPos, RandomSource random)
    {
        if (Animal.checkAnimalSpawnRules(type, level, spawnReason, blockPos, random))
        {
            return true;
        }

        if
        (
            level.getBlockState(blockPos).getBlock() == Blocks.OAK_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.SPRUCE_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.BIRCH_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.JUNGLE_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.ACACIA_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.DARK_OAK_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.AZALEA_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.FLOWERING_AZALEA_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.MANGROVE_LEAVES
            || level.getBlockState(blockPos).getBlock() == Blocks.CHERRY_LEAVES
            || level.getBlockState(blockPos).isAir()
        )
        {
            return true;
        }

        return false;
    }

    public static boolean canPenguinSpawn(EntityType<Penguin> type, ServerLevelAccessor level, EntitySpawnReason spawnReason, BlockPos blockPos, RandomSource random)
    {
        BlockState stateBelow = level.getBlockState(blockPos.below());

        if (Animal.checkAnimalSpawnRules(type, level, spawnReason, blockPos, random))
        {
            return true;
        }

        if (stateBelow.is(Blocks.ICE) || stateBelow.is(Blocks.PACKED_ICE) || stateBelow.is(Blocks.BLUE_ICE))
        {
            return true;
        }

        if (level.getBlockState(blockPos).getBlock() == Blocks.WATER && level.getBlockState(blockPos.above()).isAir())
        {
            return true;
        }

        return false;
    }

    public static boolean canRaccoonSpawn(EntityType<Raccoon> type, ServerLevelAccessor level, EntitySpawnReason spawnReason, BlockPos blockPos, RandomSource random)
    {
        if (Animal.checkAnimalSpawnRules(type, level, spawnReason, blockPos, random))
        {
            return true;
        }

        return false;
    }

    public static void  addSpawns()
    {
        // Capybara Spawns
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(
                        Biomes.SWAMP,
                        Biomes.MANGROVE_SWAMP,
                        Biomes.JUNGLE,
                        Biomes.SPARSE_JUNGLE,
                        Biomes.BAMBOO_JUNGLE,
                        Biomes.RIVER,
                        Biomes.SAVANNA
                ),
                MobCategory.CREATURE, ModEntities.CAPYBARA, 30, 3, 6
        );

        SpawnPlacements.register(ModEntities.CAPYBARA, SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntitySpawns::canCapybaraSpawn);

        // Owl Spawns
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(
                        Biomes.FOREST,
                        Biomes.BIRCH_FOREST,
                        Biomes.DAPPLED_FOREST,
                        Biomes.DARK_FOREST,
                        Biomes.FLOWER_FOREST,
                        Biomes.OLD_GROWTH_BIRCH_FOREST,
                        Biomes.OLD_GROWTH_PINE_TAIGA,
                        Biomes.OLD_GROWTH_SPRUCE_TAIGA,
                        Biomes.TAIGA,
                        Biomes.SNOWY_TAIGA
                ),
                MobCategory.CREATURE, ModEntities.OWL, 30, 1, 3
        );

        SpawnPlacements.register(ModEntities.OWL, SpawnPlacementTypes.NO_RESTRICTIONS, Heightmap.Types.MOTION_BLOCKING, ModEntitySpawns::canOwlSpawn);

        // Penguin Spawns
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(
                        Biomes.STONY_SHORE,
                        Biomes.ICE_SPIKES,
                        Biomes.FROZEN_OCEAN,
                        Biomes.DEEP_FROZEN_OCEAN,
                        Biomes.FROZEN_RIVER
                ),
                MobCategory.CREATURE, ModEntities.PENGUIN, 50, 3, 10
        );

        SpawnPlacements.register(ModEntities.PENGUIN, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntitySpawns::canPenguinSpawn);

        // Raccoon Spawns
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(
                        Biomes.FOREST,
                        Biomes.BIRCH_FOREST,
                        Biomes.DAPPLED_FOREST,
                        Biomes.DARK_FOREST,
                        Biomes.FLOWER_FOREST,
                        Biomes.CHERRY_GROVE,
                        Biomes.OLD_GROWTH_BIRCH_FOREST,
                        Biomes.OLD_GROWTH_PINE_TAIGA,
                        Biomes.OLD_GROWTH_SPRUCE_TAIGA,
                        Biomes.TAIGA,
                        Biomes.RIVER
                ),
                MobCategory.CREATURE, ModEntities.RACCOON, 30, 1, 3
        );

        SpawnPlacements.register(ModEntities.RACCOON, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModEntitySpawns::canRaccoonSpawn);
    }
}
