package net.ona.mlpfrien.ponyvisuals.skeleton;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.ona.mlpfrien.ponyvisuals.generic.render.GenericPonyRenderer;

public class SkeletonPonyRenderer extends GenericPonyRenderer<AbstractSkeleton, SkeletonPonyModel> {
    public SkeletonPonyRenderer(EntityRendererProvider.Context context, SkeletonPonyModel model, float shadowRadius) {
        super(context, model, shadowRadius);
    }
}
