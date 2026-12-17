package net.stoppedwumm.noclientid;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.stoppedwumm.noclientid.records.VersionC2SPayload;
import net.stoppedwumm.noclientid.records.ChartsS2CPayload;
import net.stoppedwumm.noclientid.records.ModCheckC2SPayload;
import net.stoppedwumm.noclientid.records.ModListC2SPayload;
import net.stoppedwumm.noclientid.records.PackListC2SPayload;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(NoClientID.MODID)
public class NoClientID {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "noclientid";
    public static boolean chartsDisabled;
    public static String version;
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public NoClientID(IEventBus modEventBus, ModContainer modContainer) {
        version = modContainer.getModInfo().getVersion().toString();
        modEventBus.addListener(this::registerPayloads);
    }

    private void registerPayloads(final RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1").optional();
        registrar.playToServer(ModCheckC2SPayload.TYPE, ModCheckC2SPayload.STREAM_CODEC, (p, c) -> {});
        registrar.playToServer(ModListC2SPayload.TYPE, ModListC2SPayload.STREAM_CODEC, (p, c) -> {});
        registrar.playToServer(PackListC2SPayload.TYPE, PackListC2SPayload.STREAM_CODEC, (p, c) -> {});
        registrar.playToServer(VersionC2SPayload.TYPE, VersionC2SPayload.STREAM_CODEC, (p, c) -> {});
        registrar.playToClient(ChartsS2CPayload.TYPE, ChartsS2CPayload.STREAM_CODEC, (p, c) -> chartsDisabled = p.disabled());
    }
}
