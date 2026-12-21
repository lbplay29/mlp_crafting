package net.ona.mlpfrien.events;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.data.PonyData;
import net.ona.mlpfrien.init.PonyAttributes;
import net.ona.mlpfrien.init.PonyBlocks;
import net.ona.mlpfrien.init.PonyEntities;
import net.ona.mlpfrien.network.*;
import net.ona.mlpfrien.ponyvisuals.hud.KickHud;
import net.ona.mlpfrien.ponyvisuals.hud.ManaHud;
import net.ona.mlpfrien.gui.PonyCreatorGUI;
import net.ona.mlpfrien.gui.PonyInfoGUI;
import org.lwjgl.glfw.GLFW;

import java.util.List;

@EventBusSubscriber(modid = MyLittlePonyCraftingFriends.MODID, value = Dist.CLIENT)
public class PonyClientEvents {
    public static final KeyMapping CREATOR_MENU = new KeyMapping(
            "key.mlpfrien.menu",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_O,
            "key.categories.mlpfrien"
    );
    public static final KeyMapping ABILITY = new KeyMapping(
            "key.mlpfrien.skill",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            "key.categories.mlpfrien"
    );public static final KeyMapping ABILITY_TWO = new KeyMapping(
            "key.mlpfrien.skill_two",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_G,
            "key.categories.mlpfrien"
    );public static final KeyMapping ABILITY_THREE = new KeyMapping(
            "key.mlpfrien.skill_three",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_C,
            "key.categories.mlpfrien"
    );


    public static boolean wasJumping;
    public static boolean flightArmed;
    public static int cooldown=0;

    private static final ResourceLocation MANA_LAYER = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "mana_bar");
    private static final ResourceLocation KICK_LAYER = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "kick_indicator");

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.FOOD_LEVEL, MANA_LAYER, ManaHud::render);
        //event.registerAbove(VanillaGuiLayers.CROSSHAIR,KICK_LAYER, KickHud::render);
    }

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(CREATOR_MENU);
        event.register(ABILITY);
        event.register(ABILITY_TWO);
        event.register(ABILITY_THREE);
    }

    @SubscribeEvent
    public static void clientTick(ClientTickEvent.Post event) {
        if (!(Minecraft.getInstance().player instanceof Player player)) return;
        if (PonyClientEvents.CREATOR_MENU.consumeClick()) {
            if (player.getData(PonyAttachments.PONY_DATA).cutieMark()== PonyData.CUTIE_MARKS.ERROR) {
                Minecraft.getInstance().setScreen(new PonyCreatorGUI(false));
            } else {
                Minecraft.getInstance().setScreen(new PonyInfoGUI());
            }
        }
        if (ABILITY_THREE.consumeClick()) {
            PacketDistributor.sendToServer(new ToggleReplacingPayload(player.getData(PonyAttachments.SKILL_STATE_DATA)));
        }
        if (player.getData(PonyAttachments.PONY_DATA).race().canFly()) {
            boolean jumpDown = ABILITY.isDown() || Minecraft.getInstance().options.keyJump.isDown();

            if (player.verticalCollisionBelow) {
                flightArmed = false;
            } else if (!jumpDown) {
                flightArmed= true;
            }
            if (flightArmed && !wasJumping && jumpDown && cooldown<=0 && !player.isInWater()) {
                if (jumpDown == ABILITY.isDown()) {
                    PacketDistributor.sendToServer(new PegasusDashPayload());
                    cooldown = 60;
                }
            }
            wasJumping = jumpDown;
            if (player.isFallFlying()) {
                if (player.getAbilities().flying) {
                    player.causeFoodExhaustion(0.1f);
                }
                player.causeFoodExhaustion(0.1f);
                if (Minecraft.getInstance().options.keyUp.isDown()) {
                    player.setDeltaMovement(Math.clamp(player.getDeltaMovement().x + 0.05 * (player.getLookAngle().x),-1,1),
                            Math.clamp(player.getDeltaMovement().y + 0.05 * (player.getLookAngle().y),-1,1),
                            Math.clamp(player.getDeltaMovement().z + 0.05 * (player.getLookAngle().z),-1,1));
                }
            }
        }
        if (player.getData(PonyAttachments.PONY_DATA).race().canUseMagic()) {
            if (ABILITY.consumeClick()) {
                PacketDistributor.sendToServer(new SpellCastPayload(0));
            } else if (ABILITY_TWO.consumeClick()) {
                PacketDistributor.sendToServer(new SpellCastPayload(1));
            }
        }
        if (cooldown>0) {
            cooldown--;
        }
//        if (Minecraft.getInstance().options.keyAttack.isDown() || player.isCrouching()) {
//            Vec3 horLook = new Vec3(player.getLookAngle().x, 0, player.getLookAngle().z).normalize();
//            Level level = Minecraft.getInstance().level;
//            double kick_r = player.getAttribute(PonyAttributes.KICK_RANGE).getValue();
//            double kick_p = player.getAttribute(PonyAttributes.KICK_POWER).getValue();
//
//            Vec3 backPos = player.position().subtract(horLook.multiply(new Vec3(kick_r-1,0,kick_r-1)));
//            if (level.getEntities(null, AABB.ofSize(backPos,kick_r,kick_r,kick_r)) instanceof List<Entity> list) {
//                list.forEach(entity -> {
//                    if (entity instanceof LivingEntity && entity!=player) {
//                        PacketDistributor.sendToServer(new KickingHurtPayload(entity.getId(),Math.round((float)kick_p)));
//                    }
//                });
//            }
//        }
    }

    @SubscribeEvent
    public static void playerDeath(ClientPlayerNetworkEvent.Clone event) {
        event.getNewPlayer().setScore(event.getOldPlayer().getScore());
        PacketDistributor.sendToServer(new PonyDataPayload(event.getOldPlayer().getData(PonyAttachments.PONY_DATA)));
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(PonyEntities.UNICORN_SPELL_PROJECTILE.get(), NoopRenderer::new);
    }

    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> {
            if (tintIndex!=0) {
                return 0xFFFFFFFF;
            }
            if (level != null && pos != null) {
                return BiomeColors.getAverageFoliageColor(level, pos);
            }
            return FoliageColor.getDefaultColor();}, PonyBlocks.APPLE_LEAVES.get());
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((itemStack, i) -> 0x20D020,
                PonyBlocks.APPLE_LEAVES.get().asItem());
    }

    @SubscribeEvent
    public static void modifyAttributeValues(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER,PonyAttributes.KICK_POWER);
        event.add(EntityType.PLAYER,PonyAttributes.KICK_RANGE);
    }
}
