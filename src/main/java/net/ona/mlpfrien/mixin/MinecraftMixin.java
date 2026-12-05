package net.ona.mlpfrien.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.ona.mlpfrien.gui.PonyCreatorGUI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen mlpfrien$resumePonyCreator(Screen screen) {
        if (screen == null) {
            Screen resume = PonyCreatorGUI.takeResumeScreen();
            if (resume != null) return resume;
        }
        return screen;
    }
}
