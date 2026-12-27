package com.sajda.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.Entity;

public final class SajdaHud {
    private static final int PANEL = 0xB9161422;
    private static final int ACCENT = 0xFFB58CFF;
    private static final int TEXT = 0xFFF4F0FF;

    private SajdaHud() {}

    public static void render(GuiGraphics g) {
        if (!Features.hud) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.options.hideGui) return;

        int x = 10, y = 10, width = 148;
        g.fill(x, y, x + width, y + 22, PANEL);
        g.fill(x, y, x + 3, y + 22, ACCENT);
        g.drawString(mc.font, "SAJDA CLIENT", x + 9, y + 7, ACCENT, false);

        int lineY = y + 28;
        int lines = (Features.fps ? 1 : 0) + (Features.coordinates ? 1 : 0)
                + (Features.armor ? 1 : 0) + (Features.targetInfo ? 1 : 0);
        if (lines == 0) return;
        g.fill(x, lineY, x + width, lineY + 5 + lines * 12, PANEL);
        int row = lineY + 5;
        if (Features.fps) {
            g.drawString(mc.font, "FPS  " + mc.getFps(), x + 8, row, TEXT, false);
            row += 12;
        }
        if (Features.coordinates) {
            String coords = String.format("XYZ  %.1f / %.1f / %.1f",
                    mc.player.getX(), mc.player.getY(), mc.player.getZ());
            g.drawString(mc.font, coords, x + 8, row, TEXT, false);
            row += 12;
        }
        if (Features.armor) {
            g.drawString(mc.font, "ARMOR  " + mc.player.getArmorValue(), x + 8, row, TEXT, false);
            row += 12;
        }
        if (Features.targetInfo) {
            Entity target = mc.crosshairPickEntity;
            String label = target == null ? "TARGET  —" : "TARGET  " + target.getName().getString();
            if (label.length() > 20) label = label.substring(0, 20);
            g.drawString(mc.font, label, x + 8, row, TEXT, false);
        }

        if (Features.customCrosshair) {
            int cx = g.guiWidth() / 2, cy = g.guiHeight() / 2;
            g.fill(cx - 5, cy, cx + 6, cy + 1, ACCENT);
            g.fill(cx, cy - 5, cx + 1, cy + 6, ACCENT);
        }
    }
}
