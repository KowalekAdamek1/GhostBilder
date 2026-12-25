package pl.ghostbuilder;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import pl.ghostbuilder.config.ModConfig;

public class ModernBuilderScreen extends Screen {
    private final ModConfig config;
    private final Runnable toggleBot;

    public ModernBuilderScreen(ModConfig config, Runnable toggleBot) {
        super(Text.literal("GhostBuilder"));
        this.config = config;
        this.toggleBot = toggleBot;
    }

    @Override
    protected void init() {
        int panelW = 300;
        int panelH = 190;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Bot: START / STOP"),
            b -> toggleBot.run()
        ).dimensions(left + 16, top + 36, 130, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Easy Place: " + (config.useEasyPlaceIfPresent ? "AUTO" : "OFF")),
            b -> {
                config.useEasyPlaceIfPresent = !config.useEasyPlaceIfPresent;
                b.setMessage(Text.literal("Easy Place: " + (config.useEasyPlaceIfPresent ? "AUTO" : "OFF")));
            }
        ).dimensions(left + 154, top + 36, 130, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Shulker Extract: " + (config.autoExtractFromShulker ? "ON" : "OFF")),
            b -> {
                config.autoExtractFromShulker = !config.autoExtractFromShulker;
                b.setMessage(Text.literal("Shulker Extract: " + (config.autoExtractFromShulker ? "ON" : "OFF")));
            }
        ).dimensions(left + 16, top + 64, 268, 20).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Auto-ESC przy braku podniesienia: " + (config.pauseOnFailedPickup ? "ON" : "OFF")),
            b -> {
                config.pauseOnFailedPickup = !config.pauseOnFailedPickup;
                b.setMessage(Text.literal("Auto-ESC przy braku podniesienia: " + (config.pauseOnFailedPickup ? "ON" : "OFF")));
            }
        ).dimensions(left + 16, top + 92, 268, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int panelW = 300;
        int panelH = 190;
        int left = (this.width - panelW) / 2;
        int top = (this.height - panelH) / 2;

        context.fill(0, 0, this.width, this.height, 0x88000000);
        context.fill(left, top, left + panelW, top + panelH, 0xE6141821);
        context.drawBorder(left, top, panelW, panelH, 0xFF3B82F6);
        context.drawTextWithShadow(this.textRenderer, "GhostBuilder • Schematy & Shulker", left + 16, top + 14, 0xFFFFFF);

        super.render(context, mouseX, mouseY, delta);
    }
}
