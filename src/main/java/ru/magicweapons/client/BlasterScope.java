package ru.magicweapons.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import ru.magicweapons.MagicWeapons;

/** Client-side state for the adjustable spyglass-style blaster sight. */
public final class BlasterScope {
    private static boolean enabled;
    private static int zoom = 3;

    private BlasterScope() {}

    public static boolean isEnabled() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.currentScreen != null) return false;
        ItemStack main = client.player.getMainHandStack();
        ItemStack off = client.player.getOffHandStack();
        boolean holding = main.isOf(MagicWeapons.POTION_BLASTER) || off.isOf(MagicWeapons.POTION_BLASTER);
        if (!holding) enabled = false;
        return enabled && holding;
    }

    public static void toggle() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;
        ItemStack main = client.player.getMainHandStack();
        ItemStack off = client.player.getOffHandStack();
        if (main.isOf(MagicWeapons.POTION_BLASTER) || off.isOf(MagicWeapons.POTION_BLASTER)) {
            enabled = !enabled;
        } else {
            enabled = false;
        }
    }
    public static void disable() { enabled = false; }
    public static void zoomIn() { zoom = Math.min(8, zoom + 1); }
    public static void zoomOut() { zoom = Math.max(2, zoom - 1); }
    public static int getZoom() { return zoom; }
    public static float getFovMultiplier() { return 1.0F / zoom; }
}
