package com.emmett.humanlifemod.client;

import com.emmett.humanlifemod.entity.HumanEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.ResourceLocation;

public class HumanRenderer extends HumanoidMobRenderer<HumanEntity, HumanModel<HumanEntity>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("humanlifemod", "textures/entity/human.png");

    public HumanRenderer(EntityRendererProvider.Context context) {
        super(context, new HumanModel<>(context.bakeLayer(HumanModel.LAYER_LOCATION)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(HumanEntity entity) {
        return TEXTURE;
    }
}