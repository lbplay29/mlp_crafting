package net.ona.mlpfrien.ponyvisuals.generic;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.ona.mlpfrien.ponyvisuals.generic.GenericPonyModel;
import org.joml.Matrix4f;

@OnlyIn(Dist.CLIENT)
public final class HumanoidArmorPoser {
    private HumanoidArmorPoser() {}

    private record Fit(float x, float y, float z, float xRotDeg, float yRotDeg, float zRotDeg) {}

    // Human cube centres relative to their pivot (HumanoidModel.createMesh):
    //   head (0,-4,0), body (0,6,0), right arm (-1,4,0), left arm (1,4,0), legs (0,6,0).
    // Pony cube centres relative to their pivot (GenericPonyModel): head (0,-4.9,-2), body (0,1,-0.5),
    // legs (0,-5.5,0) [rightArm (0,-5.25,0)]. Limbs are aligned at the bottom (hand/foot on the
    // hoof) rather than centred, so boots end up on the hooves.

    private static final Fit HEAD = new Fit(0.0F, -0.9F, -2.0F, 0, 0, 0);

    private static final Fit BODY = new Fit(0.0F, 1.0F, -6.5F, 90, 0, 0);

    private static final Fit RIGHT_ARM = new Fit(1.0F, -9.75F, 0.0F, 0, 0, 0);
    private static final Fit LEFT_ARM = new Fit(-1.0F, -10.0F, 0.0F, 0, 0, 0);

    private static final Fit HIND_LEG = new Fit(0.0F, -12.0F, 0.0F, 0, 0, 0);

    private static final Fit FRONT_RIGHT_LEG = new Fit(0.0F, -11.75F, 0.0F, 0, 0, 0);
    private static final Fit FRONT_LEFT_LEG = new Fit(0.0F, -12.0F, 0.0F, 0, 0, 0);

    public static void pose(HumanoidModel<?> human, GenericPonyModel<?> pony, boolean legsOnFrontLegs) {
        place(human.head, HEAD, pony.head);
        human.hat.copyFrom(human.head);
        place(human.body, BODY, pony.body);
        place(human.rightArm, RIGHT_ARM, pony.Arms, pony.rightArm);
        place(human.leftArm, LEFT_ARM, pony.Arms, pony.leftArm);
        if (legsOnFrontLegs) {
            place(human.rightLeg, FRONT_RIGHT_LEG, pony.Arms, pony.rightArm);
            place(human.leftLeg, FRONT_LEFT_LEG, pony.Arms, pony.leftArm);
        } else {
            place(human.rightLeg, HIND_LEG, pony.Legs, pony.rightLeg);
            place(human.leftLeg, HIND_LEG, pony.Legs, pony.leftLeg);
        }
    }

    private static void place(ModelPart part, Fit fit, ModelPart... ponyChain) {
        PoseStack stack = new PoseStack();
        for (ModelPart ponyPart : ponyChain) {
            ponyPart.translateAndRotate(stack);
        }
        stack.translate(fit.x / 16.0F, fit.y / 16.0F, fit.z / 16.0F);
        stack.mulPose(Axis.ZP.rotationDegrees(fit.zRotDeg));
        stack.mulPose(Axis.YP.rotationDegrees(fit.yRotDeg));
        stack.mulPose(Axis.XP.rotationDegrees(fit.xRotDeg));
        if (fit == BODY) {
            stack.scale(1.0f,1.2f,1.5f);
        }
        applyMatrix(part, stack.last().pose());
    }

    private static void applyMatrix(ModelPart part, Matrix4f m) {
        part.x = m.m30() * 16.0F;
        part.y = m.m31() * 16.0F;
        part.z = m.m32() * 16.0F;

        float sx = Mth.sqrt(m.m00() * m.m00() + m.m01() * m.m01() + m.m02() * m.m02());
        float sy = Mth.sqrt(m.m10() * m.m10() + m.m11() * m.m11() + m.m12() * m.m12());
        float sz = Mth.sqrt(m.m20() * m.m20() + m.m21() * m.m21() + m.m22() * m.m22());
        part.xScale = sx;
        part.yScale = sy;
        part.zScale = sz;

        float r00 = m.m00() / sx, r10 = m.m01() / sx, r20 = m.m02() / sx;
        float r11 = m.m11() / sy, r21 = m.m12() / sy;
        float r12 = m.m21() / sz, r22 = m.m22() / sz;

        float sinY = Mth.clamp(-r20, -1.0F, 1.0F);
        part.yRot = (float) Math.asin(sinY);
        if (Math.abs(sinY) < 0.9999F) {
            part.xRot = (float) Mth.atan2(r21, r22);
            part.zRot = (float) Mth.atan2(r10, r00);
        } else {
            part.zRot = 0.0F;
            part.xRot = (float) Mth.atan2(-r12, r11);
        }
    }
}
