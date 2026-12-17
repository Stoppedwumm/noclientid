package net.stoppedwumm.noclientid.mixin;

import net.minecraft.client.gui.components.DebugScreenOverlay;
import net.stoppedwumm.noclientid.NoClientID;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DebugScreenOverlay.class)
abstract class DebugOverlayMixin {
    @Inject(method = {"toggleNetworkCharts", "toggleFpsCharts", "toggleProfilerChart"},
            at = @At("HEAD"), cancellable = true)
    private void respectServerChartPolicy(CallbackInfo ci) {
        if (NoClientID.chartsDisabled) ci.cancel();
    }
}
