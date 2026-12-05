package com.noodlegamer76.noodlecraft.registries;

import com.noodlegamer76.noodlecraft.block.ModBlockItemIds;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.references.BlockItemIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.function.BiFunction;
import java.util.function.Function;

public class ModItems {
    public static final Item WHITE_MUSHROOM = registerBlock(
            ModBlockItemIds.WHITE_MUSHROOM,
            ModBlocks.WHITE_MUSHROOM,
            new Item.Properties()
                    .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
    );

    public static final Item WHITE_MUSHROOM_BLOCK = registerBlock(
            ModBlockItemIds.WHITE_MUSHROOM_BLOCK,
            ModBlocks.WHITE_MUSHROOM_BLOCK,
            new Item.Properties()
                    .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH)
    );

    private static Item registerBlock(BlockItemId id, Block block, Item.Properties properties) {
        return registerBlock(id, block, BlockItem::new, properties);
    }

    private static Item registerBlock(BlockItemId id, Block block, BiFunction<Block, Item.Properties, Item> itemFactory, Item.Properties properties) {
        return register(id.item(), (Item.Properties p) -> itemFactory.apply(block, p), properties.useBlockDescriptionPrefix().requiredFeatures(block.requiredFeatures()));
    }

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void initialize() {

    }
}