package net.ona.mlpfrien.ponyvisuals.generic.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.ElytraModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.ponyvisuals.generic.GenericPonyModel;

@OnlyIn(Dist.CLIENT)
public class PonyElytraLayer<T extends LivingEntity, M extends GenericPonyModel<T>> extends RenderLayer<T, M> {
    private static final ResourceLocation WINGS_LOCATION = ResourceLocation.withDefaultNamespace("textures/entity/elytra.png");

    private static final float WING_ROOT_Y = 2.0F;
    private static final float WING_ROOT_Z = -7.0F;

    private static final float WING_PITCH_DEG = 90.0F;

    private final ElytraModel<T> elytraModel;

    public PonyElytraLayer(RenderLayerParent<T, M> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.elytraModel = new ElytraModel<>(context.bakeLayer(ModelLayers.ELYTRA));
    }

    public static boolean wearsElytra( LivingEntity player) {
        ItemStack stack = player.getItemBySlot(EquipmentSlot.CHEST);
        return stack.is(Items.ELYTRA) || (stack.canElytraFly(player) && !player.getData(PonyAttachments.PONY_DATA).race().canFly());
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T player, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        if (!wearsElytra(player)) return;
        ItemStack stack = player.getItemBySlot(EquipmentSlot.CHEST);
        M model = getParentModel();
        if (!model.body.visible) return;

        ResourceLocation texture = WINGS_LOCATION;
        if (player instanceof AbstractClientPlayer playerReal) {
            PlayerSkin skin = playerReal.getSkin();
            if (skin.elytraTexture() != null) {
                texture = skin.elytraTexture();
            } else if (skin.capeTexture() != null && playerReal.isModelPartShown(PlayerModelPart.CAPE)) {
                texture = skin.capeTexture();
            }
        }

        poseStack.pushPose();
        model.root.translateAndRotate(poseStack);
        model.body.translateAndRotate(poseStack);
        poseStack.translate(0.0F, WING_ROOT_Y / 16.0F, WING_ROOT_Z / 16.0F);
        poseStack.mulPose(Axis.XP.rotationDegrees(WING_PITCH_DEG));
        poseStack.translate(0.0F, 0.0F, 0.125F); // vanilla's offset from the back

        model.copyPropertiesTo(elytraModel);
        elytraModel.setupAnim(player, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        VertexConsumer consumer = ItemRenderer.getArmorFoilBuffer(buffer, RenderType.armorCutoutNoCull(texture), stack.hasFoil());
        elytraModel.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }
}
