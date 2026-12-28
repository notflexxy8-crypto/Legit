package com.lwkvo1d.legit;

import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public enum Module {
    FPS("FPS", 5, 5, () -> Minecraft.getInstance().getFps() + " FPS"),
    COORDS("Coordinates", 5, 22, () -> {
        var p = Minecraft.getInstance().player;
        return p == null ? "XYZ 0 64 0"
                : "XYZ " + p.getBlockX() + " " + p.getBlockY() + " " + p.getBlockZ();
    });

    public final String title;
    public final int defaultX, defaultY;
    private final Supplier<String> text;

    Module(String title, int x, int y, Supplier<String> text) {
        this.title = title;
        this.defaultX = x;
        this.defaultY = y;
        this.text = text;
    }

    public int width() {
        return Minecraft.getInstance().font.width(text.get()) + 8;
    }

    public int height() {
        return 15;
    }

    public void draw(GuiGraphics g) {
        Config.Entry e = Config.get(this);
        int x = Math.max(0, Math.min(e.x, g.guiWidth() - width()));
        int y = Math.max(0, Math.min(e.y, g.guiHeight() - height()));
        g.fill(x, y, x + width(), y + height(), 0x90000000);
        g.fill(x, y, x + 2, y + height(), 0xFFE0242F);
        g.drawString(Minecraft.getInstance().font, text.get(), x + 5, y + 4, 0xFFFFFFFF, true);
    }
}
