package com.tatavisuals.modules.visuals;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.render.Render3D;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Trails extends Module {
    private final Deque<Vec3d> points = new ArrayDeque<>();

    public Trails() {
        super("Trails", "Neon glowing trail behind you while running", Category.VISUALS);
    }

    @Override
    public void tick() {
        if (TataVisualsClient.mc.player == null) return;
        Vec3d velocity = TataVisualsClient.mc.player.getVelocity();
        double speed = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);
        if (speed > 0.08) {
            points.addLast(new Vec3d(TataVisualsClient.mc.player.getX(), TataVisualsClient.mc.player.getY() + 0.9, TataVisualsClient.mc.player.getZ()));
            if (points.size() > 34) points.removeFirst();
        } else if (!points.isEmpty() && TataVisualsClient.mc.player.age % 3 == 0) {
            points.removeFirst();
        }
    }

    @Override
    public void onDisable() {
        points.clear();
    }

    @Override
    public void renderWorld(WorldRenderContext context) {
        List<Vec3d> snapshot = new ArrayList<>(points);
        Render3D.trail(context, snapshot, 0x00E5FF);
    }
}
