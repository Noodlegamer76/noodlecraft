package com.noodlegamer76.noodlecraft.client.datagen;

import com.noodlegamer76.noodlecraft.registries.ModBlocks;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        generator.createFullAndCarpetBlocks(ModBlocks.BLACK_MOLD, ModBlocks.BLACK_MOLD_CARPET);
    }



    @Override
    public void generateItemModels(ItemModelGenerators generator) {
    }

    @Override
    public String getName() {
        return "NoodlecraftModModelProvider";
    }
}