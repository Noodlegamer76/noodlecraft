package com.noodlegamer76.noodlecraft.registries;

import com.noodlegamer76.noodlecraft.Noodlecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;

public class ModTreeFeatures {
    public static final ResourceKey<Feature> WHITE_MUSHROOM = createKey("huge_white_mushroom");

    public static ResourceKey<Feature> createKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Noodlecraft.id(name));
    }
}
