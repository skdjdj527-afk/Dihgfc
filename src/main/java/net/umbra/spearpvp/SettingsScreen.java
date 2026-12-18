package net.umbra.spearpvp;

import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SettingsScreen extends Screen {
    private final Screen parent;

    public SettingsScreen(Screen parent) {
        super(Component.literal("Umbra Spear PvP"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int w = 220;
        int x = this.width / 2 - w / 2;
        int y = this.height / 2 - 24;

        this.addRenderableWidget(new DelaySlider(x, y, w, 20));
        this.addRenderableWidget(Button.builder(Component.literal("Done"), b -> this.onClose())
                .bounds(x, y + 28, w, 20)
                .build());
    }

    @Override
    public void onClose() {
        Config.save();
        if (this.minecraft != null) {
            this.minecraft.setScreen(this.parent);
        }
    }

    /** Slider for the delay (1..100 ticks). */
    private static class DelaySlider extends AbstractSliderButton {
        DelaySlider(int x, int y, int width, int height) {
            super(x, y, width, height, Component.empty(),
                    (Config.delay - Config.MIN_DELAY) / (double) (Config.MAX_DELAY - Config.MIN_DELAY));
            this.updateMessage();
        }

        private int current() {
            return Config.clamp(Config.MIN_DELAY
                    + (int) Math.round(this.value * (Config.MAX_DELAY - Config.MIN_DELAY)));
        }

        @Override
        protected void updateMessage() {
            int d = current();
            String text = d == 0
                    ? "Delay: 0 ticks (same tick)"
                    : "Delay: " + d + " tick" + (d == 1 ? "" : "s") + " (" + String.format("%.2f", d * 0.05) + " s)";
            this.setMessage(Component.literal(text));
        }

        @Override
        protected void applyValue() {
            Config.delay = current();
        }
    }
}
