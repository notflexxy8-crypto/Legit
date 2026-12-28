package com.lwkvo1d.legit;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;

public class EditHudScreen extends Screen {
    private final Screen parent;
    private Module dragging;
    private double offsetX, offsetY;

    public EditHudScreen(Screen parent) {
        super(Component.literal("Edit HUD"));
        this.parent = parent;
    }

    @Override
    public void renderBackground(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0, 0, width, height, 0x55000000);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        super.render(g, mouseX, mouseY, delta);
        g.drawCenteredString(font, "Drag to move. Press Esc to finish.", width / 2, height / 2, 0xFFFFFFFF);
        for (Module m : Module.values()) {
            if (Config.get(m).enabled) m.draw(g);
        }
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.button() == 0) {
            for (Module m : Module.values()) {
                Config.Entry e = Config.get(m);
                int x = Math.max(0, Math.min(e.x, width - m.width()));
                int y = Math.max(0, Math.min(e.y, height - m.height()));
                if (e.enabled && event.x() >= x && event.x() < x + m.width()
                        && event.y() >= y && event.y() < y + m.height()) {
                    dragging = m;
                    offsetX = event.x() - x;
                    offsetY = event.y() - y;
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dx, double dy) {
        if (dragging == null) return super.mouseDragged(event, dx, dy);
        Config.Entry e = Config.get(dragging);
        e.x = Math.max(0, Math.min((int) (event.x() - offsetX), width - dragging.width()));
        e.y = Math.max(0, Math.min((int) (event.y() - offsetY), height - dragging.height()));
        return true;
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        dragging = null;
        return super.mouseReleased(event);
    }

    @Override
    public void onClose() {
        Config.save();
        minecraft.setScreen(parent);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
