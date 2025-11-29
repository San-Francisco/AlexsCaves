package com.alexscaves.citadelshim.server.entity.collision;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public interface ICustomCollisions {
    static Vec3 getAllowedMovementForEntity(Entity entity, Vec3 movement) {
        return movement;
    }
}
