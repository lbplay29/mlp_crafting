package net.ona.mlpfrien.ponyvisuals.enderman;

import net.minecraft.client.model.SpiderModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.monster.EnderMan;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import net.ona.mlpfrien.ponyvisuals.generic.GenericPonyModel;

public class EnderManEyesLayer<T extends EnderMan, M extends EnderManPonyModel<T>> extends EyesLayer<T, M> {
    private static final RenderType ENDER_EYES = RenderType.eyes(ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID,"textures/entity/enderman_eyes.png"));

    public EnderManEyesLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public RenderType renderType() {
        return ENDER_EYES;
    }
}
