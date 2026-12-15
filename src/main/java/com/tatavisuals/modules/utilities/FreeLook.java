package com.tatavisuals.modules.utilities;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public class FreeLook extends Module {
    private static boolean active;
    private static float yaw;
    private static float pitch;

    public FreeLook() {
        super("FreeLook", "Hold Left Alt to orbit the camera 360 degrees", Category.UTILITIES);
    }

    @Override
    public void onEnable() {
        active = false;
    }

    @Override
    public void onDisable() {
        active = false;
    }

    @Override
    public void tick() {
        boolean pressed = InputUtil.isKeyPressed(TataVisualsClient.mc.getWindow().getHandle(), GLFW.GLFW_KEY_LEFT_ALT);
        if (pressed && !active && TataVisualsClient.mc.player != null) {
            yaw = TataVisualsClient.mc.player.getYaw();
            pitch = TataVisualsClient.mc.player.getPitch();
        }
        active = pressed;
    }

    public static boolean isActive() {
        return active;
    }

    public static void rotate(double deltaX, double deltaY) {
        yaw += (float) deltaX * 0.15f;
        pitch = MathHelper.clamp(pitch + (float) deltaY * 0.15f, -90.0f, 90.0f);
    }

    public static void apply(net.minecraft.client.render.Camera camera) {
        if (active) {
            camera.setRotation(yaw, pitch);
        }
    }
}
