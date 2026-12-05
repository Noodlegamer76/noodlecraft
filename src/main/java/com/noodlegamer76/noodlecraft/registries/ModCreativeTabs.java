package com.noodlegamer76.noodlecraft.registries;

import com.noodlegamer76.noodlecraft.Noodlecraft;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeTabs {
    public static final ResourceKey<CreativeModeTab> NOODLECRAFT_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Noodlecraft.id("noodlecraft_tab")
    );
    public static final CreativeModeTab NOODLECRAFT_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModBlocks.BLACK_MOLD.asItem()))
            .title(Component.translatable("creativeTab.noodlecraft"))
            .displayItems((params, output) -> {
                output.accept(ModBlocks.BLACK_MOLD.asItem());
                output.accept(ModBlocks.BLACK_MOLD_CARPET.asItem());
                output.accept(ModBlocks.WHITE_MUSHROOM.asItem());
                output.accept(ModBlocks.WHITE_MUSHROOM_BLOCK.asItem());
            })
            .build();

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, NOODLECRAFT_CREATIVE_TAB_KEY, NOODLECRAFT_CREATIVE_TAB);
    }
}
