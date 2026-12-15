package com.tatavisuals;

import com.tatavisuals.gui.ClickGui;
import com.tatavisuals.module.Module;
import com.tatavisuals.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TataVisualsClient implements ClientModInitializer {
    public static final String MOD_ID = "tatavisuals";
    public static final Logger LOGGER = LoggerFactory.getLogger("Tata Visuals");
    public static final MinecraftClient mc = MinecraftClient.getInstance();
    public static ModuleManager modules;
    private static KeyBinding menuKey;

    @Override
    public void onInitializeClient() {
        modules = new ModuleManager();
        com.tatavisuals.util.Events.register();

        menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.tatavisuals.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.tatavisuals"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (menuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGui());
                }
            }
            if (client.currentScreen == null) {
                modules.tick();
            }
        });

        LOGGER.info("Tata Visuals 1.21.4 initialized");
    }

    public static <T extends Module> T getModule(Class<T> type) {
        return modules.get(type);
    }
}
