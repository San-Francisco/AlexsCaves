package com.alexscaves.citadelshim.client.model;

import net.minecraft.client.model.geom.ModelPart;

public class AdvancedModelBox {
    private final ModelPart box;

    public AdvancedModelBox(ModelPart box) {
        this.box = box;
    }

    public ModelPart getBox() {
        return box;
    }

    public void setRotation(float x, float y, float z) {
        box.setRotation(x, y, z);
    }

    public void addChild(AdvancedModelBox child) {
        box.addChild(child.getBox());
    }
}
