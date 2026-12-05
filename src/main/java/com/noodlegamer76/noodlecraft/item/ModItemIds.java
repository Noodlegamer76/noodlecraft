package com.noodlegamer76.noodlecraft.item;

import com.noodlegamer76.noodlecraft.Noodlecraft;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {

    public static ResourceKey<Item> create(String name) {
        return ResourceKey.create(Registries.ITEM, Noodlecraft.id(name));
    }
}