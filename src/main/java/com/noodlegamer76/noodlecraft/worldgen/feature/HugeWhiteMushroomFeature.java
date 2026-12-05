package com.noodlegamer76.noodlecraft.worldgen.feature;

import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.AbstractHugeMushroomFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record HugeWhiteMushroomFeature(
        Holder<BlockStateProvider> capProvider,
        Holder<BlockStateProvider> stemProvider,
        int foliageRadius,
        BlockPredicate canPlaceOn
) implements AbstractHugeMushroomFeature
{
    public static final MapCodec<HugeWhiteMushroomFeature> CODEC =
            RecordCodecBuilder.mapCodec(instance ->
                    instance.group(
                            BlockStateProvider.CODEC
                                    .fieldOf("cap_provider")
                                    .forGetter(HugeWhiteMushroomFeature::capProvider),
                            BlockStateProvider.CODEC
                                    .fieldOf("stem_provider")
                                    .forGetter(HugeWhiteMushroomFeature::stemProvider),
                            Codec.INT
                                    .optionalFieldOf("foliage_radius", 3)
                                    .forGetter(HugeWhiteMushroomFeature::foliageRadius),
                            BlockPredicate.CODEC
                                    .fieldOf("can_place_on")
                                    .forGetter(HugeWhiteMushroomFeature::canPlaceOn)
                    ).apply(instance, HugeWhiteMushroomFeature::new)
            );

    public MapCodec<HugeWhiteMushroomFeature> codec() {
        return CODEC;
    }

    @Override
    public void makeCap(WorldGenLevel level, RandomSource random, BlockPos origin, int treeHeight, BlockPos.MutableBlockPos blockPos) {
        for (int dx = -foliageRadius; dx <= foliageRadius; ++dx) {
            for (int dz = -foliageRadius; dz <= foliageRadius; ++dz) {
                int currentRadius = Math.max(Math.abs(dx), Math.abs(dz));

                boolean minX = dx == -foliageRadius;
                boolean maxX = dx == foliageRadius;
                boolean minZ = dz == -foliageRadius;
                boolean maxZ = dz == foliageRadius;
                boolean xEdge = minX || maxX;
                boolean zEdge = minZ || maxZ;
                if (xEdge && zEdge) continue;


                int height = treeHeight - currentRadius;

                boolean heightMinX = dx == -currentRadius;
                boolean heightMaxX = dx == currentRadius;
                boolean heightMinZ = dz == -currentRadius;
                boolean heightMaxZ = dz == currentRadius;

                blockPos.setWithOffset(origin, dx, height, dz);

                boolean west = heightMinX || zEdge && dx == 1 - currentRadius;
                boolean east = heightMaxX || zEdge && dx == currentRadius - 1;
                boolean north = heightMinZ || xEdge && dz == 1 - currentRadius;
                boolean south = heightMaxZ || xEdge && dz == currentRadius - 1;

                BlockState state = capProvider.value().getState(level, random, blockPos);
                if (state.hasProperty(HugeMushroomBlock.WEST) && state.hasProperty(HugeMushroomBlock.EAST) && state.hasProperty(HugeMushroomBlock.NORTH) && state.hasProperty(HugeMushroomBlock.SOUTH)) {
                    state = (state.setValue(HugeMushroomBlock.WEST, west)).setValue(HugeMushroomBlock.EAST, east).setValue(HugeMushroomBlock.NORTH, north).setValue(HugeMushroomBlock.SOUTH, south);
                }
                placeMushroomBlock(level, blockPos, state);
            }
        }
    }

    @Override
    public int getTreeHeight(RandomSource random) {
        int treeHeight = random.nextInt(4) + 5;
        if (random.nextInt(12) == 0) {
            treeHeight *= 2;
        }
        return treeHeight;
    }

    @Override
    public int getTreeRadiusForHeight(int trunkHeight, int treeHeight, int leafRadius, int yo) {
        return yo <= 3 ? 0 : leafRadius;
    }
}

