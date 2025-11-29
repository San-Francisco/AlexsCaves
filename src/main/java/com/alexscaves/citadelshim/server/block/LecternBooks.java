package com.alexscaves.citadelshim.server.block;

import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

public class LecternBooks {
    public static final Map<ResourceLocation, BookData> BOOKS = new HashMap<>();

    public record BookData(int coverColor, int pageColor) {
    }
}
