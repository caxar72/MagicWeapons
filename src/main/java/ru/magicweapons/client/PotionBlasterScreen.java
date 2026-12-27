package ru.magicweapons.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Colors;
import ru.magicweapons.PotionBlasterScreenHandler;

public final class PotionBlasterScreen extends HandledScreen<PotionBlasterScreenHandler> {
    private static final int PANEL = 0xF0181028;
    private static final int INNER = 0xFF241936;
    private static final int PURPLE = 0xFFB66BFF;
    private static final int GOLD = 0xFFFFD477;

    public PotionBlasterScreen(PotionBlasterScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 230;
        this.backgroundHeight = 242;
        this.playerInventoryTitleX = 26;
        this.playerInventoryTitleY = 132;
        this.titleX = 12;
        this.titleY = 10;
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int x = (width - backgroundWidth) / 2;
        int y = (height - backgroundHeight) / 2;
        context.fill(x - 2, y - 2, x + backgroundWidth + 2, y + backgroundHeight + 2, 0xFF090610);
        context.fill(x, y, x + backgroundWidth, y + backgroundHeight, PURPLE);
        context.fill(x + 2, y + 2, x + backgroundWidth - 2, y + backgroundHeight - 2, PANEL);
        context.fill(x + 5, y + 5, x + backgroundWidth - 5, y + 49, INNER);
        context.fill(x + 7, y + 7, x + backgroundWidth - 7, y + 47, 0xFF302044);
        context.drawText(textRenderer, "ЗЕЛЬЕМЁТ", x + 15, y + 12, GOLD, false);
        context.drawText(textRenderer, "МАГИЧЕСКАЯ ЗАРЯДКА", x + 15, y + 29, PURPLE, false);

        context.fill(x + 10, y + 55, x + 220, y + 111, INNER);
        context.drawText(textRenderer, "ЗЕЛЬЕ", x + 49, y + 59, 0xFFEDE5FF, false);
        context.drawText(textRenderer, "+", x + 101, y + 78, PURPLE, false);
        context.drawText(textRenderer, "РЕДСТОУН", x + 142, y + 59, 0xFFFF7777, false);
        slotFrame(context, x + 48, y + 72);
        slotFrame(context, x + 108, y + 72);

        context.fill(x + 10, y + 114, x + 220, y + 128, 0xFF171020);
        String status = handler.isLoaded() ? "ЗАРЯЖЕН — ГОТОВ К ВЫСТРЕЛУ" : "НЕ ЗАРЯЖЕН — ВСТАВЬТЕ ЗЕЛЬЕ + РЕДСТОУН";
        int statusColor = handler.isLoaded() ? 0xFF8CFF9A : 0xFFFFB0B0;
        context.drawText(textRenderer, status, x + 14, y + 117, statusColor, false);
        context.drawText(textRenderer, "ИНВЕНТАРЬ", x + 26, y + 132, GOLD, false);

        // Framed inventory cells; vanilla draws the item icons and slot contents above this layer.
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) slotFrame(context, x + 26 + col * 18, y + 145 + row * 18);
        }
        for (int col = 0; col < 9; col++) slotFrame(context, x + 26 + col * 18, y + 203);
        context.drawText(textRenderer, "SHIFT + ПКМ — выстрел", x + 13, y + 222, 0xFFD8C9F0, false);
        context.drawText(textRenderer, "Z — прицел  |  [ ] — масштаб", x + 13, y + 232, 0xFFB88BFF, false);
    }

    private void slotFrame(DrawContext context, int x, int y) {
        context.fill(x - 1, y - 1, x + 17, y + 17, 0xFF08060D);
        context.fill(x, y, x + 16, y + 16, 0xFF827394);
        context.fill(x + 1, y + 1, x + 15, y + 15, 0xFF30283A);
    }

    @Override
    protected void drawForeground(DrawContext context, int mouseX, int mouseY) {
        // All labels are drawn in the custom purple panel background.
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}
