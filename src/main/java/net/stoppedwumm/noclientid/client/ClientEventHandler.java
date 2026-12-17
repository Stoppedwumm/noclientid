package net.stoppedwumm.noclientid.client;

import net.stoppedwumm.noclientid.NoClientID;
import net.stoppedwumm.noclientid.records.VersionC2SPayload;
import net.stoppedwumm.noclientid.records.ModCheckC2SPayload;
import net.stoppedwumm.noclientid.records.ModListC2SPayload;
import net.stoppedwumm.noclientid.records.PackListC2SPayload;
import net.stoppedwumm.noclientid.client.util.ListerUtil;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.event.ClientTickEvent;

import java.util.List;

@EventBusSubscriber(modid = NoClientID.MODID, value = Dist.CLIENT)
public class ClientEventHandler {

    private static boolean sentCheck;
    private static boolean sentMods;
    private static boolean sentVersion;
    private static List<String> lastPacks;

    @SubscribeEvent
    public static void onJoin(ClientPlayerNetworkEvent.LoggingIn event) {
        reset();
        sync();
    }

    @SubscribeEvent
    public static void onLeave(ClientPlayerNetworkEvent.LoggingOut event) {
        NoClientID.chartsDisabled = false;
        reset();
    }

    private static void reset() {
        sentCheck = false;
        sentMods = false;
        sentVersion = false;
        lastPacks = null;
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (Minecraft.getInstance().level != null) sync();
    }

    private static void sync() {
        var client = Minecraft.getInstance();
        var connection = client.getConnection();
        if (connection == null) return;

        // Fabric can announce individual play channels after login.
        if (!sentCheck && connection.hasChannel(ModCheckC2SPayload.TYPE)) {
            ClientPacketDistributor.sendToServer(new ModCheckC2SPayload(client.getGameProfile().id().toString()));
            sentCheck = true;
        }
        if (!sentMods && connection.hasChannel(ModListC2SPayload.TYPE)) {
            ClientPacketDistributor.sendToServer(new ModListC2SPayload(String.join(",", ListerUtil.getMods())));
            sentMods = true;
        }
        if (connection.hasChannel(PackListC2SPayload.TYPE)) {
            List<String> current = ListerUtil.getEnabledPacks();
            if (!current.equals(lastPacks)) {
                ClientPacketDistributor.sendToServer(new PackListC2SPayload(String.join(",", current)));
                lastPacks = current;
            }
        }
        if (!sentVersion && connection.hasChannel(VersionC2SPayload.TYPE)) {
            ClientPacketDistributor.sendToServer(new VersionC2SPayload(NoClientID.version));
            sentVersion = true;
            NoClientID.LOGGER.debug("Sent ClientID version {}", NoClientID.version);
        }
    }
}
