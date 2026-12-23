package net.ona.mlpfrien.mixin;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Map;

@Mixin(EntityRenderers.class)
public class EntityRenderersMixin {
    @Shadow
    private static final Map<EntityType<?>, EntityRendererProvider<?>> PROVIDERS = new Object2ObjectOpenHashMap();

    @Inject(method = "register", at = @At("HEAD"), cancellable = true)
    private static <T extends Entity> void newRegister(EntityType entityType, EntityRendererProvider<T> provider, CallbackInfo ci) {
        PROVIDERS.put(entityType, provider);
        ci.cancel();
    }

//    @Unique
//    private static <T extends Entity> EntityRendererProvider<T> newProvider(EntityType type) {
//        if (ponified.contains(type)) {
//
//        }
//    }

    @Unique
    private static List<EntityType> ponified = List.of(EntityType.ZOMBIE, EntityType.SKELETON, EntityType.WITHER_SKELETON,
            EntityType.VILLAGER, EntityType.ENDERMAN, EntityType.PILLAGER, EntityType.VINDICATOR, EntityType.EVOKER);
}
