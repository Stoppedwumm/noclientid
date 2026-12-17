package net.stoppedwumm.noclientid.records;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record VersionC2SPayload(String version) implements CustomPacketPayload {
    public static final Type<VersionC2SPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath("clientid", "clientversion"));

    public static final StreamCodec<FriendlyByteBuf, VersionC2SPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, VersionC2SPayload::version,
            VersionC2SPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
