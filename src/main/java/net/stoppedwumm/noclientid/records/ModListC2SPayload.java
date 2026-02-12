package net.stoppedwumm.noclientid.records;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record ModListC2SPayload(String list) implements CustomPacketPayload {
    public static final Type<ModListC2SPayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("clientid", "modlist"));

    public static final StreamCodec<FriendlyByteBuf, ModListC2SPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, ModListC2SPayload::list,
            ModListC2SPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}