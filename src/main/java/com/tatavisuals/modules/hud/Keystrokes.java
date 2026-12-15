package com.tatavisuals.modules.hud;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public class Keystrokes extends Module {
    public Keystrokes() {
        super("Keystrokes", "Displays WASD, Space and mouse buttons", Category.HUD);
    }

    @Override
    public void renderHud(DrawContext context, float tickDelta) {
        int baseX = 12;
        int baseY = TataVisualsClient.mc.getWindow().getScaledHeight() - 102;
        drawKey(context, "W", baseX + 24, baseY, TataVisualsClient.mc.options.forwardKey.isPressed());
        drawKey(context, "A", baseX, baseY + 24, TataVisualsClient.mc.options.leftKey.isPressed());
        drawKey(context, "S", baseX + 24, baseY + 24, TataVisualsClient.mc.options.backKey.isPressed());
        drawKey(context, "D", baseX + 48, baseY + 24, TataVisualsClient.mc.options.rightKey.isPressed());
        drawKey(context, "SPACE", baseX, baseY + 48, TataVisualsClient.mc.options.jumpKey.isPressed());
        long handle = TataVisualsClient.mc.getWindow().getHandle();
        drawKey(context, "LMB", baseX + 50, baseY + 48, GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_LEFT) == GLFW.GLFW_PRESS);
        drawKey(context, "RMB", baseX + 77, baseY + 48, GLFW.glfwGetMouseButton(handle, GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS);
    }

    private void drawKey(DrawContext context, String label, int x, int y, boolean pressed) {
        int width = label.length() > 2 ? 25 : 22;
        context.fill(x, y, x + width, y + 20, pressed ? 0xFFE52BD6 : 0xB0101016);
        context.drawText(TataVisualsClient.mc.textRenderer, label, x + (width - TataVisualsClient.mc.textRenderer.getWidth(label)) / 2, y + 6, pressed ? 0xFF101016 : 0xFFE8E8F0, false);
    }
}
