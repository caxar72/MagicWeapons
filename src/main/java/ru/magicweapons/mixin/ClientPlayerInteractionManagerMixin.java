package ru.magicweapons.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.magicweapons.MagicWeapons;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerMixin {
    @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true)
    private void magicweapons$blockMeleeWithBlaster(PlayerEntity player, Entity target, CallbackInfo ci) {
        if (player.getMainHandStack().isOf(MagicWeapons.POTION_BLASTER)
                || player.getOffHandStack().isOf(MagicWeapons.POTION_BLASTER)) {
            ci.cancel();
        }
    }
}
