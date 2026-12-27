package ru.magicweapons.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import ru.magicweapons.MagicWeapons;

public final class MagicWeaponsClient implements ClientModInitializer {
    private static final KeyBinding.Category CATEGORY = KeyBinding.Category.create(
            Identifier.of(MagicWeapons.MOD_ID, "controls"));
    private static final KeyBinding SCOPE = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.magicweapons.scope", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_Z, CATEGORY));
    private static final KeyBinding ZOOM_IN = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.magicweapons.zoom_in", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_BRACKET, CATEGORY));
    private static final KeyBinding ZOOM_OUT = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.magicweapons.zoom_out", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_BRACKET, CATEGORY));

    @Override public void onInitializeClient() {
        net.minecraft.client.gui.screen.ingame.HandledScreens.register(MagicWeapons.POTION_BLASTER_SCREEN, PotionBlasterScreen::new);
        EntityRendererRegistry.register(MagicWeapons.POTION_BOLT, FlyingItemEntityRenderer::new);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            BlasterPresentation.tick(client);
            while (SCOPE.wasPressed()) {
                if (client.player != null) BlasterScope.toggle();
            }
            while (ZOOM_IN.wasPressed()) BlasterScope.zoomIn();
            while (ZOOM_OUT.wasPressed()) BlasterScope.zoomOut();
            if (client.player == null || client.currentScreen != null) BlasterScope.disable();
        });
        HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT,
                Identifier.of(MagicWeapons.MOD_ID, "blaster_scope"), MagicWeaponsClient::renderScope);
    }

    private static void renderScope(net.minecraft.client.gui.DrawContext graphics, net.minecraft.client.render.RenderTickCounter tickCounter) {
        if (!BlasterScope.isEnabled()) return;
        var client = net.minecraft.client.MinecraftClient.getInstance();
        int w = client.getWindow().getScaledWidth();
        int h = client.getWindow().getScaledHeight();
        int cx = w / 2;
        int cy = h / 2;
        int r = Math.min(w, h) / 2 - 18;
        int black = 0xE9000000;
        // Darken everything outside a circular spyglass aperture.
        for (int y = 0; y < h; y += 4) {
            int dy = y + 2 - cy;
            int half = Math.abs(dy) >= r ? 0 : (int) Math.sqrt(r * r - dy * dy);
            int left = cx - half;
            int right = cx + half;
            graphics.fill(0, y, Math.max(0, left), Math.min(h, y + 4), black);
            graphics.fill(Math.min(w, right), y, w, Math.min(h, y + 4), black);
        }
        int edge = 0xFFB88BFF;
        graphics.fill(cx - r, cy - r, cx + r, cy - r + 2, edge);
        graphics.fill(cx - r, cy + r - 2, cx + r, cy + r, edge);
        graphics.fill(cx - r, cy - r, cx - r + 2, cy + r, edge);
        graphics.fill(cx + r - 2, cy - r, cx + r, cy + r, edge);
        graphics.fill(cx - 1, cy - 17, cx + 1, cy + 18, 0xFFD8C8FF);
        graphics.fill(cx - 17, cy - 1, cx + 18, cy + 1, 0xFFD8C8FF);
        graphics.fill(cx - 3, cy - 3, cx + 3, cy + 3, 0xFFFFD477);
        graphics.drawText(client.textRenderer, "MAGIC SCOPE  x" + BlasterScope.getZoom(), cx - 48, cy + r + 8, 0xFFE6D5FF, true);
        graphics.drawText(client.textRenderer, "[ / ] ZOOM   Z CLOSE", cx - 47, cy + r + 20, 0xFFBBA6D8, true);
    }
}
