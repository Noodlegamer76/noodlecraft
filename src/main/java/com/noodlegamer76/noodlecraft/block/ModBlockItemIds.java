package com.noodlegamer76.noodlecraft.block;

import com.noodlegamer76.noodlecraft.Noodlecraft;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class ModBlockItemIds {
    public static final BlockItemId BLACK_MOLD = create("black_mold");
    public static final BlockItemId BLACK_MOLD_CARPET = create("black_mold_carpet");
    public static final BlockItemId WHITE_MUSHROOM = create("white_mushroom");
    public static final BlockItemId WHITE_MUSHROOM_BLOCK = create("white_mushroom_block");

    private static BlockItemId create(String name) {
        Identifier id = Noodlecraft.id(name);
        return BlockItemId.create(id, id);
    }
}