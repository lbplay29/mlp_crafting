package net.ona.mlpfrien.ponyvisuals.generic.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.armortrim.ArmorTrim;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.ClientHooks;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.ona.mlpfrien.ponyvisuals.generic.GenericPonyModel;
import net.ona.mlpfrien.ponyvisuals.generic.HumanoidArmorPoser;
import net.ona.mlpfrien.ponyvisuals.generic.PonyArmorModel;
import net.ona.mlpfrien.ponyvisuals.generic.PonyArmorTextures;

@OnlyIn(Dist.CLIENT)
public class PonyArmorLayer<T extends LivingEntity, M extends GenericPonyModel<T>> extends RenderLayer<T, M> {
    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.HEAD};

    private final PonyArmorModel innerModel;
    private final PonyArmorModel outerModel;

    private final HumanoidModel<T> humanInnerModel;
    private final HumanoidModel<T> humanOuterModel;

    public PonyArmorLayer(RenderLayerParent<T, M> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.innerModel = new PonyArmorModel(context.bakeLayer(PonyArmorModel.INNER_LAYER));
        this.outerModel = new PonyArmorModel(context.bakeLayer(PonyArmorModel.OUTER_LAYER));
        this.humanInnerModel = new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_INNER_ARMOR));
        this.humanOuterModel = new HumanoidModel<>(context.bakeLayer(ModelLayers.PLAYER_OUTER_ARMOR));
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T player, float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        float[] anim = {limbSwing, limbSwingAmount, partialTick, ageInTicks, netHeadYaw, headPitch};
        for (EquipmentSlot slot : SLOTS) {
            renderArmorPiece(poseStack, buffer, player, slot, packedLight, anim);
        }
    }

    private void renderArmorPiece(PoseStack poseStack, MultiBufferSource buffer, T player, EquipmentSlot slot, int packedLight, float[] anim) {
        ItemStack stack = player.getItemBySlot(slot);

        boolean inner = slot == EquipmentSlot.LEGS;
        HumanoidModel<T> base = inner ? humanInnerModel : humanOuterModel;

        if (stack.getItem() instanceof ElytraItem elytra) {
            Model model = ClientHooks.getArmorModel(player, stack, slot, base);
        }

        if (!(stack.getItem() instanceof ArmorItem armor) || armor.getEquipmentSlot() != slot) return;

        prepareBaseModel(base, slot, false);
        Model model = ClientHooks.getArmorModel(player, stack, slot, base);

        if (model == base && renderConverted(poseStack, buffer, player, stack, armor, slot, packedLight)) {
            return;
        }

        renderPosed(poseStack, buffer, player, stack, armor, slot, packedLight, model, anim);

        if (slot == EquipmentSlot.FEET) {
            prepareBaseModel(base, slot, true);
            Model frontModel = ClientHooks.getArmorModel(player, stack, slot, base);
            renderPosed(poseStack, buffer, player, stack, armor, slot, packedLight, frontModel, anim);
        }
    }

    private boolean renderConverted(PoseStack poseStack, MultiBufferSource buffer, T player, ItemStack stack, ArmorItem armor, EquipmentSlot slot, int packedLight) {
        boolean inner = slot == EquipmentSlot.LEGS;
        PonyArmorModel model = inner ? innerModel : outerModel;
        model.copyPose(getParentModel());
        model.showOnly(slot);

        IClientItemExtensions extensions = IClientItemExtensions.of(stack);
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
        if (!drewAnything) return false;

        ArmorTrim trim = stack.get(DataComponents.TRIM);
        if (trim != null) {
            TextureAtlasSprite sprite = trimSprite(armor.getMaterial(), trim, inner);
            ResourceLocation ponyTrim = PonyArmorTextures.getTrim(sprite, slot);
            if (ponyTrim != null) {
                RenderType type = PonyArmorTextures.trimRenderType(ponyTrim, trim.pattern().value().decal());
                model.render(poseStack, buffer.getBuffer(type), packedLight, OverlayTexture.NO_OVERLAY, -1);
            }
        }

        if (stack.hasFoil()) {
            model.render(poseStack, buffer.getBuffer(RenderType.armorEntityGlint()), packedLight, OverlayTexture.NO_OVERLAY, -1);
        }
        return true;
    }

    private void prepareBaseModel(HumanoidModel<T> base, EquipmentSlot slot, boolean legsOnFrontLegs) {
        getParentModel().copyPropertiesTo(base); // young / riding / attack time, like vanilla
        HumanoidArmorPoser.pose(base, getParentModel(), legsOnFrontLegs);
        base.setAllVisible(false);
        switch (slot) {
            case HEAD -> base.head.visible = base.hat.visible = true;
            case CHEST -> base.body.visible = base.rightArm.visible = base.leftArm.visible = true;
            case LEGS -> base.body.visible = base.rightLeg.visible = base.leftLeg.visible = true;
            case FEET -> base.rightLeg.visible = base.leftLeg.visible = true;
            default -> {
            }
        }
    }

    private void renderPosed(PoseStack poseStack, MultiBufferSource buffer, T player, ItemStack stack, ArmorItem armor, EquipmentSlot slot,
                             int packedLight, Model model, float[] anim) {
        if (!(model instanceof HumanoidModel<?>)) return;

        boolean inner = slot == EquipmentSlot.LEGS;
        IClientItemExtensions extensions = IClientItemExtensions.of(stack);
        extensions.setupModelAnimations(player, stack, slot, model, anim[0], anim[1], anim[2], anim[3], anim[4], anim[5]);

        poseStack.pushPose();
        getParentModel().root.translateAndRotate(poseStack);

        ArmorMaterial material = armor.getMaterial().value();
        int fallbackColor = extensions.getDefaultDyeColor(stack);
        for (int layerIdx = 0; layerIdx < material.layers().size(); layerIdx++) {
            ArmorMaterial.Layer layer = material.layers().get(layerIdx);
            int color = extensions.getArmorLayerTintColor(stack, player, layer, layerIdx, fallbackColor);
            if (color == 0) continue;
            ResourceLocation texture = ClientHooks.getArmorTexture(player, stack, layer, inner, slot);
            model.renderToBuffer(poseStack, buffer.getBuffer(RenderType.armorCutoutNoCull(texture)), packedLight, OverlayTexture.NO_OVERLAY, color);
        }

        ArmorTrim trim = stack.get(DataComponents.TRIM);
        if (trim != null) {
            TextureAtlasSprite sprite = trimSprite(armor.getMaterial(), trim, inner);
            VertexConsumer consumer = sprite.wrap(buffer.getBuffer(Sheets.armorTrimsSheet(trim.pattern().value().decal())));
            model.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY);
        }
        if (stack.hasFoil()) {
            model.renderToBuffer(poseStack, buffer.getBuffer(RenderType.armorEntityGlint()), packedLight, OverlayTexture.NO_OVERLAY);
        }
        poseStack.popPose();
    }


    private static TextureAtlasSprite trimSprite(Holder<ArmorMaterial> material, ArmorTrim trim, boolean inner) {
        return Minecraft.getInstance().getModelManager().getAtlas(Sheets.ARMOR_TRIMS_SHEET).getSprite(inner ? trim.innerTexture(material) : trim.outerTexture(material));
    }
}
