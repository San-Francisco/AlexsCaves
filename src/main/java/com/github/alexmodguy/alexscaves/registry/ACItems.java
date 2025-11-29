package com.github.alexmodguy.alexscaves.registry;

import com.github.alexmodguy.alexscaves.AlexsCaves;
import com.github.alexmodguy.alexscaves.server.item.ACItemRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ACItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, AlexsCaves.MODID);

    public static void register(IEventBus bus) {
        ACItemRegistry.bootstrap();
        ITEMS.register(bus);
    }
}
