package com.sajda.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SajdaClickGui extends Screen {
    private static final int PURPLE = 0xFFB58CFF;
    private static final int PANEL = 0xF0181624;
    private static final int MUTED = 0xFFB8B2C8;

    public SajdaClickGui() {
        super(Component.literal("Sajda Client"));
    }

    @Override
    protected void init() {
        int panelWidth = 300;
        int left = (this.width - panelWidth) / 2;
        int top = Math.max(30, (this.height - 270) / 2);
        int buttonWidth = 132;
        int gap = 10;
        int x1 = left + 16;
        int x2 = x1 + buttonWidth + gap;
        int y = top + 58;

        addToggle("HUD", () -> Features.hud, v -> Features.hud = v, x1, y, buttonWidth);
        addToggle("FPS Counter", () -> Features.fps, v -> Features.fps = v, x2, y, buttonWidth);
        y += 34;
        addToggle("Coordinates", () -> Features.coordinates, v -> Features.coordinates = v, x1, y, buttonWidth);
        addToggle("Armor HUD", () -> Features.armor, v -> Features.armor = v, x2, y, buttonWidth);
        y += 34;
        addToggle("Target Info", () -> Features.targetInfo, v -> Features.targetInfo = v, x1, y, buttonWidth);
        addToggle("Custom Crosshair", () -> Features.customCrosshair, v -> Features.customCrosshair = v, x2, y, buttonWidth);
        y += 34;
        addToggle("Visible Entity Tags", () -> Features.visibleEntityTags, v -> Features.visibleEntityTags = v, x1, y, buttonWidth);
        addToggle("Hit Particles", () -> Features.particles, v -> Features.particles = v, x2, y, buttonWidth);

        addRenderableWidget(Button.builder(Component.literal("Done"), b -> onClose())
                .bounds(left + 16, top + 224, panelWidth - 32, 24).build());
    }

    private void addToggle(String name, java.util.function.BooleanSupplier getter,
                           java.util.function.Consumer<Boolean> setter, int x, int y, int w) {
        Button button = Button.builder(label(name, getter.getAsBoolean()), b -> {
            boolean next = !getter.getAsBoolean();
            setter.accept(next);
            b.setMessage(label(name, next));
        }).bounds(x, y, w, 25).build();
        addRenderableWidget(button);
    }

    private Component label(String name, boolean enabled) {
        return Component.literal(name + "  " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        int panelWidth = 300, panelHeight = 270;
        int left = (this.width - panelWidth) / 2;
        int top = Math.max(30, (this.height - panelHeight) / 2);
        graphics.fill(left, top, left + panelWidth, top + panelHeight, PANEL);
        graphics.fill(left, top, left + panelWidth, top + 3, PURPLE);
        graphics.drawString(this.font, "SAJDA CLIENT", left + 16, top + 16, PURPLE, false);
        graphics.drawString(this.font, "VISUALS  /  HUD  /  CLIENT SETTINGS", left + 16, top + 34, MUTED, false);
        super.render(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, "Right Shift  •  Toggle menu", this.width / 2, top + 252, MUTED);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
