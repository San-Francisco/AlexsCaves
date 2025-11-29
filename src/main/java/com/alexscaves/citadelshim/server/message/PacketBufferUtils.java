package com.alexscaves.citadelshim.server.message;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;

public class PacketBufferUtils {
    public static CompoundTag readTag(FriendlyByteBuf buf) {
        return buf.readNbt();
    }

    public static void writeTag(FriendlyByteBuf buf, CompoundTag tag) {
        buf.writeNbt(tag);
    }
}
