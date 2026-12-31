package net.ona.mlpfrien.ponyvisuals.generic.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.Model;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityAttachment;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.ClientHooks;
import net.ona.mlpfrien.ponyvisuals.generic.GenericPonyModel;
import net.ona.mlpfrien.ponyvisuals.generic.PonyTextureManager;
import net.ona.mlpfrien.ponyvisuals.generic.layers.PonyArmorLayer;
import net.ona.mlpfrien.ponyvisuals.generic.layers.PonyElytraLayer;
import net.ona.mlpfrien.ponyvisuals.generic.layers.PonyHeadLayer;
import net.ona.mlpfrien.ponyvisuals.generic.layers.PonyItemInHand;
import net.ona.mlpfrien.ponyvisuals.generic.layers.HornAuraLayer;
import net.ona.mlpfrien.ponyvisuals.player.PlayerPonyModel;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

import java.io.IOException;

public class GenericPonyRenderer<T extends LivingEntity, M extends GenericPonyModel<T>> extends LivingEntityRenderer<T, M> {
    public GenericPonyRenderer(EntityRendererProvider.Context context, M model, float shadowRadius) {
        super(context, model, shadowRadius);
        this.addLayer(new PonyItemInHand<>(this,context.getItemInHandRenderer()));
        this.addLayer(new HornAuraLayer<>(this));
        this.addLayer(new PonyArmorLayer<>(this, context));
        this.addLayer(new PonyHeadLayer<>(this, context));
        this.addLayer(new PonyElytraLayer<>(this, context));
    }

    public Vec3 getRenderOffset(T entity, float partialTicks) {
        return new Vec3(0.0, (double)(entity.getScale() * -2.0F) / 16.0, 0.0);
    }

    public @NotNull ResourceLocation getTextureLocation(T player) {
        try {
            return PonyTextureManager.getTexture(player);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    protected void scale(T livingEntity, PoseStack poseStack, float partialTickTime) {
        float f = 0.9375F;
        poseStack.scale(0.9375F, 0.9375F, 0.9375F);
    }

    protected void renderNameTag(T entity, Component displayName, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight, float partialTick) {
        if (!entity.hasCustomName()) return;
        double d0 = this.entityRenderDispatcher.distanceToSqr(entity);
        if (ClientHooks.isNameplateInRenderDistance(entity, d0)) {
            Vec3 vec3 = entity.getAttachments().getNullable(EntityAttachment.NAME_TAG, 0, entity.getViewYRot(partialTick));
            if (vec3 != null) {
                boolean flag = !entity.isDiscrete();
                int i = "deadmau5".equals(displayName.getString()) ? -10 : 0;
                poseStack.pushPose();
                poseStack.translate(vec3.x, vec3.y + (double)0.5F, vec3.z);
                poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
                poseStack.scale(0.025F, -0.025F, 0.025F);
                Matrix4f matrix4f = poseStack.last().pose();
                float f = Minecraft.getInstance().options.getBackgroundOpacity(0.25F);
                int j = (int)(f * 255.0F) << 24;
                Font font = this.getFont();
                float f1 = (float)(-font.width(displayName) / 2);
                font.drawInBatch(displayName, f1, (float)i, 553648127, false, matrix4f, bufferSource, flag ? Font.DisplayMode.SEE_THROUGH : Font.DisplayMode.NORMAL, j, packedLight);
                if (flag) {
                    font.drawInBatch(displayName, f1, (float)i, -1, false, matrix4f, bufferSource, Font.DisplayMode.NORMAL, 0, packedLight);
                }

                poseStack.popPose();
            }
        }
    }

    @Override
    protected void setupRotations(T entity, PoseStack poseStack, float bob, float yBodyRot, float partialTick, float scale) {
        super.setupRotations(entity, poseStack, bob, yBodyRot, partialTick, scale);
        if (!(entity instanceof Player)) poseStack.translate(0,0.125f,0);
    }
}
