package com.lwkvo1d.legit;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class MenuScreen extends Screen {
    private static final int W = 200, ROW = 24;

    public MenuScreen() {
        super(Component.literal("Legit Client"));
    }

    private int left() { return (width - W) / 2; }
    private int top() { return (height - ROW * (Module.values().length + 2)) / 2; }

    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0, 0, width, height, 0x99000000);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        int x = left(), y = top();
        g.fill(x, y, x + W, y + ROW, 0xFFE0242F);
        g.drawCenteredString(font, title, width / 2, y + 8, 0xFFFFFFFF);
        for (Module m : Module.values()) {
            y += ROW;
            row(g, x, y, m.title, mouseX, mouseY);
            boolean on = Config.get(m).enabled;
            g.drawString(font, on ? "ON" : "OFF", x + W - 30, y + 8, on ? 0xFFFF4B55 : 0xFF888888, false);
        }
        row(g, x, y + ROW, "Edit HUD positions", mouseX, mouseY);
    }

    private void row(GuiGraphics g, int x, int y, String label, int mouseX, int mouseY) {
        boolean hover = mouseX >= x && mouseX < x + W && mouseY >= y && mouseY < y + ROW;
        g.fill(x, y, x + W, y + ROW, hover ? 0xF0331416 : 0xF0141414);
        g.drawString(font, label, x + 10, y + 8, 0xFFFFFFFF, false);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0 && event.x() >= left() && event.x() < left() + W) {
            int index = (int) Math.floor((event.y() - top()) / ROW) - 1;
            Module[] modules = Module.values();
            if (index >= 0 && index < modules.length) {
                Config.Entry e = Config.get(modules[index]);
                e.enabled = !e.enabled;
                Config.save();
                return true;
            }
            if (index == modules.length) {
                minecraft.setScreen(new EditHudScreen(this));
                return true;
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
