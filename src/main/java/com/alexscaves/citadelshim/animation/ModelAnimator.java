package com.alexscaves.citadelshim.animation;

import com.alexscaves.citadelshim.client.model.AdvancedModelBox;
import net.minecraft.world.entity.Entity;

public class ModelAnimator {
    public static ModelAnimator create() {
        return new ModelAnimator();
    }

    public void update(Entity entity) {
    }

    public void setAnimation(Animation animation) {
    }

    public void startKeyframe(int length) {
    }

    public void endKeyframe() {
    }

    public void resetKeyframe(int length) {
    }

    public void rotate(AdvancedModelBox part, float x, float y, float z) {
        if (part != null) {
            part.setRotation(x, y, z);
        }
    }

    public void move(AdvancedModelBox part, float x, float y, float z) {
        if (part != null) {
            part.setPos(part.x + x, part.y + y, part.z + z);
        }
    }
}
