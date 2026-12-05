package com.noodlegamer76.noodlecraft.client.datagen;

import com.noodlegamer76.noodlecraft.block.ModBlockItemIds;
import com.noodlegamer76.noodlecraft.client.datagen.util.DatagenUtils;
import com.noodlegamer76.noodlecraft.registries.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.tags.BlockItemTagAppender;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagBuilder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copyTagsTo(ModBlockItemIds.BLACK_MOLD, Blocks.MOSS_BLOCK);
        copyTagsTo(ModBlockItemIds.BLACK_MOLD_CARPET, Blocks.MOSS_CARPET);
    }

    public void copyTagsTo(BlockItemId to, Block from) {
        List<TagKey<Block>> tags = DatagenUtils.copyTagsTo(to, from);
        for (TagKey<Block> tag: tags) {
            builder(tag)
                    .add(to);
        }
    }
}