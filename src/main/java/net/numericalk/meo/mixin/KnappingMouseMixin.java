package net.numericalk.meo.mixin;

import net.minecraft.client.MouseHandler;
import net.numericalk.meo.client.screen.MEOKnappingGUI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public class KnappingMouseMixin {
    @Inject(method = "onMove", at = @At("HEAD"), cancellable = true)
    private void morsEstOptio$lockCamera(long window, double x, double y, CallbackInfo callbackInfo) {
        if (MEOKnappingGUI.visible) callbackInfo.cancel();
    }
}
