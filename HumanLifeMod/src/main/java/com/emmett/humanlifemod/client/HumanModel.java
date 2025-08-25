package com.emmett.humanlifemod.client;

import com.emmett.humanlifemod.entity.HumanEntity;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;

public class HumanModel<T extends HumanEntity> extends HumanoidModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(
            new ResourceLocation("humanlifemod", "human"), "main");

    public HumanModel(ModelPart root) {
        super(root);
    }
}