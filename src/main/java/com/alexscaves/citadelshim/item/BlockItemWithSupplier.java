package com.alexscaves.citadelshim.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public class BlockItemWithSupplier extends BlockItem {
    public BlockItemWithSupplier(Supplier<? extends Block> block, Item.Properties properties) {
        super(block.get(), properties);
    }
}
