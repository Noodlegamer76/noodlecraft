package com.noodlegamer76.noodlecraft.worldgen.feature;

import com.mojang.serialization.MapCodec;
import com.noodlegamer76.noodlecraft.Noodlecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeatureTypes;
import net.minecraft.world.level.levelgen.feature.HugeBrownMushroomFeature;

public class ModFeatures {
    public static final MapCodec<HugeWhiteMushroomFeature> HUGE_WHITE_MUSHROOM =
            Registry.register(
                    BuiltInRegistries.FEATURE_TYPE,
                    Noodlecraft.id("huge_white_mushroom"),
                    HugeWhiteMushroomFeature.CODEC
            );

    public static void initialize() {

    }
}
