package net.ona.mlpfrien.ponyvisuals.player.animation;

import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.network.PacketDistributor;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.data.PonyData;
import net.ona.mlpfrien.network.KickingHurtPayload;
import net.ona.mlpfrien.ponyvisuals.player.models.PonyAnimation;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PonyAnimationManager {

    private static final Map<UUID, PonyAnimationController> CONTROLLERS = new HashMap<>();

    public static AnimationState headAttack = new AnimationState();
    public static AnimationState itemAttack = new AnimationState();
    public static AnimationState uniAttack = new AnimationState();
    public static AnimationState kickAttack = new AnimationState();

    public static AnimationState attackType(Player entity) {
        PonyData data = entity.getData(PonyAttachments.PONY_DATA);
        float attackAnim = entity.getAttackAnim(entity.tickCount);
        if (entity.getData(PonyAttachments.SKILL_STATE_DATA).isKicking()) {
            kickAttack.startIfStopped(entity.tickCount);
        } else if (attackAnim > 0.0F) {
            if (!entity.getItemInHand(InteractionHand.MAIN_HAND).isEmpty()) {
                if (data.race() == PonyData.RACES.UNICORN) {
                    uniAttack.startIfStopped(entity.tickCount);
                } else {
                    itemAttack.startIfStopped(entity.tickCount);
                }
            } else {
                headAttack.startIfStopped(entity.tickCount);
            }
        }


        if (uniAttack.isStarted()) {
            return uniAttack;
        } else if (itemAttack.isStarted()) {
            return itemAttack;
        } else if (kickAttack.isStarted()){
            return kickAttack;
        }
        return headAttack;
    }

    public static void stopAnimation(AnimationState state, AnimationDefinition animation) {
        if (state.isStarted()) {
            long durationMs = (long) (animation.lengthInSeconds()*1000);

            if (state.getAccumulatedTime() >= durationMs) {
                state.stop();
                if (state==kickAttack) PacketDistributor.sendToServer(new KickingHurtPayload(1,0));
            }
        }
    }

    public static AnimationDefinition attackGet(Player entity) {
        if (attackType(entity)==itemAttack) {
            return PonyAnimation.attack;
        } else if (attackType(entity)==uniAttack) {
            return PonyAnimation.attack_unicorn;
        } else if (attackType(entity)==kickAttack) {
            return PonyAnimation.kick;
        }
        return PonyAnimation.attack_head;
    }

    public static PonyAnimationController get(AbstractClientPlayer player) {
        return CONTROLLERS.computeIfAbsent(player.getUUID(), uuid -> new PonyAnimationController());
    }

    public static void remove(UUID uuid) {
        CONTROLLERS.remove(uuid);
    }


    public static void clear() {
        CONTROLLERS.clear();
    }
}
