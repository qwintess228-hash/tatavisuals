package com.tatavisuals.modules.world;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.settings.Setting;
import net.minecraft.client.gui.DrawContext;

public class CustomSky extends Module {
    public final Setting.ColorSetting skyColor = new Setting.ColorSetting("Sky Color", 0xFF1E27);

    public CustomSky() {
        super("CustomSky", "Recolors the sky and fog on your client", Category.WORLD);
        add(skyColor);
    }

    public static int activeColor() {
        CustomSky sky = TataVisualsClient.getModule(CustomSky.class);
        return sky != null && sky.isEnabled() ? sky.skyColor.rgb() : -1;
    }

    @Override
    public void renderHud(DrawContext context, float tickDelta) {
        int width = TataVisualsClient.mc.getWindow().getScaledWidth();
        int height = TataVisualsClient.mc.getWindow().getScaledHeight();
        context.fill(0, 0, width, height, 0x2A000000 | skyColor.rgb());
    }
}
