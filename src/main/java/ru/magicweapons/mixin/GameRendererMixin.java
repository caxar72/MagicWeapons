package ru.magicweapons.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.magicweapons.client.BlasterScope;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "getFov(Lnet/minecraft/client/render/Camera;FZ)F", at = @At("RETURN"), cancellable = true)
    private void magicweapons$applyBlasterZoom(Camera camera, float tickProgress, boolean changingFov,
                                               CallbackInfoReturnable<Float> cir) {
        float multiplier = ru.magicweapons.client.BlasterPresentation.getFovMultiplier();
        if (BlasterScope.isEnabled()) multiplier *= BlasterScope.getFovMultiplier();
        if (multiplier < 0.999F) {
            cir.setReturnValue(Math.max(8.0F, cir.getReturnValue() * multiplier));
        }
    }
}
