package com.tatavisuals.modules.utilities;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class Zoom extends Module {
    private int originalFov = 70;
    private boolean zooming;
    private double currentFov;

    public Zoom() {
        super("Zoom", "Smooth zoom while holding C", Category.UTILITIES);
    }

    @Override
    public void onEnable() {
        originalFov = TataVisualsClient.mc.options.getFov().getValue();
        currentFov = originalFov;
    }

    @Override
    public void onDisable() {
        TataVisualsClient.mc.options.getFov().setValue(originalFov);
        zooming = false;
    }

    @Override
    public void tick() {
        boolean pressed = InputUtil.isKeyPressed(TataVisualsClient.mc.getWindow().getHandle(), GLFW.GLFW_KEY_C);
        if (pressed && !zooming) {
            originalFov = TataVisualsClient.mc.options.getFov().getValue();
            currentFov = originalFov;
        }
        zooming = pressed;
        double target = pressed ? 18.0 : originalFov;
        currentFov += (target - currentFov) * 0.28;
        TataVisualsClient.mc.options.getFov().setValue((int) Math.round(currentFov));
    }
}
