package net.ona.mlpfrien.ponyvisuals;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.ona.mlpfrien.ponyvisuals.player.models.PonyModel;

@OnlyIn(Dist.CLIENT)
public class HornAuraLayer<T extends AbstractClientPlayer, M extends PonyModel<T>> extends RenderLayer<T, M> {
    private static final float HORN_ALPHA_MULTIPLIER = 1.0F;

    public HornAuraLayer(RenderLayerParent<T, M> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T player, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        M model = getParentModel();

        if (!model.head.visible || !model.Horn.visible || !model.HornOverlay.visible) return;
        if (player.isInvisible()) return;

        int rgb = MagicAuraRenderer.auraRgb(player);
        if (rgb < 0) return;
        float alpha = Mth.clamp(MagicAuraRenderer.auraAlpha(player) * HORN_ALPHA_MULTIPLIER, 0.0F, 1.0F);
        int argb = ((int) (alpha * 255.0F) << 24) | rgb;

        // Walk down the same chain of parts the model uses: root -> head -> Horn -> HornOverlay.
        poseStack.pushPose();
        model.root.translateAndRotate(poseStack);
        model.head.translateAndRotate(poseStack);
        model.Horn.translateAndRotate(poseStack);
        model.HornOverlay.render(poseStack, buffer.getBuffer(MagicAuraRenderer.auraRenderType()),
                LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, argb);
        poseStack.popPose();
    }
}
