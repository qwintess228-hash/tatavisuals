package com.tatavisuals.modules.visuals;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.render.Render3D;
import com.tatavisuals.settings.Setting;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;

public class HitColor extends Module {
    public final Setting.ColorSetting color = new Setting.ColorSetting("Hit Color", 0xFF2BD6);

    public HitColor() {
        super("HitColor", "Custom neon highlight on entities taking damage", Category.VISUALS);
        add(color);
    }

    @Override
    public void renderWorld(WorldRenderContext context) {
        if (TataVisualsClient.mc.world == null) return;
        int argb = 0xD0000000 | color.rgb();
        for (Entity entity : TataVisualsClient.mc.world.getEntities()) {
            if (entity instanceof LivingEntity living && living.hurtTime > 0) {
                Render3D.outlineBox(context, living.getBoundingBox().expand(0.08), argb);
            }
        }
    }
}
