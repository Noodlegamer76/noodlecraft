package com.noodlegamer76.noodlecraft.registries;

import com.noodlegamer76.noodlecraft.block.ModBlockItemIds;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.function.Function;

public class ModBlocks {
    public static final Block BLACK_MOLD = register(
            ModBlockItemIds.BLACK_MOLD,
            p -> new BonemealableFeaturePlacerBlock(ModVegetationFeatures.BLACK_MOLD_PATCH_BONEMEAL, p),
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.1F)
                    .sound(SoundType.MOSS)
                    .pushReaction(PushReaction.POPPED)
    );

    public static final Block BLACK_MOLD_CARPET = register(
            ModBlockItemIds.BLACK_MOLD_CARPET,
            CarpetBlock::new,
            BlockBehaviour.Properties.of()
                    .ignitedByLava()
                    .mapColor(BLACK_MOLD.defaultMapColor())
                    .strength(0.1F)
                    .sound(SoundType.MOSS_CARPET)
                    .pushReaction(PushReaction.POPPED)
                    .noOcclusion()
    );

    private static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        Block block = register(id.block(), blockFactory, properties);

        BlockItem blockItem = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }

    private static Block register(ResourceKey<Block> id, Function<BlockBehaviour.Properties, Block> blockFactory, BlockBehaviour.Properties properties) {
        Block block = blockFactory.apply(properties.setId(id));

        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void initialize() {
    }
}
