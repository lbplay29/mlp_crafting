package net.ona.mlpfrien.ponyvisuals.models;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

@OnlyIn(Dist.CLIENT)
public class PonyArmorLayer<T extends AbstractClientPlayer, M extends PonyModel<T>> extends RenderLayer<T, M> {
    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.HEAD};

    private final PonyArmorModel innerModel;
    private final PonyArmorModel outerModel;
    private final HumanoidModel<T> probeModel;

    public PonyArmorLayer(RenderLayerParent<T, M> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.innerModel = new PonyArmorModel(context.bakeLayer(PonyArmorModel.INNER_LAYER));
        this.outerModel = new PonyArmorModel(context.bakeLayer(PonyArmorModel.OUTER_LAYER));
        this.probeModel = new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR));
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T player,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        for (EquipmentSlot slot : SLOTS) {
            renderArmorPiece(poseStack, buffer, player, slot, packedLight);
        }
    }

    private void renderArmorPiece(PoseStack poseStack, MultiBufferSource buffer, T player, EquipmentSlot slot, int packedLight) {
        ItemStack stack = player.getItemBySlot(slot);
        if (!(stack.getItem() instanceof ArmorItem armor) || armor.getEquipmentSlot() != slot) return;

        IClientItemExtensions extensions = IClientItemExtensions.of(stack);
        // items with their own model
        if (extensions.getGenericArmorModel(player, stack, slot, probeModel) != probeModel) return;

        boolean inner = slot == EquipmentSlot.LEGS;
        PonyArmorModel model = inner ? innerModel : outerModel;
        model.copyPose(getParentModel());
        model.showOnly(slot);

        ArmorMaterial material = armor.getMaterial().value();
        int fallbackColor = extensions.getDefaultDyeColor(stack);
        boolean drewAnything = false;
        for (int layerIdx = 0; layerIdx < material.layers().size(); layerIdx++) {
            ArmorMaterial.Layer layer = material.layers().get(layerIdx);
            int color = extensions.getArmorLayerTintColor(stack, player, layer, layerIdx, fallbackColor);
            if (color == 0) continue;

            ResourceLocation humanTexture = ClientHooks.getArmorTexture(player, stack, layer, inner, slot);
            ResourceLocation ponyTexture = PonyArmorTextures.get(humanTexture, slot);
            if (ponyTexture == null) continue;

            model.render(poseStack, buffer.getBuffer(RenderType.armorCutoutNoCull(ponyTexture)), packedLight, OverlayTexture.NO_OVERLAY, color);
            drewAnything = true;
        }

        // TODO armor trims: their sprites use the humanoid layout too and would need converting as well.

        if (drewAnything && stack.hasFoil()) {
            model.render(poseStack, buffer.getBuffer(RenderType.armorEntityGlint()), packedLight, OverlayTexture.NO_OVERLAY, -1);
        }
    }
}
