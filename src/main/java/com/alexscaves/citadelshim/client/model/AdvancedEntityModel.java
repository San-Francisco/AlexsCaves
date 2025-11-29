package com.alexscaves.citadelshim.client.model;

import com.alexscaves.citadelshim.animation.Animation;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

import java.util.Collections;

/**
 * Lightweight AdvancedEntityModel replacement that preserves the API surface area used by
 * Alex's Caves models while deferring all heavy lifting. Most helpers are no-ops so the
 * codebase can compile before full animation parity is implemented.
 */
public class AdvancedEntityModel<T extends Entity> extends HierarchicalModel<T> {
    protected final ModelPart root;

    public AdvancedEntityModel() {
        this(new ModelPart(Collections.emptyList(), Collections.emptyMap()));
    }

    public AdvancedEntityModel(ModelPart root) {
        this.root = root;
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        // no-op stub
    }

    @Override
    public ModelPart root() {
        return root;
    }

    public void updateDefaultPose() {
    }

    public void resetToDefaultPose() {
    }

    public void progressRotationPrev(AdvancedModelBox box, float progress, float x, float y, float z, float weight) {
        if (box != null) {
            box.rotateAngleX = box.rotateAngleX + (x - box.rotateAngleX) * progress * weight;
            box.rotateAngleY = box.rotateAngleY + (y - box.rotateAngleY) * progress * weight;
            box.rotateAngleZ = box.rotateAngleZ + (z - box.rotateAngleZ) * progress * weight;
        }
    }

    public void flap(AdvancedModelBox box, float speed, float degree, boolean invert, float offset, float weight, float time, float intensity) {
        if (box != null) {
            float direction = invert ? -1F : 1F;
            box.rotateAngleZ += Math.sin(time * speed + offset) * degree * direction * intensity;
        }
    }

    public void swing(AdvancedModelBox box, float speed, float degree, boolean invert, float offset, float weight, float time, float intensity) {
        if (box != null) {
            float direction = invert ? -1F : 1F;
            box.rotateAngleY += Math.sin(time * speed + offset) * degree * direction * intensity + weight * intensity;
        }
    }

    public void walk(AdvancedModelBox box, float speed, float degree, boolean invert, float offset, float weight, float time, float intensity) {
        if (box != null) {
            float direction = invert ? -1F : 1F;
            box.rotateAngleX += Math.sin(time * speed + offset) * degree * direction * intensity + weight * intensity;
        }
    }

    public void bob(AdvancedModelBox box, float speed, float degree, boolean bounce, float time, float intensity) {
        if (box != null) {
            float curve = (bounce ? Math.abs((float) Math.sin(time * speed)) : (float) Math.sin(time * speed)) * degree * intensity;
            box.setPos(box.x, box.y + curve, box.z);
        }
    }

    public void faceTarget(AdvancedModelBox box, float netHeadYaw, float headPitch, float scale) {
        if (box != null) {
            box.rotateAngleY = netHeadYaw * (scale / (180F / (float) Math.PI));
            box.rotateAngleX = headPitch * (scale / (180F / (float) Math.PI));
        }
    }

    public void animate(Animation animation) {
        // placeholder for animation hooks
    }
}
