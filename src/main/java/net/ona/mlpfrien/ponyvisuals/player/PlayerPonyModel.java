package net.ona.mlpfrien.ponyvisuals.player;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.phys.Vec3;
import net.ona.mlpfrien.ponyvisuals.generic.GenericPonyModel;
import net.ona.mlpfrien.ponyvisuals.player.animation.PonyAnimationController;
import net.ona.mlpfrien.ponyvisuals.player.animation.PonyAnimationLogic;
import net.ona.mlpfrien.ponyvisuals.player.animation.PonyAnimationManager;
import org.joml.Vector3f;

import java.util.Map;
import java.util.WeakHashMap;

public class PlayerPonyModel<T extends AbstractClientPlayer> extends GenericPonyModel<T> {
	public PlayerPonyModel(ModelPart root) {
		super(root);
	}

	public boolean crouching;
	public float swimAmount;
	private int groundTickCount;
	private final Vector3f animationCache = new Vector3f();
	private final Map<AbstractClientPlayer, LeanState> leanStates = new WeakHashMap<>();

	private static class LeanState { float forwardLean = 0.0F;float sideLean = 0.0F;}

	@Override
	public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		super.setupAnim(entity,limbSwing,limbSwingAmount,ageInTicks,netHeadYaw,headPitch);

		crouching =entity.isCrouching();
		swimAmount=entity.getSwimAmount(ageInTicks);
		groundTickCount =groundTick(entity, groundTickCount);

		PonyAnimationController controller = PonyAnimationManager.get(entity);
		controller.transitionTo(getDesiredAnimation(entity), ageInTicks);
		controller.apply(this, ageInTicks, animationCache);

		applyMovementLean(entity);

		animate(PonyAnimationManager.attackType(entity),PonyAnimationManager.attackGet(entity),ageInTicks);
		PonyAnimationManager.stopAnimation(PonyAnimationManager.attackType(entity),PonyAnimationManager.attackGet(entity));
		applyHeldItemPose(entity);
	}

	private void applyMovementLean(AbstractClientPlayer entity) {
		LeanState state = leanStates.computeIfAbsent(entity,e -> new LeanState());

		Vec3 movement = new Vec3(entity.getX() - entity.xo, 0.0, entity.getZ() - entity.zo);
		double speed = movement.length();
		float targetForwardLean = 0.0F;
		float targetSideLean = 0.0F;

		if (speed > 0.001) {
			Vec3 direction = movement.normalize();
			float yaw = entity.getYRot() * Mth.DEG_TO_RAD;
			Vec3 forward = new Vec3(-Mth.sin(yaw), 0.0, Mth.cos(yaw));
			Vec3 right = new Vec3(Mth.cos(yaw), 0.0, Mth.sin(yaw));
			float forwardAmount = (float) direction.dot(forward);
			float sideAmount = (float) direction.dot(right);
			float movementStrength = Mth.clamp((float) speed * 5.0F, 0.0F, 1.0F);
			float maxForwardLean = 7.5F * Mth.DEG_TO_RAD;
			float maxSideLean = 15.0F * Mth.DEG_TO_RAD;

			targetForwardLean = forwardAmount * movementStrength * maxForwardLean;
			targetSideLean = sideAmount * movementStrength * maxSideLean;
		}
		float smoothing = 0.15F;

		state.forwardLean = Mth.lerp(smoothing, state.forwardLean, targetForwardLean);
		state.sideLean = Mth.lerp(smoothing, state.sideLean, targetSideLean);

		root.zRot += state.sideLean;
		body.xRot += state.forwardLean;
		body.zRot -= state.sideLean*1.5f;
		head.xRot += state.forwardLean/1.5f;
	}

	private int groundTick(AbstractClientPlayer player, int tick) {
		if (player.onGround()) {
			return ++tick;
		}
		return 0;
	}

	private void applyHeldItemPose(AbstractClientPlayer entity) {
		if (entity.getOffhandItem().isEmpty() && entity.getMainHandItem().isEmpty()) {
			return;
		}
		HumanoidArm offArm = entity.getMainArm() == HumanoidArm.RIGHT ? HumanoidArm.LEFT : HumanoidArm.RIGHT;
		ModelPart arm = offArm == HumanoidArm.LEFT ? leftArm : rightArm;
		HumanoidArm mainArm = entity.getMainArm() == HumanoidArm.RIGHT ? HumanoidArm.RIGHT : HumanoidArm.LEFT;
		ModelPart arm2 = mainArm == HumanoidArm.LEFT ? leftArm : rightArm;
		InteractionHand interactionHand = entity.getOffhandItem().getItem() instanceof ShieldItem ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;

		if (entity.getItemInHand(interactionHand).getItem() instanceof ShieldItem shield) {
			HumanoidArm shieldArmy = entity.getMainHandItem().getItem() == shield ? mainArm : offArm;
			ModelPart shieldArm = entity.getMainHandItem().getItem() == shield ? arm2 : arm;
			float armMult = shieldArmy == HumanoidArm.RIGHT ? 1f : -1f;
			if (entity.getUseItem().getItem() instanceof ShieldItem && entity.isUsingItem()) {
				shieldArm.yRot += -90f*armMult * Mth.DEG_TO_RAD;
				shieldArm.y -= 2;
			}
			shieldArm.xRot += (float) Math.toRadians(-7.5);
			shieldArm.zRot += (float) Math.toRadians(shieldArmy == HumanoidArm.LEFT ? -5 : 5);
			shieldArm.z -= 2;
			shieldArm.x -= shieldArmy == HumanoidArm.LEFT ? -1 : 1;
		} else {
			if (entity.getOffhandItem().isEmpty()) {
				return;
			}
			arm.xRot += (float) Math.toRadians(-7.5);
			arm.zRot += (float) Math.toRadians(offArm == HumanoidArm.LEFT ? -5 : 5);
			arm.z -= 2;
			arm.x -= offArm == HumanoidArm.LEFT ? -1 : 1;
		}
	}

	private PonyAnimationLogic getDesiredAnimation(AbstractClientPlayer player) {
		if (player.isFallFlying() || player.getAbilities().flying) {
			return PonyAnimationLogic.FLY;
		}

		if (player.fallDistance>0||!player.onGround()) {
			if (player.getDeltaMovement().y > 0.0D) {
				return PonyAnimationLogic.JUMP;
			}
			return PonyAnimationLogic.FALL;
		}

		if (groundTickCount < 20 ) {
			return PonyAnimationLogic.LAND;
		}
		if (player.isCrouching()) {
			return PonyAnimationLogic.CROUCH;
		}
		return PonyAnimationLogic.IDLE;
	}
}