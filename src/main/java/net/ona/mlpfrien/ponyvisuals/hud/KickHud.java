package net.ona.mlpfrien.ponyvisuals.hud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import net.ona.mlpfrien.init.PonyAttributes;
import net.ona.mlpfrien.network.KickingHurtPayload;

import java.util.List;

public class KickHud {
    private static final ResourceLocation SLOT = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/gui/sprites/textbox_letter_gui.png");

//    public static void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
//        Player player = Minecraft.getInstance().player;
//        if (player == null || !player.isCrouching() || Minecraft.getInstance().level==null) {
//            return;
//        }
//        Vec3 horLook = new Vec3(player.getLookAngle().x, 0, player.getLookAngle().z).normalize();
//
//        double kick_r = player.getAttribute(PonyAttributes.KICK_RANGE).getValue();
//        Vec3 backPos = player.position().subtract(horLook.multiply(new Vec3(kick_r-1,0,kick_r-1)));
//        int livings = 0;
//
//        List<Entity> list = Minecraft.getInstance().level.getEntities(null, AABB.ofSize(backPos, kick_r, kick_r, kick_r));
//        for (Entity entity : list) {
//            if (entity instanceof LivingEntity) {
//                livings++;
//            }
//        }
//        if (livings<=0) return;
//
//        int posX = 0;
//        int posY = 0;
//
//        guiGraphics.blit(SLOT,posX,posY,0,0,29,29,29,29);
//    }
}
