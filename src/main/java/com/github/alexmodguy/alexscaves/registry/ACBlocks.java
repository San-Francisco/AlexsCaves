package com.github.alexmodguy.alexscaves.registry;

import com.github.alexmodguy.alexscaves.AlexsCaves;
import com.github.alexmodguy.alexscaves.server.block.ACBlockRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ACBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, AlexsCaves.MODID);

    public static void register(IEventBus bus) {
        ACBlockRegistry.bootstrap();
        BLOCKS.register(bus);
    }
}
