package com.tatavisuals.gui;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.settings.Setting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class ClickGui extends Screen {
    private static final int PANEL_WIDTH = 540;
    private static final int PANEL_HEIGHT = 380;
    private int panelX = 60;
    private int panelY = 40;
    private int dragX;
    private int dragY;
    private boolean dragging;
    private Category selected = Category.VISUALS;
    private double scroll;

    public ClickGui() {
        super(Text.literal("Tata Visuals"));
    }

    @Override
    protected void init() {
        panelX = Math.max(8, (width - PANEL_WIDTH) / 2);
        panelY = Math.max(8, (height - PANEL_HEIGHT) / 2);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, width, height, 0x66000000);
        context.fill(panelX - 4, panelY - 4, panelX + PANEL_WIDTH + 4, panelY + PANEL_HEIGHT + 4, 0x50000000);
        context.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + PANEL_HEIGHT, 0xF20D0D12);
        context.fill(panelX, panelY, panelX + PANEL_WIDTH, panelY + 38, 0xFF08080C);
        context.fill(panelX, panelY + 36, panelX + PANEL_WIDTH, panelY + 38, 0xFFE52BD6);
        context.drawText(textRenderer, "TATA VISUALS 1.21.4", panelX + 14, panelY + 14, 0xFFFFFFFF, false);
        context.drawText(textRenderer, "Right Shift", panelX + PANEL_WIDTH - 76, panelY + 14, 0xFF77778A, false);

        int tabX = panelX + 12;
        for (Category category : Category.values()) {
            int tabWidth = textRenderer.getWidth(category.title) + 24;
            boolean active = selected == category;
            context.fill(tabX, panelY + 45, tabX + tabWidth, panelY + 67, active ? 0xFF22222D : 0xFF14141B);
            if (active) context.fill(tabX, panelY + 65, tabX + tabWidth, panelY + 67, 0xFF00E5FF);
            context.drawText(textRenderer, category.title, tabX + 12, panelY + 52, active ? 0xFFFFFFFF : 0xFF85859A, false);
            tabX += tabWidth + 6;
        }

        context.enableScissor(panelX + 1, panelY + 72, panelX + PANEL_WIDTH - 1, panelY + PANEL_HEIGHT - 4);
        drawModules(context, mouseX, mouseY);
        context.disableScissor();
    }

    private void drawModules(DrawContext context, int mouseX, int mouseY) {
        List<Module> modules = TataVisualsClient.modules.byCategory(selected);
        int colWidth = 250;
        int x = panelX + 14;
        int rowY = panelY + 80 - (int) scroll;
        for (int i = 0; i < modules.size(); i += 2) {
            int pairHeight = 0;
            for (int col = 0; col < 2 && i + col < modules.size(); col++) {
                Module module = modules.get(i + col);
                int cx = x + col * (colWidth + 12);
                int height = moduleHeight(module);
                pairHeight = Math.max(pairHeight, height);
                int accent = module.isEnabled() ? 0xFFE52BD6 : 0xFF282833;
                context.fill(cx, rowY, cx + colWidth, rowY + height, 0xFF15151C);
                context.fill(cx, rowY, cx + 2, rowY + height, accent);
                context.drawText(textRenderer, module.name, cx + 10, rowY + 8, module.isEnabled() ? 0xFFFFFFFF : 0xFFB0B0C0, false);
                context.drawText(textRenderer, module.description, cx + 10, rowY + 20, 0xFF66667A, false);
                drawSwitch(context, cx + colWidth - 42, rowY + 9, module);
                if (module.expanded) drawSettings(context, module, cx + 8, rowY + 34, colWidth - 16, mouseX, mouseY);
            }
            rowY += pairHeight + 8;
        }
    }

    private int moduleHeight(Module module) {
        if (!module.expanded) return 34;
        int height = 42;
        for (Setting<?> setting : module.settings) {
            if (setting instanceof Setting.ColorSetting) height += 84;
            else height += 25;
        }
        return height;
    }

    private void drawSwitch(DrawContext context, int x, int y, Module module) {
        int bg = module.toggleProgress > 0.5f ? 0xFFE52BD6 : 0xFF292934;
        context.fill(x, y, x + 30, y + 14, bg);
        int knobX = x + 2 + (int) (module.toggleProgress * 16);
        context.fill(knobX, y + 2, knobX + 10, y + 12, 0xFFFFFFFF);
    }

    private void drawSettings(DrawContext context, Module module, int x, int y, int width, int mouseX, int mouseY) {
        for (Setting<?> setting : module.settings) {
            if (setting instanceof Setting.Bool bool) {
                context.drawText(textRenderer, bool.name, x, y + 5, 0xFF9C9CB2, false);
                int bx = x + width - 26;
                context.fill(bx, y + 2, bx + 22, y + 14, bool.get() ? 0xFF00E5FF : 0xFF292934);
                int knob = bx + 2 + (bool.get() ? 10 : 0);
                context.fill(knob, y + 4, knob + 8, y + 12, 0xFFFFFFFF);
                y += 25;
            } else if (setting instanceof Setting.Number number) {
                context.drawText(textRenderer, number.name + "  " + String.format(java.util.Locale.ROOT, "%.2f", number.get()), x, y + 3, 0xFF9C9CB2, false);
                int sx = x + width - 110;
                context.fill(sx, y + 15, sx + 100, y + 19, 0xFF292934);
                context.fill(sx, y + 15, sx + (int) (100 * number.ratio()), y + 19, 0xFFFF3DF2);
                y += 25;
            } else if (setting instanceof Setting.Mode<?> mode) {
                context.drawText(textRenderer, mode.name + ": " + mode.get().name(), x, y + 5, 0xFF9C9CB2, false);
                context.fill(x + width - 58, y + 3, x + width, y + 18, 0xFF23232E);
                context.drawText(textRenderer, ">", x + width - 30, y + 7, 0xFF00E5FF, false);
                y += 25;
            } else if (setting instanceof Setting.ColorSetting color) {
                context.drawText(textRenderer, color.name, x, y + 3, 0xFF9C9CB2, false);
                context.fill(x + width - 28, y + 2, x + width, y + 16, 0xFF000000 | color.rgb());
                context.drawBorder(x + width - 29, y + 1, 30, 16, 0xFF3A3A48);
                ColorPicker.render(context, x, y + 23, width - 4, 48, color.rgb(), mouseX, mouseY);
                y += 84;
            }
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseY >= panelY && mouseY <= panelY + 34 && mouseX >= panelX && mouseX <= panelX + PANEL_WIDTH) {
            if (button == 0) {
                dragging = true;
                dragX = (int) mouseX - panelX;
                dragY = (int) mouseY - panelY;
            }
            return true;
        }

        int tabX = panelX + 12;
        for (Category category : Category.values()) {
            int tabWidth = textRenderer.getWidth(category.title) + 24;
            if (mouseX >= tabX && mouseX <= tabX + tabWidth && mouseY >= panelY + 45 && mouseY <= panelY + 67) {
                selected = category;
                scroll = 0;
                return true;
            }
            tabX += tabWidth + 6;
        }

        List<Module> modules = TataVisualsClient.modules.byCategory(selected);
        int startY = panelY + 80 - (int) scroll;
        int colWidth = 250;
        int rowY = startY;
        for (int i = 0; i < modules.size(); i += 2) {
            int pairHeight = 0;
            for (int col = 0; col < 2 && i + col < modules.size(); col++) {
                Module module = modules.get(i + col);
                int cx = panelX + 14 + col * (colWidth + 12);
                int height = moduleHeight(module);
                pairHeight = Math.max(pairHeight, height);
                if (mouseX >= cx && mouseX <= cx + colWidth && mouseY >= rowY && mouseY <= rowY + height) {
                    if (button == 1) {
                        module.expanded = !module.expanded;
                        return true;
                    }
                    if (mouseY <= rowY + 34) {
                        module.toggle();
                        return true;
                    }
                    if (module.expanded) {
                        int sy = rowY + 34;
                        for (Setting<?> setting : module.settings) {
                            if (setting instanceof Setting.Bool bool) {
                                if (mouseX > cx + colWidth - 32 && mouseY >= sy && mouseY <= sy + 20) {
                                    bool.toggle();
                                    return true;
                                }
                                sy += 25;
                            } else if (setting instanceof Setting.Number number) {
                                if (mouseY >= sy && mouseY <= sy + 20 && mouseX >= cx + 10) {
                                    number.setFromRatio((mouseX - (cx + colWidth - 118)) / 100.0);
                                    return true;
                                }
                                sy += 25;
                            } else if (setting instanceof Setting.Mode<?> mode) {
                                if (mouseY >= sy && mouseY <= sy + 20) {
                                    mode.cycle();
                                    return true;
                                }
                                sy += 25;
                            } else if (setting instanceof Setting.ColorSetting color) {
                                int newColor = ColorPicker.click(cx + 8, sy + 23, colWidth - 28, 48, color.rgb(), mouseX, mouseY);
                                if (newColor != color.rgb()) {
                                    color.set(newColor);
                                    return true;
                                }
                                sy += 84;
                            }
                        }
                    }
                    return true;
                }
            }
            rowY += pairHeight + 8;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (dragging) {
            panelX = (int) mouseX - dragX;
            panelY = (int) mouseY - dragY;
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        dragging = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int total = 0;
        for (Module module : TataVisualsClient.modules.byCategory(selected)) total += moduleHeight(module) + 8;
        total /= 2;
        scroll = Math.max(0, Math.min(Math.max(0, total - (PANEL_HEIGHT - 90)), scroll - verticalAmount * 24));
        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE) {
            close();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
