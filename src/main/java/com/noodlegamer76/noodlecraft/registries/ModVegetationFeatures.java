package com.noodlegamer76.noodlecraft.registries;

import com.noodlegamer76.noodlecraft.Noodlecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;

public class ModVegetationFeatures {
    public static final ResourceKey<Feature> BLACK_MOLD_PATCH_BONEMEAL = createKey("black_mold_patch_bonemeal");

    public static ResourceKey<Feature> createKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Noodlecraft.MOD_ID, name));
    }
}
