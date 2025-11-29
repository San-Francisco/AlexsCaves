package com.alexscaves.citadelshim.client.model;

import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.world.entity.Entity;

public class AdvancedEntityModel<T extends Entity> extends HierarchicalModel<T> {
    protected final ModelPart root;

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
}
