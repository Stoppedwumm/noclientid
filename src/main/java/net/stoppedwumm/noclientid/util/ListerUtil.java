package net.stoppedwumm.noclientid.client.util;

import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.repository.Pack;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class ListerUtil {
    public static List<String> getMods() {
        return net.neoforged.fml.ModList.get().getMods().stream().map(mod -> mod.getModId()).toList();
    }

    public static List<String> getEnabledPacks() {
        Minecraft client = Minecraft.getInstance();
        if (client.getResourcePackRepository() == null) return new ArrayList<>();

        Collection<Pack> enabled = client.getResourcePackRepository().getSelectedPacks();
        List<String> list = new ArrayList<>();
        for (Pack profile : enabled) {
            var title = profile.getTitle();
            String literal = title == null ? "<unknown>" : title.tryCollapseToString();
            if (literal != null) list.add(literal);
        }
        return list;
    }
}
