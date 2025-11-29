package com.alexscaves.citadelshim.server.entity.pathfinding.raycoms;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.level.Level;

/**
 * Simplified navigation placeholder. MovementType values are accepted but ignored for now.
 */
public class AdvancedPathNavigate extends GroundPathNavigation {
    public enum MovementType {WALKING, FLYING}

    public AdvancedPathNavigate(Mob mob, Level level, MovementType movementType, float width, float height, PathingStuckHandler handler) {
        super(mob, level);
    }
}
