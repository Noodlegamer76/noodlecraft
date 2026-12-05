package com.noodlegamer76.noodlecraft.client.datagen;

import com.noodlegamer76.noodlecraft.registries.ModBlocks;
import com.noodlegamer76.noodlecraft.registries.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricPackOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators generator) {
        generator.createFullAndCarpetBlocks(ModBlocks.BLACK_MOLD, ModBlocks.BLACK_MOLD_CARPET);
        generator.createCrossBlock(ModBlocks.WHITE_MUSHROOM, BlockModelGenerators.PlantType.NOT_TINTED);
        generator.createMushroomBlock(ModBlocks.WHITE_MUSHROOM_BLOCK);
    }

    @Override
    public void generateItemModels(ItemModelGenerators generator) {
        generator.generateFlatItem(ModItems.WHITE_MUSHROOM, ModelTemplates.FLAT_ITEM);
    }

    @Override
    public String getName() {
        return "NoodlecraftModModelProvider";
    }
}