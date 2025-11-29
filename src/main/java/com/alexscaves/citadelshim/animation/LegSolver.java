package com.alexscaves.citadelshim.animation;

import com.alexscaves.citadelshim.client.model.AdvancedModelBox;

/**
 * Minimal placeholder for Citadel's LegSolver utilities. Methods are no-ops but
 * preserve signatures referenced throughout the model implementations.
 */
public class LegSolver {
    public void setFootAngles(AdvancedModelBox limb, float x, float y, float z) {
        limb.setRotation(x, y, z);
    }
}
