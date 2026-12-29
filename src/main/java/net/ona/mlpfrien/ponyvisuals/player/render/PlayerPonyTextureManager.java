package net.ona.mlpfrien.ponyvisuals.player.render;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import net.ona.mlpfrien.data.AppearanceData;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.data.PonyData;
import net.ona.mlpfrien.ponyvisuals.generic.CutieMarkManager;
import net.ona.mlpfrien.ponyvisuals.generic.PonyTextureManager;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static net.ona.mlpfrien.ponyvisuals.generic.PonyTextureManager.*;

public class PlayerPonyTextureManager {

    private static final Map<UUID, PonyTextureManager.PonyTexture> TEXTURES = new HashMap<>();

    private static final ResourceLocation BASE_TEXTURE = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/pony_base.png");

    public static ResourceLocation getTexture(AbstractClientPlayer player) throws IOException {
        PonyData currentData = player.getData(PonyAttachments.PONY_DATA);
        AppearanceData currentAppData = player.getData(PonyAttachments.APPEARANCE_DATA);

        PonyTextureManager.PonyTexture cached = TEXTURES.get(player.getUUID());

        if (cached == null||!currentData.equals(cached.lastData())||!currentAppData.equals(cached.lastAppData())) {
            player.refreshDimensions();
            return createTexture(player);
        }
        return cached.location();
    }

    public static ResourceLocation createTexture(AbstractClientPlayer player) {
        AppearanceData data = player.getData(PonyAttachments.APPEARANCE_DATA);
        PonyData dataP = player.getData(PonyAttachments.PONY_DATA);
        try {
            NativeImage image = loadBaseTexture();
            image = applyEyesTexture(image,player);

            applyCoatColor(image, data.colors().get(0));
            applyManeColor(image, data.colors().get(1));
            applyEyeColor(image, data.colors().get(2));
            applyMagicColor(image, data.colors().get(3));
            CutieMarkManager.applyCutieMarkTexture(image,player,data.colors().getFirst());

            DynamicTexture texture = new DynamicTexture(image);
            ResourceLocation location = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "dynamic/pony/" + player.getUUID());
            Minecraft.getInstance().getTextureManager().register(location, texture);

            TEXTURES.put(player.getUUID(), new PonyTexture(location, texture,dataP,data));
            return location;

        } catch (IOException e) {
            throw new RuntimeException("Failed to create pony texture for " + player.getName().getString(), e);
        }
    }
}
