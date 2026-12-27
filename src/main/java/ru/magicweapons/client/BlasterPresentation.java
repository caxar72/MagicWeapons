package ru.magicweapons.client;

import net.minecraft.client.MinecraftClient;
import ru.magicweapons.PotionBlasterScreenHandler;

/** Smooth camera push-in/pull-back around the blaster charging interface. */
public final class BlasterPresentation {
    private static float progress;
    private static boolean wasOpen;

    private BlasterPresentation() {}

    public static void tick(MinecraftClient client) {
        boolean open = client.currentScreen instanceof net.minecraft.client.gui.screen.ingame.HandledScreen<?> screen
                && screen.getScreenHandler() instanceof PotionBlasterScreenHandler;
        wasOpen = open;
        float target = open ? 1.0F : 0.0F;
        progress += (target - progress) * 0.22F;
        if (Math.abs(target - progress) < 0.003F) progress = target;
    }

    public static float getProgress() { return progress; }
    public static float getFovMultiplier() {
        // Gentle cinematic push-in; never as strong as the scope zoom.
        return 1.0F - 0.12F * progress;
    }
}
