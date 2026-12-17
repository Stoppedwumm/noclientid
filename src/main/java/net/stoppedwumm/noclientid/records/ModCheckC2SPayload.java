package net.stoppedwumm.noclientid.records;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record ModCheckC2SPayload(String uuid) implements CustomPacketPayload {
    public static final Type<ModCheckC2SPayload> TYPE = new Type<>(Identifier.fromNamespaceAndPath("clientid", "modcheck"));

    public static final StreamCodec<FriendlyByteBuf, ModCheckC2SPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, ModCheckC2SPayload::uuid,
            ModCheckC2SPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
