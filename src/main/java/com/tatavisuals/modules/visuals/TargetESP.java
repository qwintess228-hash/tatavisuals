package com.tatavisuals.modules.visuals;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.render.Render3D;
import com.tatavisuals.util.HitTracker;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;

public class TargetESP extends Module {
    private float rotation;

    public TargetESP() {
        super("TargetESP", "Rotating glowing 3D ring around your target", Category.VISUALS);
    }

    @Override
    public void tick() {
        rotation += 4.5f;
        HitTracker.tick();
    }

    @Override
    public void renderWorld(WorldRenderContext context) {
        Entity target = TataVisualsClient.mc.targetedEntity;
        if (target == null && HitTracker.target != null && HitTracker.targetTicks > 0) {
            target = HitTracker.target;
        }
        if (!(target instanceof LivingEntity living) || !living.isAlive()) return;

        double pulse = Math.sin(rotation * 0.08) * 0.08;
        double radius = Math.max(0.55, living.getWidth() * 0.72 + pulse);
        double y = living.getY() + living.getHeight() * 0.55;
        int color = 0xFF2BD6;
        Render3D.ring(context, new net.minecraft.util.math.Vec3d(living.getX(), y, living.getZ()), radius, color, 0.95f);
        Render3D.ring(context, new net.minecraft.util.math.Vec3d(living.getX(), living.getY() + 0.08, living.getZ()), radius * 0.8, 0x00E5FF, 0.55f);
    }
}
