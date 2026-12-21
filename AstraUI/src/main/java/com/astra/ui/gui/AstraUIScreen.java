package com.astra.ui.gui;

import com.astra.ui.config.AstraConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public final class AstraUIScreen extends Screen {
    private static final int PURPLE = 0xFF9B72F2;
    private static final int PANEL = 0xF0181925;
    private static final int PANEL_LIGHT = 0xFF222435;
    private static final int TEXT = 0xFFF2F0FA;
    private static final int MUTED = 0xFFAAA8BC;

    private final List<String> sections = List.of(
            "Overview", "HUD Editor", "Inventory", "Crosshair",
            "Chat", "Fonts", "Block GUI", "Profiles", "Settings"
    );
    private int selectedSection = 0;
    private int panelX;
    private int panelY;
    private int panelWidth = 640;
    private int panelHeight = 390;

    public AstraUIScreen() {
        super(Component.literal("AstraUI"));
    }

    @Override
    protected void init() {
        panelX = (width - panelWidth) / 2;
        panelY = (height - panelHeight) / 2;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        graphics.fill(0, 0, width, height, 0x99060910);
        graphics.fill(panelX, panelY, panelX + panelWidth, panelY + panelHeight, PANEL);
        graphics.fill(panelX, panelY, panelX + 174, panelY + panelHeight, 0xF0121420);
        graphics.fill(panelX, panelY, panelX + panelWidth, panelY + 2, PURPLE);

        graphics.drawString(font, "ASTRA", panelX + 22, panelY + 20, TEXT, false);
        graphics.drawString(font, "UI", panelX + 66, panelY + 20, PURPLE, false);
        graphics.drawString(font, "CLIENT INTERFACE STUDIO", panelX + 22, panelY + 36, MUTED, false);

        int navY = panelY + 68;
        for (int i = 0; i < sections.size(); i++) {
            int y = navY + i * 31;
            boolean selected = i == selectedSection;
            if (selected) {
                graphics.fill(panelX + 12, y - 5, panelX + 162, y + 20, 0xFF302744);
                graphics.fill(panelX + 12, y - 5, panelX + 15, y + 20, PURPLE);
            }
            graphics.drawString(font, sections.get(i), panelX + 25, y + 2,
                    selected ? TEXT : MUTED, false);
        }

        int contentX = panelX + 198;
        graphics.drawString(font, sections.get(selectedSection), contentX, panelY + 26, TEXT, false);
        graphics.drawString(font, "Customize your Minecraft interface.", contentX, panelY + 44, MUTED, false);
        graphics.fill(contentX, panelY + 63, panelX + panelWidth - 22, panelY + 64, 0x553F4054);

        if (selectedSection == 0) {
            drawOverview(graphics, contentX);
        } else if (selectedSection == 1) {
            drawHudEditor(graphics, contentX);
        } else {
            drawComingSoon(graphics, contentX);
        }

        graphics.drawString(font, "AstraUI 0.1.0  •  Right Shift to open",
                panelX + 190, panelY + panelHeight - 22, MUTED, false);
        super.render(graphics, mouseX, mouseY, delta);
    }

    private void drawOverview(GuiGraphics g, int x) {
        card(g, x, panelY + 82, 190, 82, "HUD EDITOR", "Position, scale and visibility");
        card(g, x + 204, panelY + 82, 190, 82, "PROFILES", "Save and switch layouts");
        g.drawString(font, "QUICK SETTINGS", x, panelY + 190, TEXT, false);
        drawSetting(g, x, panelY + 214, "Interface scale", String.format("%.0f%%", AstraConfig.data.uiScale * 100));
        drawSetting(g, x, panelY + 250, "Interface opacity", String.format("%.0f%%", AstraConfig.data.opacity * 100));
        g.drawString(font, "Click the values below to adjust them.", x, panelY + 292, MUTED, false);
        g.drawString(font, "Profile: " + AstraConfig.data.activeProfile, x, panelY + 322, PURPLE, false);
    }

    private void drawHudEditor(GuiGraphics g, int x) {
        g.drawString(font, "HUD ELEMENTS", x, panelY + 86, TEXT, false);
        String[] names = {"Health", "Armor", "Hunger", "Experience"};
        AstraConfig.HudElementData[] elements = {
                AstraConfig.data.health, AstraConfig.data.armor,
                AstraConfig.data.hunger, AstraConfig.data.experience
        };
        for (int i = 0; i < names.length; i++) {
            int y = panelY + 116 + i * 43;
            g.fill(x, y - 7, panelX + panelWidth - 24, y + 24, PANEL_LIGHT);
            g.drawString(font, names[i], x + 12, y + 3, TEXT, false);
            g.drawString(font, elements[i].visible ? "VISIBLE" : "HIDDEN",
                    panelX + panelWidth - 130, y + 3, elements[i].visible ? PURPLE : MUTED, false);
        }
        g.drawString(font, "HUD drag-and-drop canvas is the next implementation milestone.",
                x, panelY + 310, MUTED, false);
    }

    private void drawComingSoon(GuiGraphics g, int x) {
        g.fill(x, panelY + 90, panelX + panelWidth - 24, panelY + 300, PANEL_LIGHT);
        g.drawString(font, "MODULE SCAFFOLD READY", x + 18, panelY + 116, PURPLE, false);
        g.drawString(font, "This editor module will be implemented in the next build.",
                x + 18, panelY + 144, TEXT, false);
        g.drawString(font, "Settings are stored locally in config/astraui/config.json.",
                x + 18, panelY + 170, MUTED, false);
    }

    private void card(GuiGraphics g, int x, int y, int w, int h, String title, String subtitle) {
        g.fill(x, y, x + w, y + h, PANEL_LIGHT);
        g.fill(x, y, x + 3, y + h, PURPLE);
        g.drawString(font, title, x + 13, y + 17, TEXT, false);
        g.drawString(font, subtitle, x + 13, y + 42, MUTED, false);
    }

    private void drawSetting(GuiGraphics g, int x, int y, String name, String value) {
        g.drawString(font, name, x, y, TEXT, false);
        g.drawString(font, value, x + 260, y, PURPLE, false);
        g.drawString(font, "−", x + 330, y, TEXT, false);
        g.drawString(font, "+", x + 365, y, TEXT, false);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        int navY = panelY + 68;
        for (int i = 0; i < sections.size(); i++) {
            int y = navY + i * 31;
            if (mouseX >= panelX + 12 && mouseX <= panelX + 162
                    && mouseY >= y - 5 && mouseY <= y + 20) {
                selectedSection = i;
                return true;
            }
        }

        int contentX = panelX + 198;
        if (selectedSection == 0) {
            if (mouseY >= panelY + 210 && mouseY <= panelY + 232) {
                if (mouseX >= contentX + 320) AstraConfig.data.uiScale = Math.min(2.0f, AstraConfig.data.uiScale + 0.05f);
                else if (mouseX >= contentX + 250) AstraConfig.data.uiScale = Math.max(0.5f, AstraConfig.data.uiScale - 0.05f);
                AstraConfig.save();
                return true;
            }
            if (mouseY >= panelY + 246 && mouseY <= panelY + 268) {
                if (mouseX >= contentX + 320) AstraConfig.data.opacity = Math.min(1.0f, AstraConfig.data.opacity + 0.05f);
                else if (mouseX >= contentX + 250) AstraConfig.data.opacity = Math.max(0.1f, AstraConfig.data.opacity - 0.05f);
                AstraConfig.save();
                return true;
            }
        }

        if (selectedSection == 1) {
            AstraConfig.HudElementData[] elements = {
                    AstraConfig.data.health, AstraConfig.data.armor,
                    AstraConfig.data.hunger, AstraConfig.data.experience
            };
            for (int i = 0; i < elements.length; i++) {
                int y = panelY + 109 + i * 43;
                if (mouseY >= y && mouseY <= y + 31) {
                    elements[i].visible = !elements[i].visible;
                    AstraConfig.save();
                    return true;
                }
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
