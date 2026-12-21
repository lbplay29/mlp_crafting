package net.ona.mlpfrien.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;

public record KickingHurtPayload(int entity, int amount) implements CustomPacketPayload {
    public static final Type<KickingHurtPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID,"kicking_hurt"));
    public static final StreamCodec<RegistryFriendlyByteBuf, KickingHurtPayload> STREAM_CODEC = StreamCodec.of(
            (buf,payload) -> {
                buf.writeInt(payload.entity);
                buf.writeInt(payload.amount);
            },
            buf -> new KickingHurtPayload(buf.readInt(),buf.readInt())
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {return TYPE;}
}
