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
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.client.event.ClientTickEvent;

import java.util.List;

@EventBusSubscriber(modid = NoClientID.MODID, value = Dist.CLIENT)
public class ClientEventHandler {

    public static boolean isConnectedToServer = false;
    private static List<String> lastPacks = List.of();

    @SubscribeEvent
    public static void onJoin(ClientPlayerNetworkEvent.LoggingIn event) {
        isConnectedToServer = true;

        String uuid = Minecraft.getInstance().getUser().getProfileId().toString();
        ClientPacketDistributor.sendToServer(new ModCheckC2SPayload(uuid));

        String mods = String.join(",", ListerUtil.getMods());
        ClientPacketDistributor.sendToServer(new ModListC2SPayload(mods));

        lastPacks = ListerUtil.getEnabledPacks();
        ClientPacketDistributor.sendToServer(new PackListC2SPayload(String.join(",", lastPacks)));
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
                ClientPacketDistributor.sendToServer(new PackListC2SPayload(String.join(",", current)));
            }
        }
    }
}
