package com.alexscaves.citadelshim.client.model;

import com.alexscaves.citadelshim.client.model.basic.BasicModelPart;
import net.minecraft.client.model.geom.ModelPart;

import java.util.Collections;

/**
 * Lightweight stand-in for Citadel's AdvancedModelBox. This class intentionally keeps
 * only the fields and builder-style methods the existing models call while deferring
 * all rendering behavior to Minecraft's {@link ModelPart} base implementation.
 */
public class AdvancedModelBox extends ModelPart implements BasicModelPart {
    public float rotateAngleX;
    public float rotateAngleY;
    public float rotateAngleZ;

    public AdvancedModelBox() {
        super(Collections.emptyList(), Collections.emptyMap());
    }

    public AdvancedModelBox(AdvancedEntityModel<?> parent) {
        this();
    }

    public AdvancedModelBox(AdvancedEntityModel<?> parent, String name) {
        this();
    }

    public AdvancedModelBox setRotationPoint(float x, float y, float z) {
        this.setPos(x, y, z);
        return this;
    }

    public AdvancedModelBox setTextureOffset(int u, int v) {
        // texture coordinates are ignored in the shim
        return this;
    }

    public AdvancedModelBox addBox(float x, float y, float z, float dx, float dy, float dz, float delta, boolean mirror) {
        return this;
    }

    public AdvancedModelBox addBox(float x, float y, float z, float dx, float dy, float dz, float delta) {
        return this;
    }

    public AdvancedModelBox addBox(String name, float x, float y, float z, float dx, float dy, float dz, float delta) {
        return this;
    }

    public void setRotation(float x, float y, float z) {
        this.rotateAngleX = x;
        this.rotateAngleY = y;
        this.rotateAngleZ = z;
        this.setRotation(x, y, z, true);
    }

    private void setRotation(float x, float y, float z, boolean syncBase) {
        if (syncBase) {
            this.xRot = x;
            this.yRot = y;
            this.zRot = z;
        }
    }

    public void addChild(AdvancedModelBox child) {
        super.addChild(child);
    }
}
