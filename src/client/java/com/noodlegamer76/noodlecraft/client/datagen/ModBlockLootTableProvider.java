package com.noodlegamer76.noodlecraft.client.datagen;

import com.noodlegamer76.noodlecraft.registries.ModBlocks;
import com.noodlegamer76.noodlecraft.registries.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class ModBlockLootTableProvider extends FabricBlockLootSubProvider {
    public ModBlockLootTableProvider(FabricPackOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        dropSelf(ModBlocks.BLACK_MOLD);
        dropSelf(ModBlocks.BLACK_MOLD_CARPET);
        dropSelf(ModBlocks.WHITE_MUSHROOM);
        add(ModBlocks.WHITE_MUSHROOM_BLOCK, createMushroomBlockDrop(ModBlocks.WHITE_MUSHROOM_BLOCK, ModItems.WHITE_MUSHROOM));
    }
}