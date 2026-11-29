package net.ona.mlpfrien.ponyvisuals.models;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;

@OnlyIn(Dist.CLIENT)
public class PonyArmorModel {
    public static final ModelLayerLocation INNER_LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "pony"), "inner_armor");
    public static final ModelLayerLocation OUTER_LAYER = new ModelLayerLocation(
            ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "pony"), "outer_armor");

    public final ModelPart root;
    public final ModelPart head;
    public final ModelPart body;
    public final ModelPart arms;
    public final ModelPart rightArm;
    public final ModelPart leftArm;
    public final ModelPart legs;
    public final ModelPart rightLeg;
    public final ModelPart leftLeg;

    public PonyArmorModel(ModelPart bakedRoot) {
        this.root = bakedRoot.getChild("root");
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.arms = root.getChild("Arms");
        this.rightArm = arms.getChild("rightArm");
        this.leftArm = arms.getChild("leftArm");
        this.legs = root.getChild("Legs");
        this.rightLeg = legs.getChild("rightLeg");
        this.leftLeg = legs.getChild("leftLeg");
    }

    public static boolean wearsArmor(LivingEntity entity, EquipmentSlot slot) {
        ItemStack stack = entity.getItemBySlot(slot);
//        return head.visible;
        return stack.getItem() instanceof ArmorItem armor && armor.getEquipmentSlot() == slot;
    }

    public static LayerDefinition createInnerLayer() {
        return createLayer(new CubeDeformation(0.4f));
    }

    public static LayerDefinition createOuterLayer() {
        return createLayer(new CubeDeformation(0.5f));
    }

    private static LayerDefinition createLayer(CubeDeformation inflate) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(),
                PartPose.offset(0.0F, 24.0F, -1.0F));

        root.addOrReplaceChild("head", CubeListBuilder.create()
                        .texOffs(0, 44).addBox(-4.0F, -8.9F, -6.0F, 8.0F, 8.0F, 8.0F, inflate),
                PartPose.offset(0.0F, -17.2F, -4.0F));

        root.addOrReplaceChild("body", CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.0F, -2.5F, -8.0F, 8.0F, 7.0F, 15.0F, inflate),
                PartPose.offset(0.0F, -14.7F, 2.0F));

        PartDefinition arms = root.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, -3.0F));
        arms.addOrReplaceChild("rightArm", CubeListBuilder.create()
                        .texOffs(0, 60).addBox(-2.0F, -10.75F, -2.0F, 4.0F, 11.0F, 4.0F, inflate),
                PartPose.offset(-2.0F, 11.0F, -1.0F));
        arms.addOrReplaceChild("leftArm", CubeListBuilder.create()
                        .texOffs(16, 60).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, inflate),
                PartPose.offset(2.0F, 11.25F, -1.0F));

        PartDefinition legs = root.addOrReplaceChild("Legs", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, 7.0F));
        legs.addOrReplaceChild("rightLeg", CubeListBuilder.create()
                        .texOffs(32, 60).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, inflate),
                PartPose.offset(-2.0F, 11.25F, 0.0F));
        legs.addOrReplaceChild("leftLeg", CubeListBuilder.create()
                        .texOffs(48, 60).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, inflate),
                PartPose.offset(2.0F, 11.25F, 0.0F));

        return LayerDefinition.create(mesh, 128, 128);
    }

    public void copyPose(PonyModel<?> pony) {
        root.copyFrom(pony.root);
        head.copyFrom(pony.head);
        body.copyFrom(pony.body);
        arms.copyFrom(pony.Arms);
        rightArm.copyFrom(pony.rightArm);
        leftArm.copyFrom(pony.leftArm);
        legs.copyFrom(pony.Legs);
        rightLeg.copyFrom(pony.rightLeg);
        leftLeg.copyFrom(pony.leftLeg);
    }

    public void showOnly(EquipmentSlot slot) {
        head.visible = slot == EquipmentSlot.HEAD;
        body.visible = slot == EquipmentSlot.CHEST || slot == EquipmentSlot.LEGS;
        rightArm.visible = leftArm.visible = slot == EquipmentSlot.CHEST || slot == EquipmentSlot.FEET;
        rightLeg.visible = leftLeg.visible = slot == EquipmentSlot.LEGS || slot == EquipmentSlot.FEET;
    }

    public void render(PoseStack poseStack, VertexConsumer consumer, int packedLight, int packedOverlay, int color) {
        root.render(poseStack, consumer, packedLight, packedOverlay, color);
    }
}
