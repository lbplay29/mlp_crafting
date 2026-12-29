package net.ona.mlpfrien.ponyvisuals.generic;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.Villager;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import net.ona.mlpfrien.data.AppearanceData;
import net.ona.mlpfrien.data.PonyAttachments;
import net.ona.mlpfrien.data.PonyData;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PonyTextureManager {
    private static final Map<Integer, PonyTexture> TEXTURES = new HashMap<>();

    private static final ResourceLocation BASE_TEXTURE = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/pony_base.png");

    public static ResourceLocation getTexture(LivingEntity entity) throws IOException {
        if (builtTextures(entity)!=BASE_TEXTURE) return builtTextures(entity);

        PonyData currentData = entity.getData(PonyAttachments.PONY_DATA);
        AppearanceData currentAppData = entity.getData(PonyAttachments.APPEARANCE_DATA);

        PonyTexture cached = TEXTURES.get(entity.getId());

        if (cached == null||!currentData.equals(cached.lastData)||!currentAppData.equals(cached.lastAppData)) {
            entity.refreshDimensions();
            return createTexture(entity);
        }
        return cached.location;
    }

    public static ResourceLocation builtTextures(LivingEntity entity) {
        if (entity instanceof Drowned) {
            return ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/drowned.png");
        } else if (entity instanceof Husk) {
            return ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/husk.png");
        } else if (entity instanceof Zombie) {
            return ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/zombie.png");
        } else if (entity instanceof Skeleton) {
            return ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/skeleton.png");
        } else if (entity instanceof WitherSkeleton) {
            return ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/wither_skeleton.png");
        } else if (entity instanceof Stray) {
            return ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/stray.png");
        } else if (entity instanceof Bogged) {
            return ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "textures/entity/bogged.png");
        }
        return BASE_TEXTURE;
    }

    public static ResourceLocation createTexture(LivingEntity player) {
        AppearanceData data = player.getData(PonyAttachments.APPEARANCE_DATA);
        PonyData dataP = player.getData(PonyAttachments.PONY_DATA);
        try {
            NativeImage image = loadBaseTexture();
            image = applyEyesTexture(image,player);

            List<Integer> newColor = data.colors();

            applyCoatColor(image, newColor.get(0));
            applyManeColor(image, newColor.get(1));
            applyEyeColor(image, newColor.get(2));
            applyMagicColor(image, newColor.get(3));
            CutieMarkManager.applyCutieMarkTexture(image,player, newColor.getFirst());

            DynamicTexture texture = new DynamicTexture(image);
            ResourceLocation location = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "dynamic/pony/" + player.getUUID());
            Minecraft.getInstance().getTextureManager().register(location, texture);

            TEXTURES.put(player.getId(), new PonyTexture(location, texture,dataP,data));
            return location;

        } catch (IOException e) {
            throw new RuntimeException("Failed to create pony texture for " + player.getName().getString(), e);
        }
    }


    public static NativeImage loadBaseTexture() throws IOException {
        try (InputStream stream = Minecraft.getInstance().getResourceManager().open(BASE_TEXTURE)) {
            return NativeImage.read(stream);
        }
    }

    public static void applyEyeColor(NativeImage image, int eyeRgb) {
        int marker = rgbToAbgr(0x00FF00);
        int markerDark = rgbToAbgr(0x00c800);
        int replacement = rgbToAbgr(darkenColor(eyeRgb,1));
        int replacementDark = rgbToAbgr(darkenColor(eyeRgb,80));

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if (image.getPixelRGBA(x, y) == marker) {
                    image.setPixelRGBA(x, y, replacement);
                } else if (image.getPixelRGBA(x, y) == markerDark) {
                    image.setPixelRGBA(x, y, replacementDark);
                }
            }
        }
    }

    public static void applyMagicColor(NativeImage image, int magicRgb) {
        int marker = rgbToAbgr(0xFF00dc);

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if ((image.getPixelRGBA(x, y)& 0x00FFFFFF) == (marker& 0x00FFFFFF)) {
                    int alpha = (image.getPixelRGBA(x, y) >>> 24) & 0xFF;
                    image.setPixelRGBA(x, y, argbToAbgr((alpha << 24) | (magicRgb & 0x00FFFFFF)));
                }
            }
        }
    }

    public static void applyManeColor(NativeImage image, int maneRgb) {
        int marker = rgbToAbgr(0x0000FF);
        int markerDark = rgbToAbgr(0x0000df);
        int markerDarker = rgbToAbgr(0x0000c8);
        int replacement = rgbToAbgr(darkenColor(maneRgb,1));
        int replacementDark = rgbToAbgr(darkenColor(maneRgb,20));
        int replacementDarker = rgbToAbgr(darkenColor(maneRgb,40));

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if (image.getPixelRGBA(x, y) == marker) {
                    image.setPixelRGBA(x, y, replacement);
                } else if (image.getPixelRGBA(x, y) == markerDark) {
                    image.setPixelRGBA(x, y, replacementDark);
                } else if (image.getPixelRGBA(x, y) == markerDarker) {
                    image.setPixelRGBA(x, y, replacementDarker);
                }
            }
        }
    }


    public static void applyCoatColor(NativeImage image, int coatRgb) {
        int markerLighter = rgbToAbgr(0xFF5050);
        int markerLight = rgbToAbgr(0xFF0000);
        int marker = rgbToAbgr(0xd80000);
        int markerDark = rgbToAbgr(0xc80000);
        int markerDarker = rgbToAbgr(0xc00000);
        int replacementLighter = rgbToAbgr(darkenColor(coatRgb,-15));
        int replacementLight = rgbToAbgr(darkenColor(coatRgb,1));
        int replacement = rgbToAbgr(darkenColor(coatRgb,30));
        int replacementDark = rgbToAbgr(darkenColor(coatRgb,60));
        int replacementDarker = rgbToAbgr(darkenColor(coatRgb,90));

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if (image.getPixelRGBA(x, y) == marker) {
                    image.setPixelRGBA(x, y, replacement);
                } else if (image.getPixelRGBA(x, y) == markerDark) {
                    image.setPixelRGBA(x, y, replacementDark);
                } else if (image.getPixelRGBA(x, y) == markerDarker) {
                    image.setPixelRGBA(x, y, replacementDarker);
                } else if (image.getPixelRGBA(x, y) == markerLight) {
                    image.setPixelRGBA(x, y, replacementLight);
                } else if (image.getPixelRGBA(x, y) == markerLighter) {
                    image.setPixelRGBA(x, y, replacementLighter);
                }
            }
        }
    }

    public static int darkenColor(int color, int darkening) {
        int r = (color >> 16) & 0xFF;
        int g = (color >> 8) & 0xFF;
        int b = color & 0xFF;

        r = Math.clamp(r - darkening, 0, 255);
        g = Math.clamp(g - darkening, 0, 255);
        b = Math.clamp(b - darkening, 0, 255);

        return (r << 16) | (g << 8) | b;
    }

//    public static List<Integer> applyEntityModifier(List<Integer> color, LivingEntity entity) {
//        List<Integer> newColor = new ArrayList<>(color);
//        for (int i = 0; i<color.size();i++) {
//            float[] colorHSB = java.awt.Color.RGBtoHSB((color.get(i) >> 16) & 0xFF, (color.get(i) >> 8) & 0xFF, color.get(i) & 0xFF, null);
//            List<Integer> targetRGB = color;
//
//            if (entity instanceof Zombie) {
//                targetRGB = List.of(0x3b622f,0x000000,0xf9f9f9,0x3f3f3f);
//            }
//
//            float[] targetHSB = java.awt.Color.RGBtoHSB((targetRGB.get(i) >> 16) & 0xFF, (targetRGB.get(i) >> 8) & 0xFF, targetRGB.get(i) & 0xFF, null);
//            for (int j = 0; j < colorHSB.length; j++) {
//                float diff = colorHSB[j] - targetHSB[j];
//                diff -= Math.round(diff);
//                float hue = colorHSB[j] + diff;
//                hue -= (float) Math.floor(hue);
//                colorHSB[j] = hue;
//            }
//            newColor.set(i, java.awt.Color.HSBtoRGB(colorHSB[0],colorHSB[1],colorHSB[2]));
//        }
//
//        return newColor;
//    }

    public static int argbToAbgr(int rgb) {
        int a = (rgb >> 24) & 0xFF;
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;

        return (a << 24) | (b << 16) | (g << 8) | r;
    }

    public static int rgbToAbgr(int rgb) {
        int r = (rgb >> 16) & 0xFF;
        int g = (rgb >> 8) & 0xFF;
        int b = rgb & 0xFF;

        return 0xFF000000 | (b << 16) | (g << 8) | r;
    }

    public static NativeImage applyEyesTexture(NativeImage image, LivingEntity player) throws IOException {
        int marker = rgbToAbgr(0xFFFF00);
        NativeImage mark = loadEyesTexture(player.getData(PonyAttachments.APPEARANCE_DATA).eye());
        int progressX=0;
        int progressY=0;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if (image.getPixelRGBA(x, y) == marker) {
                    image.setPixelRGBA(x, y, newColor(mark,progressX,progressY,player.getData(PonyAttachments.APPEARANCE_DATA).colors().getFirst()));
                    if (progressX>=11) {
                        progressX = 0;
                        if (progressY>=4) {
                            progressY=0;
                        } else {
                            progressY++;
                        }
                    } else {
                        progressX++;
                    }
                }
            }
        }
        return image;
    }
    public static int newColor(NativeImage image, int x, int y, int coatColor) {
        int alpha = (image.getPixelRGBA(x,y) >>> 24) & 0xFF;
        if (alpha==0) {
            return rgbToAbgr(coatColor);
        }
        return image.getPixelRGBA(x,y);
    }
    public static NativeImage loadEyesTexture(int index) throws IOException {
        try (InputStream stream = Minecraft.getInstance().getResourceManager().open(ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID,
                "textures/entity/eyes/eyes"+index+".png"))) {
            return NativeImage.read(stream);
        }
    }

    public record PonyTexture(ResourceLocation location, DynamicTexture texture, PonyData lastData, AppearanceData lastAppData) {}
}
