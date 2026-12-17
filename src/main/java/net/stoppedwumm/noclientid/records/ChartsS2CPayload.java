package net.stoppedwumm.noclientid.records;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ChartsS2CPayload(boolean disabled) implements CustomPacketPayload {
    public static final Type<ChartsS2CPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath("clientid", "charts"));

    public static final StreamCodec<FriendlyByteBuf, ChartsS2CPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL, ChartsS2CPayload::disabled,
            ChartsS2CPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
