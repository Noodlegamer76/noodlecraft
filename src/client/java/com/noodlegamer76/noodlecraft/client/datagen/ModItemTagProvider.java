package com.noodlegamer76.noodlecraft.client.datagen;

import com.noodlegamer76.noodlecraft.block.ModBlockItemIds;
import com.noodlegamer76.noodlecraft.client.datagen.util.DatagenUtils;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.references.BlockItemId;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copyTagsTo(ModBlockItemIds.BLACK_MOLD, Items.MOSS_BLOCK);
        copyTagsTo(ModBlockItemIds.BLACK_MOLD_CARPET, Items.MOSS_CARPET);
        copyTagsTo(ModBlockItemIds.WHITE_MUSHROOM, Items.BROWN_MUSHROOM);
        copyTagsTo(ModBlockItemIds.WHITE_MUSHROOM_BLOCK, Items.BROWN_MUSHROOM);
    }

    public void copyTagsTo(BlockItemId to, Item from) {
        List<TagKey<Item>> tags = DatagenUtils.copyItemTagsTo(to, from);
        for (TagKey<Item> tag: tags) {
            builder(tag)
                    .add(to);
        }
    }
}