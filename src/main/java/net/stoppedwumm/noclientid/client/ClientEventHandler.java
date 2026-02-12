package net.stoppedwumm.noclientid.client;

import net.stoppedwumm.noclientid.NoClientID;
import net.stoppedwumm.noclientid.records.ModCheckC2SPayload;
import net.stoppedwumm.noclientid.records.ModListC2SPayload;
import net.stoppedwumm.noclientid.records.PackListC2SPayload;
import net.stoppedwumm.noclientid.client.util.ListerUtil;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.client.event.ClientTickEvent;

import java.util.List;

@EventBusSubscriber(modid = NoClientID.MODID, value = Dist.CLIENT)
public class ClientEventHandler {

    public static boolean isConnectedToServer = false;
    private static List<String> lastPacks = List.of();

    @SubscribeEvent
    public static void onJoin(ClientPlayerNetworkEvent.LoggingIn event) {
        isConnectedToServer = true;

        // Use Minecraft.getInstance().getUser() for 1.21.1
        String uuid = Minecraft.getInstance().getUser().getProfileId().toString();
        PacketDistributor.sendToServer(new ModCheckC2SPayload(uuid));

        String mods = String.join(",", ListerUtil.getMods());
        PacketDistributor.sendToServer(new ModListC2SPayload(mods));

        lastPacks = ListerUtil.getEnabledPacks();
        PacketDistributor.sendToServer(new PackListC2SPayload(String.join(",", lastPacks)));
    }

    @SubscribeEvent
    public static void onLeave(ClientPlayerNetworkEvent.LoggingOut event) {
        isConnectedToServer = false;
    }

    // This replaces the ResourcePackWatcher from Fabric to detect pack changes
    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        if (isConnectedToServer && Minecraft.getInstance().level != null) {
            List<String> current = ListerUtil.getEnabledPacks();
            if (!current.equals(lastPacks)) {
                lastPacks = current;
                PacketDistributor.sendToServer(new PackListC2SPayload(String.join(",", current)));
            }
        }
    }
}