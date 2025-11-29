package com.alexscaves.citadelshim.client;

import net.minecraft.client.renderer.RenderTarget;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public class PostEffectRegistry {
    public static void registerEffect(ResourceLocation effect) {
        // no-op
    }

    public static void renderEffectForNextTick(ResourceLocation effect) {
        // no-op
    }

    @Nullable
    public static RenderTarget getRenderTargetFor(ResourceLocation effect) {
        return null;
    }
}
