package net.ona.mlpfrien.util;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;

import javax.annotation.Nullable;

public class BasicUtilities {
    public static int loopingInt(int max, int current) {
        if (current>=max) {
            current=0;
        } else {
            current++;
        }
        return current;
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, path);
    }

    public static int randomColor(@Nullable int[] limitTopRGB, @Nullable int[] limitBottomRGB) {
        limitTopRGB = limitTopRGB == null ? new int[]{255,255,255} : limitTopRGB;
        limitBottomRGB = limitBottomRGB == null ? new int[]{0,0,0} : limitBottomRGB;
        RandomSource random = RandomSource.createNewThreadLocalInstance();
        int[] randomRGB = {Math.clamp(random.nextInt(0,255),limitBottomRGB[0],limitTopRGB[0]),
                Math.clamp(random.nextInt(0,255),limitBottomRGB[1],limitTopRGB[1]),
                Math.clamp(random.nextInt(0,255),limitBottomRGB[2],limitTopRGB[2])};

        return 0xFF000000 | (randomRGB[0] << 16) | (randomRGB[1] << 8) | randomRGB[2];
    }
}
