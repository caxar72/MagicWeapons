package ru.magicweapons.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import ru.magicweapons.PotionBlasterScreenHandler;

public final class PotionBlasterScreen extends HandledScreen<PotionBlasterScreenHandler> {
    private static final Identifier TEXTURE = Identifier.of("minecraft", "textures/gui/container/generic_54.png");

    public PotionBlasterScreen(PotionBlasterScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 166;
        this.playerInventoryTitleY = 72;
        this.titleX = 8;
        this.titleY = 6;
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        int x = (width - backgroundWidth) / 2;
        int y = (height - backgroundHeight) / 2;
        context.fill(x, y, x + backgroundWidth, y + backgroundHeight, 0xFF29243D);
        context.fill(x + 2, y + 2, x + backgroundWidth - 2, y + backgroundHeight - 2, 0xFF77718D);
        context.fill(x + 5, y + 5, x + backgroundWidth - 5, y + 78, 0xFF39334F);
        context.drawText(textRenderer, "ЗАРЯДКА ЗЕЛЬЕМЁТА", x + 8, y + 8, 0xFFFFD86B, false);
        context.drawText(textRenderer, "Зелье", x + 48, y + 25, 0xFFFFFFFF, false);
        context.drawText(textRenderer, "Редстоун", x + 91, y + 25, 0xFFFF7777, false);
        context.drawText(textRenderer, "Вставь зелье + редстоун, закрой меню", x + 8, y + 62, 0xFFE6E0FF, false);
        context.drawText(textRenderer, "Shift + ПКМ — выстрел", x + 8, y + 151, 0xFFFFD86B, false);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        drawMouseoverTooltip(context, mouseX, mouseY);
    }
}
