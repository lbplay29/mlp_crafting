package net.ona.mlpfrien.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;

public record PegasusDashPayload() implements CustomPacketPayload {

    public static final Type<PegasusDashPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "pegasus_flight"));

    public static final StreamCodec<ByteBuf, PegasusDashPayload> STREAM_CODEC = StreamCodec.unit(new PegasusDashPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {return TYPE;}
}