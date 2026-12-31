package net.ona.mlpfrien.ponyvisuals.enderman;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.EnderMan;
import net.ona.mlpfrien.ponyvisuals.generic.render.GenericPonyRenderer;
import net.ona.mlpfrien.ponyvisuals.skeleton.SkeletonPonyModel;

public class EnderManPonyRenderer extends GenericPonyRenderer<EnderMan, EnderManPonyModel<EnderMan>> {
    public EnderManPonyRenderer(EntityRendererProvider.Context context, EnderManPonyModel<EnderMan> model, float shadowRadius) {
        super(context, model, shadowRadius);
        this.addLayer(new EnderManEyesLayer<>(this));
    }
}
