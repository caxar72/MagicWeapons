package ru.magicweapons.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.magicweapons.MagicWeapons;

/** Prevents the first-person arm swing while the potion blaster is held. */
@Mixin(LivingEntity.class)
public abstract class ClientPlayerSwingMixin {
    @Inject(method = "swingHand", at = @At("HEAD"), cancellable = true)
    private void magicweapons$cancelBlasterSwing(net.minecraft.util.Hand hand, CallbackInfo ci) {
        if ((Object) this instanceof ClientPlayerEntity player) {
            ItemStack main = player.getMainHandStack();
            ItemStack off = player.getOffHandStack();
            if (main.isOf(MagicWeapons.POTION_BLASTER) || off.isOf(MagicWeapons.POTION_BLASTER)) {
                ci.cancel();
            }
        }
    }
}
