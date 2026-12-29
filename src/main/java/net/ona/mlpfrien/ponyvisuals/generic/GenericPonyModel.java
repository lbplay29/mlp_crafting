package net.ona.mlpfrien.ponyvisuals.generic;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import net.ona.mlpfrien.data.AppearanceData;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.data.PonyData;

public class GenericPonyModel<T extends LivingEntity> extends HierarchicalModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "pony_gen"), "main");
    public final ModelPart root;
    public final ModelPart head;
    public final ModelPart Horn;
    public final ModelPart HornOverlay;
    public final ModelPart ears;
    public final ModelPart rightEar;
    public final ModelPart leftEar;
    public final ModelPart neck;
    public final ModelPart hairs;
    public final ModelPart hair_0;
    public final ModelPart hair_1;
    public final ModelPart hair_2;
    public final ModelPart hair_3;
    public final ModelPart hair_4;
    public final ModelPart hair_5;
    public final ModelPart hair_6;
    public final ModelPart hair_7;
    public final ModelPart hair_8;
    public final ModelPart hair_9;
    public final ModelPart hair_10;
    public final ModelPart hair_11;
    public final ModelPart hair_12;
    public final ModelPart hair_13;
    public final ModelPart hair_14;
    public final ModelPart hair_15;
    public final ModelPart hair_16;
    public final ModelPart hair_17;
    public final ModelPart hair_18;
    public final ModelPart hair_19;
    public final ModelPart hair_20;
    public final ModelPart hair_21;
    public final ModelPart heldItem;
    public final ModelPart snouts;
    public final ModelPart large;
    public final ModelPart hat;
    public final ModelPart body;
    public final ModelPart tail;
    public final ModelPart wings;
    public final ModelPart RWing;
    public final ModelPart lowerWingR;
    public final ModelPart LWing;
    public final ModelPart lowerWingR2;
    public final ModelPart jacket;
    public final ModelPart Arms;
    public final ModelPart rightArm;
    public final ModelPart rightSleeve;
    public final ModelPart leftArm;
    public final ModelPart leftSleeve;
    public final ModelPart Legs;
    public final ModelPart rightLeg;
    public final ModelPart rightBoot;
    public final ModelPart leftLeg;
    public final ModelPart leftBoot;
    public final ModelPart heldItemU;

    public GenericPonyModel(ModelPart root) {
        this.root = root.getChild("root");
        this.head = this.root.getChild("head");
        this.Horn = this.head.getChild("Horn");
        this.HornOverlay = this.Horn.getChild("HornOverlay");
        this.ears = this.head.getChild("ears");
        this.rightEar = this.ears.getChild("rightEar");
        this.leftEar = this.ears.getChild("leftEar");
        this.neck = this.head.getChild("neck");
        this.hairs = this.head.getChild("hairs");
        this.hair_0 = this.hairs.getChild("hair_0");
        this.hair_1 = this.hairs.getChild("hair_1");
        this.hair_2 = this.hairs.getChild("hair_2");
        this.hair_3 = this.hairs.getChild("hair_3");
        this.hair_4 = this.hairs.getChild("hair_4");
        this.hair_5 = this.hairs.getChild("hair_5");
        this.hair_6 = this.hairs.getChild("hair_6");
        this.hair_7 = this.hairs.getChild("hair_7");
        this.hair_8 = this.hairs.getChild("hair_8");
        this.hair_9 = this.hairs.getChild("hair_9");
        this.hair_10 = this.hairs.getChild("hair_10");
        this.hair_11 = this.hairs.getChild("hair_11");
        this.hair_12 = this.hairs.getChild("hair_12");
        this.hair_13 = this.hairs.getChild("hair_13");
        this.hair_14 = this.hairs.getChild("hair_14");
        this.hair_15 = this.hairs.getChild("hair_15");
        this.hair_16 = this.hairs.getChild("hair_16");
        this.hair_17 = this.hairs.getChild("hair_17");
        this.hair_18 = this.hairs.getChild("hair_18");
        this.hair_19 = this.hairs.getChild("hair_19");
        this.hair_20 = this.hairs.getChild("hair_20");
        this.hair_21 = this.hairs.getChild("hair_21");
        this.heldItem = this.head.getChild("heldItem");
        this.snouts = this.head.getChild("snouts");
        this.large = this.snouts.getChild("large");
        this.hat = this.head.getChild("hat");
        this.body = this.root.getChild("body");
        this.tail = this.body.getChild("tail");
        this.wings = this.body.getChild("wings");
        this.RWing = this.wings.getChild("RWing");
        this.lowerWingR = this.RWing.getChild("lowerWingR");
        this.LWing = this.wings.getChild("LWing");
        this.lowerWingR2 = this.LWing.getChild("lowerWingR2");
        this.jacket = this.body.getChild("jacket");
        this.Arms = this.root.getChild("Arms");
        this.rightArm = this.Arms.getChild("rightArm");
        this.rightSleeve = this.rightArm.getChild("rightSleeve");
        this.leftArm = this.Arms.getChild("leftArm");
        this.leftSleeve = this.leftArm.getChild("leftSleeve");
        this.Legs = this.root.getChild("Legs");
        this.rightLeg = this.Legs.getChild("rightLeg");
        this.rightBoot = this.rightLeg.getChild("rightBoot");
        this.leftLeg = this.Legs.getChild("leftLeg");
        this.leftBoot = this.leftLeg.getChild("leftBoot");
        this.heldItemU = this.root.getChild("heldItemU");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, -1.0F));

        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 44).addBox(-4.0F, -8.9F, -6.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -17.2F, -4.0F));

        PartDefinition Horn = head.addOrReplaceChild("Horn", CubeListBuilder.create(), PartPose.offset(0.0F, 17.5F, 7.0F));

        PartDefinition cube_r1 = Horn.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(68, 34).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(110, 2).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -26.0F, -12.25F, 0.5236F, 0.0F, 0.0F));

        PartDefinition HornOverlay = Horn.addOrReplaceChild("HornOverlay", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r2 = HornOverlay.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(64, 34).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.5F))
                .texOffs(118, 2).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.5F)), PartPose.offsetAndRotation(0.0F, -26.0F, -12.25F, 0.5236F, 0.0F, 0.0F));

        PartDefinition ears = head.addOrReplaceChild("ears", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition rightEar = ears.addOrReplaceChild("rightEar", CubeListBuilder.create(), PartPose.offset(-3.2654F, -9.3478F, -0.5F));

        PartDefinition Ear2_r1 = rightEar.addOrReplaceChild("Ear2_r1", CubeListBuilder.create().texOffs(96, 109).addBox(-1.5F, -4.0F, 0.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2346F, 0.8478F, -0.5F, 0.0F, 0.0F, -0.3927F));

        PartDefinition leftEar = ears.addOrReplaceChild("leftEar", CubeListBuilder.create(), PartPose.offset(3.2654F, -9.3478F, -0.5F));

        PartDefinition Ear1_r1 = leftEar.addOrReplaceChild("Ear1_r1", CubeListBuilder.create().texOffs(88, 109).addBox(-1.5F, -4.0F, 0.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2346F, 0.8478F, -0.5F, 0.0F, 0.0F, 0.3927F));

        PartDefinition neck = head.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Neck_r1 = neck.addOrReplaceChild("Neck_r1", CubeListBuilder.create().texOffs(80, 43).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 8.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9F, -0.75F, 0.1745F, 0.0F, 0.0F));

        PartDefinition hairs = head.addOrReplaceChild("hairs", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hair_0 = hairs.addOrReplaceChild("hair_0", CubeListBuilder.create().texOffs(46, 28).addBox(-4.0F, -27.5F, -10.5F, 8.0F, 1.0F, 5.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 17.5F, 5.0F));

        PartDefinition cube_r3 = hair_0.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(26, 109).addBox(-0.5F, -1.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-2.5F, -25.867F, -11.0714F, 0.8727F, 0.1745F, 0.0F));

        PartDefinition cube_r4 = hair_0.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(94, 2).addBox(-2.0F, -0.4F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(4.5F, -19.25F, -5.05F, -2.7303F, 0.5672F, -1.1911F));

        PartDefinition cube_r5 = hair_0.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(94, 2).addBox(-2.0F, -0.4F, -2.5F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.05F)), PartPose.offsetAndRotation(4.75F, -21.25F, -4.05F, -2.3445F, 0.9131F, -0.9446F));

        PartDefinition cube_r6 = hair_0.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(16, 85).addBox(-2.0F, -0.4F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.75F, -24.0F, -2.55F, -1.5708F, 0.0F, -0.0873F));

        PartDefinition cube_r7 = hair_0.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(34, 93).addBox(-2.0F, -0.4F, -1.5F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, -21.25F, -2.3F, -1.3963F, 0.0F, -0.2618F));

        PartDefinition cube_r8 = hair_0.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(16, 85).addBox(-2.0F, -0.4F, -2.5F, 5.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.25F, -24.0F, -1.55F, -1.5708F, 0.0F, -0.0873F));

        PartDefinition cube_r9 = hair_0.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(104, 14).addBox(-1.0F, -0.4F, -0.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.25F, -18.25F, -3.3F, -0.1427F, 1.2311F, 1.4423F));

        PartDefinition cube_r10 = hair_0.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(104, 14).addBox(-1.0F, -0.4F, -0.5F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.25F, -19.25F, -1.8F, -1.4777F, 0.2947F, -0.4921F));

        PartDefinition cube_r11 = hair_0.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(34, 93).addBox(-2.0F, -0.4F, -1.5F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.25F, -21.25F, -1.8F, -1.3963F, 0.0F, -0.2618F));

        PartDefinition cube_r12 = hair_0.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(80, 55).addBox(-2.0F, -1.0F, -7.0F, 6.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.75F, -26.0F, 0.25F, 0.0F, 0.0F, -0.0436F));

        PartDefinition cube_r13 = hair_0.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(100, 85).mirror().addBox(-1.0F, -1.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, -26.0F, -7.75F, 0.0547F, 0.3349F, -0.5432F));

        PartDefinition cube_r14 = hair_0.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(68, 117).addBox(-2.5F, -1.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(4.75F, -25.117F, -9.5714F, 1.2654F, -0.6981F, 0.0F));

        PartDefinition cube_r15 = hair_0.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(66, 113).addBox(-0.5F, -1.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-4.7821F, -25.117F, -9.607F, 1.2217F, 0.6981F, 0.0F));

        PartDefinition cube_r16 = hair_0.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(100, 85).addBox(-1.0F, -1.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -26.0F, -8.0F, 0.0547F, -0.3349F, 0.5432F));

        PartDefinition cube_r17 = hair_0.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(66, 113).addBox(-2.5F, -1.0F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(2.5F, -25.617F, -11.0714F, 0.8727F, -0.1745F, 0.0F));

        PartDefinition hair_1 = hairs.addOrReplaceChild("hair_1", CubeListBuilder.create(), PartPose.offset(0.0F, 1.0F, 0.0F));

        PartDefinition cube_r18 = hair_1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(46, 103).addBox(-2.8942F, -1.2803F, -0.2978F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8F, 1.5F, 0.75F, -2.5683F, 0.0778F, 0.2575F));

        PartDefinition cube_r19 = hair_1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(56, 75).addBox(-0.8942F, -1.2803F, -1.2978F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.3F, 1.5F, 1.0F, -2.5683F, 0.0778F, 0.2575F));

        PartDefinition cube_r20 = hair_1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(106, 104).addBox(-1.8942F, -1.2803F, -1.2978F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.25F, -0.25F, 2.5F, -1.9735F, 0.2961F, 0.4048F));

        PartDefinition cube_r21 = hair_1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(100, 91).addBox(-1.0F, -3.0F, -2.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.75F, -2.75F, 2.0F, -1.8021F, 0.2879F, 0.6009F));

        PartDefinition cube_r22 = hair_1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(100, 91).addBox(-1.0F, -4.0F, -2.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.75F, -5.5F, 1.5F, -1.6883F, 0.0627F, 0.3222F));

        PartDefinition cube_r23 = hair_1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(100, 91).addBox(-1.0F, -3.0F, -2.0F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.0F, 2.0F, -1.3645F, 0.1205F, 0.1008F));

        PartDefinition cube_r24 = hair_1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(38, 109).addBox(0.0F, -1.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.75F, -10.0F, 0.6F, -0.2182F, 0.0F, -1.4399F));

        PartDefinition cube_r25 = hair_1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(68, 88).addBox(-2.0F, -1.0F, 0.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -11.75F, -0.35F, 0.0F, 0.0F, -1.0472F));

        PartDefinition cube_r26 = hair_1.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(68, 88).addBox(-2.0F, -1.0F, 0.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -12.0F, -0.25F, 0.0F, 0.0F, -1.0472F));

        PartDefinition cube_r27 = hair_1.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(96, 50).addBox(-2.0F, -1.0F, -1.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -12.0F, -3.25F, 0.2618F, 0.0F, -1.0472F));

        PartDefinition cube_r28 = hair_1.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(94, 8).addBox(-0.8308F, -1.2113F, -1.0437F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.25F, -9.25F, -0.6F, 0.2463F, 0.2489F, 1.9965F));

        PartDefinition cube_r29 = hair_1.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(94, 8).addBox(-0.8308F, -1.2113F, -1.0437F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.25F, -8.75F, -0.25F, 0.2463F, 0.2489F, 1.9965F));

        PartDefinition cube_r30 = hair_1.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(94, 8).addBox(-0.8308F, -1.2113F, -1.0437F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -10.25F, -0.1F, 0.0241F, 0.3475F, 1.2716F));

        PartDefinition cube_r31 = hair_1.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(94, 8).addBox(-0.8308F, -1.2113F, -1.0437F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, -10.25F, 0.25F, 0.0241F, 0.3475F, 1.2716F));

        PartDefinition cube_r32 = hair_1.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(94, 8).addBox(-0.8308F, -1.2113F, -1.0437F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -11.75F, 0.4F, 0.023F, 0.173F, 1.2674F));

        PartDefinition cube_r33 = hair_1.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(94, 8).addBox(-0.8308F, -1.2113F, -1.0437F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -12.0F, 0.75F, 0.023F, 0.173F, 1.2674F));

        PartDefinition cube_r34 = hair_1.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(94, 8).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -12.0F, -1.35F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r35 = hair_1.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(94, 8).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -13.0F, -1.25F, 0.0F, 0.0F, 0.1745F));

        PartDefinition cube_r36 = hair_1.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(94, 8).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -12.0F, -1.35F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r37 = hair_1.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(94, 8).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -13.0F, -1.25F, 0.0F, 0.0F, -0.2618F));

        PartDefinition cube_r38 = hair_1.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(88, 19).addBox(-1.9364F, -1.3171F, -1.6933F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0F, -5.5F, -3.0F, 0.0F, -0.1721F, 1.4411F));

        PartDefinition cube_r39 = hair_1.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(104, 33).addBox(1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.75F, -7.5F, -4.0F, 0.0119F, -0.175F, 1.1753F));

        PartDefinition cube_r40 = hair_1.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(16, 96).addBox(-1.0F, -1.0F, -1.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, -9.5F, -4.0F, -0.1217F, -0.1266F, 2.0131F));

        PartDefinition cube_r41 = hair_1.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(104, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.25F, -11.0F, -4.0F, -0.0266F, -0.1734F, 1.3968F));

        PartDefinition cube_r42 = hair_1.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(104, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.5F, -12.0F, -4.0F, 0.2194F, -0.2143F, 0.4999F));

        PartDefinition cube_r43 = hair_1.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(104, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -12.0F, -3.5F, 0.3054F, 0.0F, -0.2618F));

        PartDefinition cube_r44 = hair_1.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(104, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -10.1F, -3.6F, 0.2182F, 0.0F, -1.5708F));

        PartDefinition cube_r45 = hair_1.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(38, 109).addBox(0.0F, -1.0F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.15F, -10.1F, 0.8F, -0.2182F, 0.0F, -1.4399F));

        PartDefinition cube_r46 = hair_1.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(104, 33).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -10.0F, -3.4F, 0.2182F, 0.0F, -1.5708F));

        PartDefinition hair_2 = hairs.addOrReplaceChild("hair_2", CubeListBuilder.create().texOffs(0, 90).addBox(-2.0F, -12.0F, -6.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(110, 41).addBox(-1.0F, -14.0F, -7.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(110, 41).addBox(-2.0F, -15.0F, -9.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(110, 41).addBox(-2.0F, -13.0F, -11.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 41).addBox(-1.0F, -10.0F, -10.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 90).addBox(-1.5F, -14.0F, -5.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(0, 90).addBox(-2.25F, -12.0F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(46, 34).addBox(-2.75F, -15.0F, 1.0F, 6.0F, 4.0F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(46, 0).addBox(-1.0F, -11.0F, -0.5F, 8.0F, 7.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(46, 13).addBox(-2.1F, -8.0F, -0.5F, 6.0F, 8.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(88, 11).addBox(3.75F, -8.0F, -4.5F, 4.0F, 4.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(80, 61).addBox(4.0F, -6.0F, -1.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(14, 101).addBox(4.0F, -4.0F, -4.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(110, 51).addBox(4.0F, -2.0F, -4.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(110, 51).addBox(4.0F, 0.0F, -5.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hair_3 = hairs.addOrReplaceChild("hair_3", CubeListBuilder.create().texOffs(58, 104).addBox(-2.0F, -27.5F, -8.75F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.004F))
                .texOffs(102, 55).addBox(-1.0F, -27.5F, -8.75F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(104, 38).addBox(-1.0F, -27.5F, -4.75F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 17.5F, 5.0F));

        PartDefinition cube_r47 = hair_3.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(104, 110).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.5F)), PartPose.offsetAndRotation(5.0F, -16.0F, -7.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r48 = hair_3.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(70, 104).addBox(1.0F, -2.0F, -1.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -16.0F, -4.75F, 0.0F, 1.5708F, 1.5708F));

        PartDefinition cube_r49 = hair_3.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(80, 84).addBox(0.0F, -2.0F, -1.0F, 5.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -21.0F, -1.75F, 0.0F, 1.5708F, 1.5708F));

        PartDefinition cube_r50 = hair_3.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(80, 77).addBox(0.0F, -1.0F, -3.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(4.0F, -23.5F, -1.75F, 0.0F, 1.5708F, 1.5708F));

        PartDefinition cube_r51 = hair_3.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(78, 109).addBox(0.0F, -2.0F, 3.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -22.0F, -2.75F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r52 = hair_3.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(0, 103).addBox(-1.0F, -2.0F, 1.0F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -23.0F, -3.25F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r53 = hair_3.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(80, 70).addBox(-1.0F, -1.0F, 0.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -27.0F, -2.75F, -1.5708F, 0.0F, 0.0F));

        PartDefinition cube_r54 = hair_3.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(0, 108).addBox(-1.0F, -1.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.75F, -26.25F, -8.5F, 0.1931F, 0.3323F, -0.1582F));

        PartDefinition cube_r55 = hair_3.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(104, 18).addBox(-0.6558F, -0.694F, -1.9235F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -26.25F, -10.0F, 0.2848F, 0.2299F, -0.2892F));

        PartDefinition cube_r56 = hair_3.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(68, 109).addBox(-0.5F, -1.5195F, -2.1749F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -24.75F, -11.25F, 0.5909F, 0.1307F, -0.2965F));

        PartDefinition cube_r57 = hair_3.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(20, 111).addBox(0.0F, -1.0F, 1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(108, 98).addBox(-3.0F, -1.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -24.0F, -14.0F, 0.6981F, 0.0F, 0.0F));

        PartDefinition cube_r58 = hair_3.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(108, 98).addBox(-1.0F, -1.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0F, -23.4F, -13.5F, 0.6981F, 0.0F, 0.0F));

        PartDefinition cube_r59 = hair_3.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(16, 91).addBox(0.0F, -1.0F, -1.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -25.1F, -10.85F, 0.2182F, 0.0F, 0.0F));

        PartDefinition cube_r60 = hair_3.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(16, 91).addBox(0.0F, -1.0F, -1.0F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -26.0F, -11.0F, 0.2182F, 0.0F, 0.0F));

        PartDefinition hair_4 = hairs.addOrReplaceChild("hair_4", CubeListBuilder.create(), PartPose.offset(0.0F, 17.5F, 5.0F));

        PartDefinition cube_r61 = hair_4.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(0, 112).addBox(-0.3305F, -0.1372F, -1.2095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.25F, -20.25F, -11.0F, 0.2077F, -0.0279F, -1.5646F));

        PartDefinition cube_r62 = hair_4.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(40, 104).addBox(-0.852F, -1.5103F, -0.9052F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, -20.0F, -11.5F, 0.2077F, -0.0279F, -2.7864F));

        PartDefinition cube_r63 = hair_4.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(40, 104).addBox(-0.852F, -1.5103F, -0.9052F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-8.75F, -18.0F, -12.0F, 0.0607F, 0.1336F, 2.3982F));

        PartDefinition cube_r64 = hair_4.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(40, 104).addBox(-0.852F, -1.5103F, -0.9052F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -17.0F, -11.0F, 0.0304F, 0.0784F, 1.3002F));

        PartDefinition cube_r65 = hair_4.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(40, 104).addBox(-0.852F, -1.5103F, -0.9052F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -17.0F, -13.0F, 0.0307F, 0.1656F, 1.3029F));

        PartDefinition cube_r66 = hair_4.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(110, 46).addBox(-0.852F, -1.5103F, -0.9052F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.5F, -18.0F, -12.75F, -0.1722F, -0.2125F, 0.4313F));

        PartDefinition cube_r67 = hair_4.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(112, 91).addBox(-0.852F, -1.5103F, -0.9052F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.25F, -21.0F, -12.5F, -0.1722F, -0.2125F, 0.1259F));

        PartDefinition cube_r68 = hair_4.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(52, 95).addBox(-0.852F, -1.5103F, -0.9052F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.25F, -23.75F, -12.25F, -0.1722F, -0.2125F, -0.1359F));

        PartDefinition cube_r69 = hair_4.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(52, 95).addBox(-0.852F, -1.5103F, -0.9052F, 2.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.75F, -26.5F, -11.5F, -0.2015F, 0.0037F, -0.1328F));

        PartDefinition cube_r70 = hair_4.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(46, 98).addBox(0.6185F, 0.0558F, -2.6252F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.25F, -17.25F, -8.25F, 0.2115F, 0.0156F, -3.0382F));

        PartDefinition cube_r71 = hair_4.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(104, 8).addBox(-1.3815F, -0.9442F, -2.6252F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.25F, -20.0F, -7.25F, 0.2115F, 0.0156F, -3.0382F));

        PartDefinition cube_r72 = hair_4.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(96, 43).addBox(-1.3815F, -0.9442F, -2.6252F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.25F, -22.0F, -6.0F, 0.2057F, 0.0518F, 3.0741F));

        PartDefinition cube_r73 = hair_4.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(36, 85).addBox(-1.3815F, -0.9442F, -2.6252F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.25F, -24.75F, -5.0F, 0.2057F, 0.0518F, 3.0741F));

        PartDefinition cube_r74 = hair_4.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(36, 85).addBox(-1.3815F, -0.9442F, -2.6252F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -27.25F, -4.75F, 0.0603F, 0.0042F, -2.2498F));

        PartDefinition cube_r75 = hair_4.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(36, 85).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.5F, -30.0F, -10.5F, 0.2785F, 0.0042F, -2.2498F));

        PartDefinition cube_r76 = hair_4.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(96, 43).addBox(-1.3746F, -1.5185F, -2.0194F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -28.5F, -5.0F, -0.1191F, -0.017F, -1.1247F));

        PartDefinition cube_r77 = hair_4.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(96, 43).addBox(-2.0F, -3.0F, -1.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.25F, -28.5F, -10.0F, 0.1186F, -0.1284F, -1.1421F));

        PartDefinition cube_r78 = hair_4.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -1.0F, -2.5F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.25F, -17.25F, -3.25F, 0.6788F, -0.3152F, -0.1526F));

        PartDefinition cube_r79 = hair_4.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.25F, -22.0F, -1.0F, -1.9199F, -0.5672F, -0.48F));

        PartDefinition cube_r80 = hair_4.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -22.0F, -2.0F, -1.9151F, -1.1989F, -0.2871F));

        PartDefinition cube_r81 = hair_4.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(100, 79).addBox(0.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -23.75F, -1.75F, -1.4465F, -0.51F, -0.2506F));

        PartDefinition cube_r82 = hair_4.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -0.672F, -2.7881F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, -18.0F, -5.25F, 0.3019F, -1.0444F, 1.4506F));

        PartDefinition cube_r83 = hair_4.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(68, 91).addBox(-1.0F, -0.672F, -3.7881F, 2.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.75F, -21.75F, -0.45F, -1.2911F, -0.0815F, 2.2388F));

        PartDefinition cube_r84 = hair_4.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -0.672F, -2.7881F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.75F, -23.75F, -1.0F, -1.4962F, -0.6039F, 2.2014F));

        PartDefinition cube_r85 = hair_4.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(82, 104).addBox(-1.0F, -0.672F, -2.7881F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4F, -19.75F, -3.0F, -0.7108F, -0.6039F, 2.2014F));

        PartDefinition cube_r86 = hair_4.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(82, 104).addBox(-1.0F, -0.672F, -2.7881F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.75F, -21.75F, -1.0F, -0.9726F, -0.6039F, 2.2014F));

        PartDefinition cube_r87 = hair_4.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(68, 38).addBox(-1.0F, -1.672F, 0.2119F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, -17.5F, -5.0F, 2.0943F, -0.0833F, -2.4717F));

        PartDefinition cube_r88 = hair_4.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(40, 104).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.579F, -15.6375F, -6.2946F, -2.6476F, 0.1988F, -2.9663F));

        PartDefinition cube_r89 = hair_4.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(40, 104).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4678F, -14.6344F, -7.1936F, -2.7461F, -0.3617F, -1.9118F));

        PartDefinition cube_r90 = hair_4.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(40, 104).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.0097F, -14.9014F, -7.364F, 2.9489F, -0.4963F, -0.6551F));

        PartDefinition cube_r91 = hair_4.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(12, 111).addBox(-1.0F, -1.672F, 0.2119F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.25F, -14.75F, -6.5F, 1.094F, -0.2396F, 0.0962F));

        PartDefinition cube_r92 = hair_4.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -0.672F, -2.7881F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.5F, -18.65F, -6.5F, 1.094F, -0.2396F, 0.0962F));

        PartDefinition cube_r93 = hair_4.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -0.672F, -2.7881F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.25F, -21.75F, -4.75F, 0.8593F, -0.7815F, -0.0252F));

        PartDefinition cube_r94 = hair_4.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -0.672F, -2.7881F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.25F, -21.75F, -3.0F, -0.3963F, -1.0444F, 1.4506F));

        PartDefinition cube_r95 = hair_4.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(100, 79).addBox(-1.0F, -1.0F, -5.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -26.0F, -2.0F, 0.0F, -1.5708F, 0.6109F));

        PartDefinition cube_r96 = hair_4.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(82, 104).addBox(-1.0F, -1.0F, 1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -27.0F, -2.0F, 0.0F, -1.5708F, -1.5708F));

        PartDefinition cube_r97 = hair_4.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(74, 0).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -26.0F, -9.75F, 0.0F, 0.0F, -0.5236F));

        PartDefinition hair_5 = hairs.addOrReplaceChild("hair_5", CubeListBuilder.create(), PartPose.offset(0.0F, 17.5F, 5.0F));

        PartDefinition cube_r98 = hair_5.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(18, 120).addBox(2.0F, -7.0F, -1.0F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.45F, -25.0F, -7.25F, 1.5708F, -1.2217F, 1.5708F));

        PartDefinition cube_r99 = hair_5.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(11, 117).addBox(-4.0F, -8.0F, -1.0F, 1.0F, 8.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(2, 114).addBox(-12.975F, -10.0F, -1.0F, 1.0F, 10.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(26, 114).addBox(-12.0F, -9.0F, -1.0F, 8.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5F, -27.0F, -3.25F, -3.0107F, 0.0F, 0.0F));

        PartDefinition cube_r100 = hair_5.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(44, 116).addBox(-5.0F, -6.0F, -1.0F, 10.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -27.0F, -8.25F, -1.6581F, 0.0F, 0.0436F));

        PartDefinition cube_r101 = hair_5.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(50, 124).addBox(-5.0F, -2.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -27.0F, -10.25F, -1.5708F, 0.0F, 0.0436F));

        PartDefinition cube_r102 = hair_5.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(74, 124).addBox(-5.0F, -2.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -25.75F, -11.25F, -0.7418F, 0.0F, 0.0436F));

        PartDefinition cube_r103 = hair_5.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(26, 124).addBox(-5.0F, -2.0F, -1.0F, 10.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -24.25F, -11.25F, 0.0F, 0.0F, 0.0436F));

        PartDefinition hair_6 = hairs.addOrReplaceChild("hair_6", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hair_7 = hairs.addOrReplaceChild("hair_7", CubeListBuilder.create().texOffs(30, 120).addBox(0.0F, -17.0F, -6.0F, 0.0F, 8.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(0, 128).addBox(-4.0F, -9.0F, -5.0F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.01F))
                .texOffs(30, 130).addBox(0.0F, -17.0F, 2.0F, 0.0F, 15.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hair_8 = hairs.addOrReplaceChild("hair_8", CubeListBuilder.create().texOffs(6, 144).addBox(-4.0F, -9.0F, -6.0F, 8.0F, 5.0F, 8.0F, new CubeDeformation(0.01F))
                .texOffs(46, 128).addBox(-4.0F, -9.0F, -6.0F, 8.0F, 6.0F, 2.0F, new CubeDeformation(0.25F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r104 = hair_8.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(66, 128).mirror().addBox(-2.5F, -5.0F, 0.0F, 5.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, -9.0F, 2.0F, -2.3562F, -0.7854F, 1.5708F));

        PartDefinition cube_r105 = hair_8.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(66, 134).mirror().addBox(-2.5F, -5.0F, 0.0F, 5.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.0F, -9.0F, 2.0F, -0.6155F, -0.5236F, -0.6155F));

        PartDefinition cube_r106 = hair_8.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(66, 128).addBox(-2.5F, -5.0F, 0.0F, 5.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -9.0F, 2.0F, -2.3562F, 0.7854F, -1.5708F));

        PartDefinition cube_r107 = hair_8.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(66, 134).addBox(-2.5F, -5.0F, 0.0F, 5.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.0F, -9.0F, 2.0F, -0.6155F, 0.5236F, 0.6155F));

        PartDefinition hair_9 = hairs.addOrReplaceChild("hair_9", CubeListBuilder.create().texOffs(42, 141).addBox(2.0F, -12.9F, -6.0F, 0.0F, 4.0F, 8.0F, new CubeDeformation(0.0F))
                .texOffs(58, 147).addBox(2.0F, -12.9F, 2.0F, 0.0F, 9.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(58, 147).mirror().addBox(-2.0F, -12.9F, 2.0F, 0.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(42, 141).mirror().addBox(-2.0F, -12.9F, -6.0F, 0.0F, 4.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(43, 136).addBox(-4.0F, -9.0F, -5.0F, 8.0F, 6.0F, 7.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition hair_10 = hairs.addOrReplaceChild("hair_10", CubeListBuilder.create().texOffs(76, 128).addBox(-8.0F, -13.0F, -2.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(76, 140).addBox(-8.0F, -13.0F, -2.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.25F))
                .texOffs(76, 140).mirror().addBox(2.0F, -13.0F, -2.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.25F)).mirror(false)
                .texOffs(76, 128).mirror().addBox(2.0F, -13.0F, -2.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(72, 152).addBox(-4.0F, -9.0F, -6.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r108 = hair_10.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(70, 128).addBox(-15.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, -0.7854F, 0.0F, 0.0F));

        PartDefinition cube_r109 = hair_10.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(70, 128).addBox(-15.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, -2.3562F, 0.0F, 0.0F));

        PartDefinition cube_r110 = hair_10.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, -2.3562F, 0.0F, -1.5708F));

        PartDefinition cube_r111 = hair_10.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(88, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, -0.7854F, 0.0F, -3.1416F));

        PartDefinition cube_r112 = hair_10.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(88, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, -2.3562F, 0.0F, -3.1416F));

        PartDefinition cube_r113 = hair_10.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, -0.7854F, 0.0F, -1.5708F));

        PartDefinition cube_r114 = hair_10.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, 0.0F, 1.5708F, -0.7854F));

        PartDefinition cube_r115 = hair_10.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, 0.0F, 1.5708F, 0.7854F));

        PartDefinition cube_r116 = hair_10.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, 0.7854F, 0.0F, 1.5708F));

        PartDefinition cube_r117 = hair_10.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, 2.3562F, 0.0F, 1.5708F));

        PartDefinition cube_r118 = hair_10.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, 0.0F, -1.5708F, -2.3562F));

        PartDefinition cube_r119 = hair_10.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(70, 128).mirror().addBox(3.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(5.0F, -10.0F, 1.0F, 0.0F, -1.5708F, 2.3562F));

        PartDefinition cube_r120 = hair_10.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(70, 128).addBox(-5.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, 0.0F, 1.5708F, -2.3562F));

        PartDefinition cube_r121 = hair_10.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(70, 128).addBox(-5.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, 0.0F, 1.5708F, 2.3562F));

        PartDefinition cube_r122 = hair_10.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(70, 128).addBox(-5.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, 2.3562F, 0.0F, -1.5708F));

        PartDefinition cube_r123 = hair_10.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(70, 128).addBox(-5.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, 0.7854F, 0.0F, -1.5708F));

        PartDefinition cube_r124 = hair_10.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(70, 128).addBox(-5.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, 0.0F, -1.5708F, -0.7854F));

        PartDefinition cube_r125 = hair_10.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(70, 128).addBox(-5.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, 0.0F, -1.5708F, 0.7854F));

        PartDefinition cube_r126 = hair_10.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(70, 128).addBox(-5.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, -0.7854F, 0.0F, 1.5708F));

        PartDefinition cube_r127 = hair_10.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(88, 128).addBox(-4.0F, 0.0F, -3.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, -2.3562F, 0.0F, 3.1416F));

        PartDefinition cube_r128 = hair_10.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(88, 128).addBox(-4.0F, 0.0F, -3.0F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, -0.7854F, 0.0F, 3.1416F));

        PartDefinition cube_r129 = hair_10.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(70, 128).addBox(-5.0F, 0.0F, -3.0F, 2.0F, 0.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.0F, -10.0F, 1.0F, -2.3562F, 0.0F, 1.5708F));

        PartDefinition hair_11 = hairs.addOrReplaceChild("hair_11", CubeListBuilder.create().texOffs(7, 161).addBox(-1.0F, -10.0F, 1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(3, 157).addBox(-2.0F, -9.0F, 3.0F, 4.0F, 0.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(15, 153).addBox(0.0F, -12.0F, 3.0F, 0.0F, 8.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(37, 158).addBox(-4.0F, -9.0F, -6.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r130 = hair_11.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(23, 146).addBox(0.0F, -2.0F, -11.0F, 0.0F, 7.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -10.0F, 1.9F, 0.0F, 0.3927F, 0.0F));

        PartDefinition cube_r131 = hair_11.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(23, 159).addBox(0.0F, -3.0F, -4.0F, 0.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0F, -8.0F, -1.1F, 0.0F, -0.7854F, 0.0F));

        PartDefinition hair_12 = hairs.addOrReplaceChild("hair_12", CubeListBuilder.create().texOffs(100, 131).addBox(-6.0F, -10.9F, -6.3F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(100, 131).mirror().addBox(2.0F, -10.9F, -6.3F, 4.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(96, 160).addBox(-4.0F, -8.9F, -6.0F, 8.0F, 3.0F, 8.0F, new CubeDeformation(0.1F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r132 = hair_12.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(100, 139).mirror().addBox(-2.75F, -6.5F, 0.0F, 7.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.5F, -5.4F, 2.65F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r133 = hair_12.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(100, 152).mirror().addBox(-3.75F, -6.5F, 0.0F, 7.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.5F, -5.4F, 2.65F, 0.0F, -2.3562F, 0.0F));

        PartDefinition cube_r134 = hair_12.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(100, 152).addBox(-3.25F, -6.5F, 0.0F, 7.0F, 8.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -5.4F, 2.65F, 0.0F, 2.3562F, 0.0F));

        PartDefinition cube_r135 = hair_12.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(100, 139).addBox(-4.25F, -6.5F, 0.0F, 7.0F, 13.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.5F, -5.4F, 2.65F, 0.0F, 0.7854F, 0.0F));

        PartDefinition hair_13 = hairs.addOrReplaceChild("hair_13", CubeListBuilder.create().texOffs(61, 164).addBox(-4.0F, -9.0F, -6.0F, 8.0F, 5.0F, 8.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r136 = hair_13.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-3.9171F, -4.4159F, -2.4171F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -11.0F, 1.7F, -0.437F, 0.582F, -0.6728F));

        PartDefinition cube_r137 = hair_13.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-3.9171F, -4.4159F, 2.4171F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -11.0F, 1.7F, -0.5715F, -0.8585F, 0.0315F));

        PartDefinition cube_r138 = hair_13.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(0, 141).addBox(0.9171F, -4.4159F, 2.4171F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.0F, 1.7F, -0.5715F, 0.8585F, -0.0315F));

        PartDefinition cube_r139 = hair_13.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(0, 141).addBox(0.9171F, -4.4159F, -2.4171F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.0F, 1.7F, -0.437F, -0.582F, 0.6728F));

        PartDefinition cube_r140 = hair_13.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-3.9171F, -4.4159F, -2.4171F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -11.0F, -5.7F, 0.5715F, 0.8585F, 0.0315F));

        PartDefinition cube_r141 = hair_13.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-3.9171F, -4.4159F, 2.4171F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -11.0F, -5.7F, 0.437F, -0.582F, -0.6728F));

        PartDefinition cube_r142 = hair_13.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(0, 141).addBox(0.9171F, -4.4159F, 2.4171F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.0F, -5.7F, 0.437F, 0.582F, 0.6728F));

        PartDefinition cube_r143 = hair_13.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(0, 141).addBox(0.9171F, -4.4159F, -2.4171F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -11.0F, -5.7F, 0.5715F, -0.8585F, -0.0315F));

        PartDefinition cube_r144 = hair_13.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(6.0F, -7.0F, -2.0F, 0.0F, -0.7854F, 1.5708F));

        PartDefinition cube_r145 = hair_13.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(6.0F, -7.0F, -2.0F, 0.0F, 0.7854F, 1.5708F));

        PartDefinition cube_r146 = hair_13.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(0, 141).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -7.0F, -2.0F, 0.0F, -0.7854F, -1.5708F));

        PartDefinition cube_r147 = hair_13.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(0, 141).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.0F, -7.0F, -2.0F, 0.0F, 0.7854F, -1.5708F));

        PartDefinition cube_r148 = hair_13.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, -5.0F, 3.0F, -1.5467F, 0.5476F, 0.8713F));

        PartDefinition cube_r149 = hair_13.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.0F, -5.0F, 3.0F, -2.1185F, 0.0206F, -0.7121F));

        PartDefinition cube_r150 = hair_13.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(0, 141).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -5.0F, 3.0F, -2.1185F, -0.0206F, 0.7121F));

        PartDefinition cube_r151 = hair_13.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(0, 141).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -5.0F, 3.0F, -1.5467F, -0.5476F, -0.8713F));

        PartDefinition cube_r152 = hair_13.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(0, 141).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 4.0F, -1.5708F, 0.0F, -0.7854F));

        PartDefinition cube_r153 = hair_13.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(0, 141).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.0F, 4.0F, -1.5708F, 0.0F, 0.7854F));

        PartDefinition cube_r154 = hair_13.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(0, 141).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0F, -2.0F, 0.0F, -0.7854F, 0.0F));

        PartDefinition cube_r155 = hair_13.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(0, 141).addBox(-1.5F, -3.0F, 0.0F, 3.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.0F, -2.0F, 0.0F, 0.7854F, 0.0F));

        PartDefinition hair_14 = hairs.addOrReplaceChild("hair_14", CubeListBuilder.create().texOffs(16, 166).addBox(3.5F, -10.0F, -4.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 176).addBox(-5.4F, -10.0F, -3.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 195).addBox(-0.9F, -11.0F, 1.0F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 163).addBox(2.5F, -10.0F, 0.5F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(8, 175).addBox(-4.5F, -10.0F, 0.5F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(16, 170).addBox(-4.0F, -9.0F, -6.0F, 8.0F, 6.0F, 8.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r156 = hair_14.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(8, 165).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -6.0F, -6.0F, 0.0F, 0.0F, 0.0873F));

        PartDefinition cube_r157 = hair_14.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(8, 186).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.5F, -8.9F, -6.0F, -1.1781F, 0.0F, 0.0F));

        PartDefinition cube_r158 = hair_14.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(32, 186).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -9.1057F, -2.8619F, -1.8326F, 0.0F, 0.0F));

        PartDefinition cube_r159 = hair_14.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(0, 189).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5F, -7.5F, -6.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition hair_15 = hairs.addOrReplaceChild("hair_15", CubeListBuilder.create().texOffs(40, 174).addBox(-5.0F, -10.0F, -3.1F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(53, 170).addBox(-9.0F, -12.1F, -2.1F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(8, 184).addBox(-4.0F, -8.9F, -6.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.01F))
                .texOffs(46, 170).addBox(4.0F, -9.9F, -6.0F, 2.0F, 6.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(46, 170).mirror().addBox(-6.0F, -9.9F, -6.0F, 2.0F, 6.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r160 = hair_15.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(53, 179).addBox(-2.0F, -3.5F, 0.0F, 4.0F, 9.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.0F, -8.6F, -2.1F, 0.0F, 1.5708F, 0.0F));

        PartDefinition hair_16 = hairs.addOrReplaceChild("hair_16", CubeListBuilder.create().texOffs(0, 200).addBox(-4.0F, -8.9F, -6.0F, 8.0F, 5.0F, 8.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r161 = hair_16.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(0, 222).addBox(-1.5F, -1.5F, -2.5F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.0F, -8.0715F, -3.0921F, -0.5323F, 0.0F, 0.0F));

        PartDefinition cube_r162 = hair_16.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(0, 213).addBox(-1.5F, -1.5F, -2.5F, 3.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.1715F, -6.0921F, -1.0647F, 0.0F, 0.0F));

        PartDefinition hair_17 = hairs.addOrReplaceChild("hair_17", CubeListBuilder.create().texOffs(53, 180).addBox(-4.0F, -8.9F, -6.0F, 8.0F, 4.0F, 8.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r163 = hair_17.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(77, 181).addBox(-4.0F, -1.5F, -1.5F, 8.0F, 3.0F, 4.0F, new CubeDeformation(0.15F)), PartPose.offsetAndRotation(0.0F, -7.9F, -4.7F, -0.1745F, 0.0F, 0.0F));

        PartDefinition cube_r164 = hair_17.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(33, 189).addBox(-2.2F, 0.0F, -3.7F, 4.0F, 9.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5F, -7.9F, -1.0F, 0.0F, 0.0F, -0.0873F));

        PartDefinition hair_18 = hairs.addOrReplaceChild("hair_18", CubeListBuilder.create().texOffs(48, 198).addBox(-2.0F, -11.0F, -3.0F, 4.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r165 = hair_18.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(75, 192).addBox(-4.0F, 2.0F, -1.0F, 3.0F, 5.0F, 4.0F, new CubeDeformation(0.01F))
                .texOffs(63, 195).addBox(-2.0F, -2.0F, 2.0F, 4.0F, 8.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-0.4495F, -5.5858F, 0.0F, 0.0F, 0.0F, 0.2618F));

        PartDefinition cube_r166 = hair_18.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(34, 205).mirror().addBox(2.5F, 2.5F, -2.0F, 2.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(18, 213).mirror().addBox(-2.5F, 1.5F, -2.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(36, 213).mirror().addBox(-2.5F, -1.5F, -2.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.5F, -10.5F, -3.0F, 0.0F, 0.1745F, -0.2618F));

        PartDefinition hair_19 = hairs.addOrReplaceChild("hair_19", CubeListBuilder.create().texOffs(94, 181).addBox(-4.0F, -8.9F, -5.0F, 8.0F, 4.0F, 7.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r167 = hair_19.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(93, 192).addBox(-4.1F, -1.9F, 0.7F, 10.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, 0.0F, 0.0F, 0.7854F, 0.0F));

        PartDefinition cube_r168 = hair_19.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(96, 187).addBox(-0.1F, -3.9F, -1.5F, 0.0F, 18.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, -11.0F, -1.1F, -0.1582F, 0.4084F, -0.3819F));

        PartDefinition cube_r169 = hair_19.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(93, 153).addBox(-0.1F, -3.9F, -10.5F, 0.0F, 8.0F, 18.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -10.0F, -2.1F, 0.0F, 0.7854F, 0.0F));

        PartDefinition hair_20 = hairs.addOrReplaceChild("hair_20", CubeListBuilder.create().texOffs(62, 205).addBox(-4.0F, -8.9F, -6.0F, 8.0F, 7.0F, 8.0F, new CubeDeformation(0.01F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r170 = hair_20.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(61, 214).addBox(0.0F, 0.0F, -0.5F, 0.0F, 13.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.053F, -9.9F, -1.2148F, -0.0804F, 0.2494F, -0.3155F));

        PartDefinition cube_r171 = hair_20.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(73, 209).addBox(0.0F, -3.0F, -8.0F, 0.0F, 4.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -8.9F, -2.0F, 0.0F, 0.2618F, 0.0F));

        PartDefinition hair_21 = hairs.addOrReplaceChild("hair_21", CubeListBuilder.create().texOffs(50, 204).addBox(-6.0F, -4.3F, -7.2F, 0.0F, 7.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(13, 243).addBox(-9.0F, -13.0F, -3.1F, 10.0F, 9.0F, 0.0F, new CubeDeformation(0.0F))
                .texOffs(16, 227).addBox(-9.0F, -12.0F, -7.2F, 7.0F, 15.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition cube_r172 = hair_21.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(51, 237).addBox(2.6F, -2.5F, -3.0F, 0.0F, 12.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(33, 241).addBox(-2.5F, -5.5F, -2.0F, 5.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1769F, -5.4779F, 1.4F, 0.0F, 0.0F, -0.0873F));

        PartDefinition cube_r173 = hair_21.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(30, 233).addBox(1.0F, -4.0F, -3.0F, 3.0F, 2.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(30, 220).addBox(-3.0F, -4.0F, -5.0F, 4.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -7.0F, -2.1F, 0.0F, 0.0F, 0.1745F));

        PartDefinition heldItem = head.addOrReplaceChild("heldItem", CubeListBuilder.create(), PartPose.offset(0.0F, -2.0F, -7.0F));

        PartDefinition snouts = head.addOrReplaceChild("snouts", CubeListBuilder.create().texOffs(104, 23).addBox(-2.0F, -3.8F, -7.9F, 4.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition large = snouts.addOrReplaceChild("large", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Snout_r1 = large.addOrReplaceChild("Snout_r1", CubeListBuilder.create().texOffs(110, 23).addBox(-1.0F, -3.0F, -2.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -2.25F, -6.5F, -0.7854F, 0.0F, 0.0F));

        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create().texOffs(32, 44).addBox(-4.0F, -8.9F, -6.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.15F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -2.5F, -8.0F, 8.0F, 7.0F, 15.0F, new CubeDeformation(-0.26F)), PartPose.offset(0.0F, -14.7F, 2.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offset(0.0F, -1.0F, 6.0F));

        PartDefinition TailTop_r1 = tail.addOrReplaceChild("TailTop_r1", CubeListBuilder.create().texOffs(56, 81).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, -1.1345F, 0.0F, 0.0F));

        PartDefinition Tail2L_r1 = tail.addOrReplaceChild("Tail2L_r1", CubeListBuilder.create().texOffs(0, 75).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.15F))
                .texOffs(64, 43).addBox(-2.0F, -3.0F, -1.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.25F, 3.0F, 0.1745F, 0.0F, 0.0F));

        PartDefinition wings = body.addOrReplaceChild("wings", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition RWing = wings.addOrReplaceChild("RWing", CubeListBuilder.create().texOffs(88, 41).addBox(-6.0F, 0.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.15F)), PartPose.offsetAndRotation(-3.75F, -2.5F, -4.0F, 0.0F, 1.5708F, 1.5708F));

        PartDefinition cube_r174 = RWing.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(32, 98).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-5.0F, 1.0F, 2.75F, 0.0F, -0.2182F, 0.0F));

        PartDefinition cube_r175 = RWing.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(0, 97).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-3.0F, 1.0F, 2.75F, 0.0F, -0.2182F, 0.0F));

        PartDefinition cube_r176 = RWing.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(48, 109).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-1.0F, 1.0F, 2.75F, 0.0F, -0.2182F, 0.0F));

        PartDefinition lowerWingR = RWing.addOrReplaceChild("lowerWingR", CubeListBuilder.create().texOffs(88, 41).addBox(-6.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offset(-0.25F, 1.5F, 0.5F));

        PartDefinition cube_r177 = lowerWingR.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(98, 61).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.75F, 0.5F, 2.25F, 0.0F, -0.2182F, 0.0F));

        PartDefinition cube_r178 = lowerWingR.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(28, 104).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-4.25F, 0.5F, 0.5F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r179 = lowerWingR.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(94, 104).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-3.75F, 0.5F, 1.25F, 0.0F, -0.9163F, 0.0F));

        PartDefinition cube_r180 = lowerWingR.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(66, 98).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-2.75F, 0.5F, 2.0F, 0.0F, -0.4363F, 0.0F));

        PartDefinition LWing = wings.addOrReplaceChild("LWing", CubeListBuilder.create().texOffs(88, 41).addBox(-6.0F, -1.0F, 0.0F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.15F)), PartPose.offsetAndRotation(3.75F, -2.5F, -4.0F, 0.0F, 1.5708F, 1.5708F));

        PartDefinition cube_r181 = LWing.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(32, 98).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-5.0F, 0.0F, 2.75F, 0.0F, -0.2182F, 0.0F));

        PartDefinition cube_r182 = LWing.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(0, 97).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-3.0F, 0.0F, 2.75F, 0.0F, -0.2182F, 0.0F));

        PartDefinition cube_r183 = LWing.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(48, 109).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-1.0F, 0.0F, 2.75F, 0.0F, -0.2182F, 0.0F));

        PartDefinition lowerWingR2 = LWing.addOrReplaceChild("lowerWingR2", CubeListBuilder.create().texOffs(88, 41).addBox(-6.0F, -0.5F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offset(-0.25F, -1.5F, 0.5F));

        PartDefinition cube_r184 = lowerWingR2.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(98, 61).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.75F, 0.5F, 2.25F, 0.0F, -0.2182F, 0.0F));

        PartDefinition cube_r185 = lowerWingR2.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(28, 104).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-4.25F, 0.5F, 0.5F, 0.0F, -1.5708F, 0.0F));

        PartDefinition cube_r186 = lowerWingR2.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(94, 104).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-3.75F, 0.5F, 1.25F, 0.0F, -0.9163F, 0.0F));

        PartDefinition cube_r187 = lowerWingR2.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(66, 98).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-2.75F, 0.5F, 2.0F, 0.0F, -0.4363F, 0.0F));

        PartDefinition jacket = body.addOrReplaceChild("jacket", CubeListBuilder.create().texOffs(0, 22).addBox(-4.0F, -2.5F, -8.0F, 8.0F, 7.0F, 15.0F, new CubeDeformation(0.05F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Arms = root.addOrReplaceChild("Arms", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, -3.0F));

        PartDefinition rightArm = Arms.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(0, 60).addBox(-2.0F, -10.75F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(-0.25F)), PartPose.offset(-2.0F, 11.0F, -1.0F));

        PartDefinition rightSleeve = rightArm.addOrReplaceChild("rightSleeve", CubeListBuilder.create().texOffs(64, 58).addBox(-2.0F, -10.75F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition leftArm = Arms.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(16, 60).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(-0.25F)), PartPose.offset(2.0F, 11.25F, -1.0F));

        PartDefinition leftSleeve = leftArm.addOrReplaceChild("leftSleeve", CubeListBuilder.create().texOffs(72, 13).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition Legs = root.addOrReplaceChild("Legs", CubeListBuilder.create(), PartPose.offset(0.0F, -11.0F, 7.0F));

        PartDefinition rightLeg = Legs.addOrReplaceChild("rightLeg", CubeListBuilder.create().texOffs(32, 60).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(-0.25F)), PartPose.offset(-2.0F, 11.25F, 0.0F));

        PartDefinition rightBoot = rightLeg.addOrReplaceChild("rightBoot", CubeListBuilder.create().texOffs(64, 73).addBox(-2.0F, -7.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -4.0F, 0.0F));

        PartDefinition leftLeg = Legs.addOrReplaceChild("leftLeg", CubeListBuilder.create().texOffs(48, 60).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(-0.25F)), PartPose.offset(2.0F, 11.25F, 0.0F));

        PartDefinition leftBoot = leftLeg.addOrReplaceChild("leftBoot", CubeListBuilder.create().texOffs(72, 28).addBox(-2.0F, -11.0F, -2.0F, 4.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition heldItemU = root.addOrReplaceChild("heldItemU", CubeListBuilder.create(), PartPose.offset(7.0F, -11.2F, -16.0F));

        return LayerDefinition.create(meshdefinition, 256, 256);
    }

    public static final int maneStyles = 22;

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.root().getAllParts().forEach(ModelPart::resetPose);
        PonyData data = entity.getData(PonyAttachments.PONY_DATA);
        AppearanceData dataA = entity.getData(PonyAttachments.APPEARANCE_DATA);

        float size = entity.isBaby() ? 0.5f : dataA.height();
        root.yScale = size;
        root.xScale = size;
        root.zScale = size;
        LWing.xScale = dataA.wing_size();
        LWing.yScale = dataA.wing_size();
        LWing.zScale = dataA.wing_size();
        RWing.xScale = dataA.wing_size();
        RWing.yScale = dataA.wing_size();
        RWing.zScale = dataA.wing_size();
        this.wings.visible = data.race().canFly();
        this.Horn.visible = data.race().canUseMagic();
        hornLogic(entity);

        for (int i=0;i<maneStyles;i++) {
            this.hairs.getChild("hair_"+i).visible= dataA.maneStyle() == i && !hasHelmet(entity);
        }
        this.large.visible = dataA.snout() == 1;

        this.rotateHead(netHeadYaw, headPitch);
        Vec3 movement = new Vec3(entity.getDeltaMovement().x, 0, entity.getDeltaMovement().z);
        boolean movingBackwards = movement.dot(Vec3.directionFromRotation(0.0F, entity.yBodyRot)) < -0.001;
        if (!entity.onGround() && !entity.isInWater()) {
            limbSwingAmount/=2;
        }
        if (!entity.isFallFlying()) {
            float swing = movingBackwards ? reverseWalkSwing(PonyAnimation.walk, limbSwing, 2f) : limbSwing;
            if (entity.isInWater()) {
                animateWalk(PonyAnimation.walk, swing, limbSwingAmount, 2f, 1.0F);
                animateWalk(PonyAnimation.walk, swing, limbSwingAmount, 2f, 0.5F);
            } else {
                if (entity.isSprinting()) {
//					animateWalk(PonyAnimation.run, swing, limbSwingAmount, 1.8f, 1.0F);
//					animateWalk(PonyAnimation.run, swing, limbSwingAmount, 1.8f, 0.25F);
                    animateWalk(PonyAnimation.walk, swing, limbSwingAmount, 2f, 1.0F);
                }
//				else {
                animateWalk(PonyAnimation.walk, swing, limbSwingAmount, 2f, 1.0F);
//				}
            }
        }
    }
    private boolean hasHelmet(T player) {
        return PonyArmorModel.wearsArmor(player, EquipmentSlot.HEAD);
    }

    private void hornLogic(T player) {
        HornOverlay.visible=!player.getMainHandItem().isEmpty() || player.getData(PonyAttachments.UNICORN_DATA).isCasting() || Minecraft.getInstance().screen!=null;
    }

    public float reverseWalkSwing(AnimationDefinition animation, float limbSwing, float animationSpeed) {
        float cycleLength = animation.lengthInSeconds() * 20.0F / animationSpeed;
        float phase = Mth.positiveModulo(limbSwing, cycleLength);
        return Mth.positiveModulo(cycleLength - phase, cycleLength);
    }

    private void rotateHead(float netHeadYaw, float headPitch) {
        netHeadYaw = Math.clamp(netHeadYaw, -60, 60);
        headPitch = Math.clamp(headPitch, -60, 60);
        float neckPitch = Math.clamp(headPitch, -5, 40) -headPitch;

        this.head.xRot = headPitch * (Mth.PI / 180);
        this.neck.xRot = neckPitch * (Mth.PI / 180);
        this.head.yRot = netHeadYaw * (Mth.PI/180);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
        boolean hornAura = HornOverlay.visible;
        HornOverlay.visible = false;
        root.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        HornOverlay.visible = hornAura;
    }

    @Override
    public ModelPart root() {
        return root;
    }
}