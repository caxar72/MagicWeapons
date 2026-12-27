package ru.magicweapons.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.magicweapons.MagicWeapons;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    /** Prevents normal melee attacks whenever the Potion Blaster is in either hand. */
    @Inject(method = "attack", at = @At("HEAD"), cancellable = true)
    private void magicweapons$disableMeleeWhileBlasterHeld(Entity target, CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity) (Object) this;
        ItemStack mainHand = player.getMainHandStack();
        ItemStack offHand = player.getOffHandStack();
        if (mainHand.isOf(MagicWeapons.POTION_BLASTER)
                || offHand.isOf(MagicWeapons.POTION_BLASTER)) {
            ci.cancel();
        }
    }
}
