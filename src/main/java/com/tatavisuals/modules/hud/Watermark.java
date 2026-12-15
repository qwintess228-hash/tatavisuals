package com.tatavisuals.modules.hud;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;

public class Watermark extends Module {
    public Watermark() {
        super("Watermark", "TATA VISUALS plate with FPS and ping", Category.HUD);
    }

    @Override
    public void renderHud(DrawContext context, float tickDelta) {
        if (TataVisualsClient.mc.player == null) return;
        int fps = TataVisualsClient.mc.getCurrentFps();
        int ping = 0;
        if (TataVisualsClient.mc.getNetworkHandler() != null) {
            PlayerListEntry entry = TataVisualsClient.mc.getNetworkHandler().getPlayerListEntry(TataVisualsClient.mc.player.getUuid());
            if (entry != null) ping = entry.getLatency();
        }
        String text = "TATA VISUALS  |  " + fps + " FPS  |  " + ping + " ms";
        int width = TataVisualsClient.mc.textRenderer.getWidth(text) + 16;
        context.fill(8, 8, 8 + width, 30, 0xE6101016);
        context.fill(8, 28, 8 + width, 30, 0xFFE52BD6);
        context.drawText(TataVisualsClient.mc.textRenderer, text, 16, 14, 0xFFFFFFFF, false);
    }
}
