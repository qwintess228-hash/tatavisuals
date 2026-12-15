package com.tatavisuals.gui;

import net.minecraft.client.gui.DrawContext;

import java.awt.Color;

public final class ColorPicker {
    private ColorPicker() {
    }

    public static void render(DrawContext context, int x, int y, int width, int height, int rgb, int mouseX, int mouseY) {
        float[] hsb = Color.RGBtoHSB((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255, null);
        int cells = 24;
        int cw = Math.max(1, width / cells);
        int ch = Math.max(1, height / cells);
        for (int ix = 0; ix < cells; ix++) {
            for (int iy = 0; iy < cells; iy++) {
                float sat = ix / (float) (cells - 1);
                float val = 1.0f - iy / (float) (cells - 1);
                int color = 0xFF000000 | (Color.HSBtoRGB(hsb[0], sat, val) & 0xFFFFFF);
                context.fill(x + ix * cw, y + iy * ch, x + (ix + 1) * cw, y + (iy + 1) * ch, color);
            }
        }
        context.drawBorder(x - 1, y - 1, width + 2, height + 2, 0xFF2A2A36);
        int hueY = y + height + 7;
        int segments = 48;
        int sw = Math.max(1, width / segments);
        for (int i = 0; i < segments; i++) {
            int color = 0xFF000000 | (Color.HSBtoRGB(i / (float) segments, 1.0f, 1.0f) & 0xFFFFFF);
            context.fill(x + i * sw, hueY, x + (i + 1) * sw + 1, hueY + 6, color);
        }
        context.drawBorder(x - 1, hueY - 1, width + 2, 8, 0xFF2A2A36);
        int sx = x + (int) (hsb[1] * width);
        int sy = y + (int) ((1.0f - hsb[2]) * height);
        context.drawBorder(sx - 2, sy - 2, 5, 5, 0xFFFFFFFF);
        int hx = x + (int) (hsb[0] * width);
        context.drawBorder(hx - 1, hueY - 2, 3, 10, 0xFFFFFFFF);
    }

    public static int click(int x, int y, int width, int height, int rgb, double mouseX, double mouseY) {
        float[] hsb = Color.RGBtoHSB((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255, null);
        if (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height) {
            float sat = (float) ((mouseX - x) / width);
            float val = 1.0f - (float) ((mouseY - y) / height);
            return Color.HSBtoRGB(hsb[0], Math.max(0, Math.min(1, sat)), Math.max(0, Math.min(1, val))) & 0xFFFFFF;
        }
        int hueY = y + height + 7;
        if (mouseX >= x && mouseX <= x + width && mouseY >= hueY && mouseY <= hueY + 6) {
            float hue = (float) ((mouseX - x) / width);
            return Color.HSBtoRGB(hue, hsb[1], hsb[2]) & 0xFFFFFF;
        }
        return rgb;
    }
}
