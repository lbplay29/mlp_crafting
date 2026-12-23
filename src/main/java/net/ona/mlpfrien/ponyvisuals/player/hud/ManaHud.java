package net.ona.mlpfrien.ponyvisuals.player.hud;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.data.UnicornData;

import static net.ona.mlpfrien.events.PonyEvents.castingTime;

public final class ManaHud {

    private static final ResourceLocation MANA_BAR = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/gui/mana_bar.png");
    private static final ResourceLocation MANA_BAR_EMPTY = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/gui/manabar_empty.png");
    private static final ResourceLocation SLOT = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/gui/sprites/textbox_letter_gui.png");
    private static final ResourceLocation SLOT_CD = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/gui/sprites/textbox_letter_gui03.png");

    private static int lastTimer;
    private static int topTimer;

    public static void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
        Player player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        if (!player.getData(PonyAttachments.PONY_DATA).race().canUseMagic()) {
            return;
        }
        UnicornData data = player.getData(PonyAttachments.UNICORN_DATA);

        int timer = castingTime.getOrDefault(player.getUUID(), 0);

        int barWidth = 90;
        int barHeight = 25;
        int x = 0;
        int y = guiGraphics.guiHeight() - barHeight;

        guiGraphics.blit(MANA_BAR_EMPTY, x, y, 0, 0, barWidth, barHeight, barWidth, barHeight);

        int frameWidth = 90;
        int frameHeight = 25;

        int frameCount = 5;
        int ticksPerFrame = 5;

        int frame = (player.tickCount / ticksPerFrame) % frameCount;
        int v = frame * frameHeight;
        float percentage = data.max_mana() <= 0 ? 0 : data.mana() / data.max_mana();
        int filledWidth = (int)(frameWidth * percentage);

        for (int i = 0; i < data.spellSlots(); i++) {
            if (data.equippedSpells().get(i).isPresent()) {
                guiGraphics.blit(SLOT, x + (29 * i), y-25, 0, 0, 29, 29, 29,29);
                char letter = data.equippedSpells().get(i).get().name().charAt(0);
                guiGraphics.drawString(Minecraft.getInstance().font, String.valueOf(letter),x + 12 + (29 * i), y-25+11,0xFFFFFF,true);

                topTimer = timer>lastTimer ? timer : topTimer;
                guiGraphics.blit(SLOT_CD, x + (29 * i), y-25, 0, 0, 29, Math.round((float) 29/topTimer * timer), 29,29);
            }
        }

        lastTimer = timer;
        guiGraphics.blit(MANA_BAR, x, y, 0, barHeight+v, filledWidth, frameHeight, frameWidth, frameHeight * frameCount);
    }
}
