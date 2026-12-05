package com.noodlegamer76.noodlecraft.client.datagen;

import com.noodlegamer76.noodlecraft.Noodlecraft;
import com.noodlegamer76.noodlecraft.block.ModBlockItemIds;
import com.noodlegamer76.noodlecraft.client.datagen.util.DatagenUtils;
import com.noodlegamer76.noodlecraft.registries.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    public static final TagKey<Block> HUGE_WHITE_MUSHROOM_CAN_PLACE_ON = TagKey.create(
            Registries.BLOCK, Noodlecraft.id("huge_white_mushroom_can_place_on")
    );

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copyTagsTo(ModBlockItemIds.BLACK_MOLD, Blocks.MOSS_BLOCK);
        copyTagsTo(ModBlockItemIds.BLACK_MOLD_CARPET, Blocks.MOSS_CARPET);
        copyTagsTo(ModBlockItemIds.WHITE_MUSHROOM, Blocks.BROWN_MUSHROOM);
        copyTagsTo(ModBlockItemIds.WHITE_MUSHROOM_BLOCK, Blocks.BROWN_MUSHROOM_BLOCK);

        builder(HUGE_WHITE_MUSHROOM_CAN_PLACE_ON)
                .add(ModBlockItemIds.BLACK_MOLD)
                .add(BlockItemIds.MYCELIUM)
                .add(BlockItemIds.PODZOL)
                .add(BlockItemIds.CRIMSON_NYLIUM)
                .add(BlockItemIds.WARPED_NYLIUM);

        builder(BlockTags.OVERRIDES_MUSHROOM_LIGHT_REQUIREMENT)
                .add(ModBlockItemIds.BLACK_MOLD);
    }

    public void copyTagsTo(BlockItemId to, Block from) {
        List<TagKey<Block>> tags = DatagenUtils.copyBlockTagsTo(to, from);
        for (TagKey<Block> tag: tags) {
            builder(tag)
                    .add(to);
        }
    }
}