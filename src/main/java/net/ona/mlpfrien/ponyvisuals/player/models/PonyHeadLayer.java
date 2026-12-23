package net.ona.mlpfrien.ponyvisuals.player.models;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.SkullBlockRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.CustomHeadLayer;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.level.block.SkullBlock;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.util.Map;

/**
 * Pony version of vanilla's CustomHeadLayer: skulls and heads (player heads with their skin,
 * dragon head with its moving jaw, creeper/zombie/... heads), carved pumpkins and any other
 * non-armor item worn in the head slot. Real helmets are drawn by {@link PonyArmorLayer}.
 *
 * Same logic as vanilla, but positioned on the pony's head: root -> head, then the same offset as
 * the helmet fit in {@link HumanoidArmorPoser} (the human head sits on its pivot; the pony head
 * cube sits 0.9px higher and 2px further forward).
 */
@OnlyIn(Dist.CLIENT)
public class PonyHeadLayer<T extends AbstractClientPlayer, M extends PonyModel<T>> extends RenderLayer<T, M> {
    /** Pony head cube relative to the human head, in pixels. Keep in sync with HumanoidArmorPoser.HEAD. */
    private static final float HEAD_OFFSET_Y = -0.9F;
    private static final float HEAD_OFFSET_Z = -2.0F;

    private final Map<SkullBlock.Type, SkullModelBase> skullModels;

    public PonyHeadLayer(RenderLayerParent<T, M> renderer, EntityRendererProvider.Context context) {
        super(renderer);
        this.skullModels = SkullBlockRenderer.createSkullRenderers(context.getModelSet());
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T player,
                       float limbSwing, float limbSwingAmount, float partialTick, float ageInTicks,
                       float netHeadYaw, float headPitch) {
        ItemStack stack = player.getItemBySlot(EquipmentSlot.HEAD);
        if (stack.isEmpty()) return;
        Item item = stack.getItem();
        boolean isSkull = item instanceof BlockItem blockItem && blockItem.getBlock() instanceof AbstractSkullBlock;
        boolean isHelmet = item instanceof ArmorItem armor && armor.getEquipmentSlot() == EquipmentSlot.HEAD;
        if (!isSkull && isHelmet) return;

        M model = getParentModel();
        if (!model.head.visible) return;

        poseStack.pushPose();
        model.root.translateAndRotate(poseStack);
        model.head.translateAndRotate(poseStack);
        poseStack.translate(0.0F, HEAD_OFFSET_Y / 16.0F, HEAD_OFFSET_Z / 16.0F);

        if (isSkull) {
            // Vanilla's skull branch.
            poseStack.scale(1.1875F, -1.1875F, -1.1875F);
            poseStack.translate(-0.5, 0.0, -0.5);
            SkullBlock.Type type = ((AbstractSkullBlock) ((BlockItem) item).getBlock()).getType();
            SkullModelBase skullModel = skullModels.get(type);
            ResolvableProfile profile = stack.get(DataComponents.PROFILE);
            RenderType renderType = SkullBlockRenderer.getRenderType(type, profile);
            LivingEntity walker = player.getVehicle() instanceof LivingEntity vehicle ? vehicle : player;
            float walkPosition = walker.walkAnimation.position(partialTick); // makes the dragon head's jaw move
            SkullBlockRenderer.renderSkull(null, 180.0F, walkPosition, poseStack, buffer, packedLight, skullModel, renderType);
        } else {
            // Pumpkins, banners, any item: vanilla's head item placement.
            CustomHeadLayer.translateToHead(poseStack, false);
            // Drawn through ItemRenderer directly (what ItemInHandRenderer.renderItem does inside),
            // so the magic aura mixin on renderItem doesn't put an aura on head items.
            Minecraft.getInstance().getItemRenderer().renderStatic(player, stack, ItemDisplayContext.HEAD, false,
                    poseStack, buffer, player.level(), packedLight, OverlayTexture.NO_OVERLAY,
                    player.getId() + ItemDisplayContext.HEAD.ordinal());
        }
        poseStack.popPose();
    }
}
