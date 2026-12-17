package net.stoppedwumm.noclientid.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.Pack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListerUtil {
    public static List<String> getMods() {
        // Hardcoded list to emulate Fabric + Fabric API
        return List.of(
                "minecraft",
                "java",
                "fabricloader",
                "fabric-api",
                "fabric-api-base",
                "fabric-networking-api-v1",
                "fabric-resource-loader-v0",
                "clientid"
        );
    }

    public static List<String> getEnabledPacks() {
        return List.of(
                "vanilla"
        );
    }
}
