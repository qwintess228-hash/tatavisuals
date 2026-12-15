package com.tatavisuals.modules.visuals;

import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.render.Render3D;
import com.tatavisuals.util.HitTracker;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;

public class HitBubble extends Module {
    public HitBubble() {
        super("HitBubble", "Expanding translucent sphere at the hit point", Category.VISUALS);
    }

    @Override
    public void renderWorld(WorldRenderContext context) {
        if (HitTracker.hitTicks <= 0) return;
        float progress = 1.0f - HitTracker.hitTicks / 18.0f;
        Render3D.bubble(context, HitTracker.hitPos, 0.35 + progress * 1.45, 0xFF3DF2, (1.0f - progress) * 0.8f);
    }
}
