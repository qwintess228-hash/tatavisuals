package com.tatavisuals.modules.visuals;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.render.Render3D;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class JumpCircles extends Module {
    private final List<Ring> rings = new ArrayList<>();
    private boolean wasOnGround = true;

    public JumpCircles() {
        super("JumpCircles", "Expanding neon 3D ring under your feet when jumping", Category.VISUALS);
    }

    @Override
    public void tick() {
        if (TataVisualsClient.mc.player == null) return;
        boolean onGround = TataVisualsClient.mc.player.isOnGround();
        if (wasOnGround && !onGround) {
            rings.add(new Ring(TataVisualsClient.mc.player.getPos(), 0));
        }
        wasOnGround = onGround;
        Iterator<Ring> iterator = rings.iterator();
        while (iterator.hasNext()) {
            Ring ring = iterator.next();
            ring.age += 0.9f;
            if (ring.age > 24) iterator.remove();
        }
    }

    @Override
    public void renderWorld(WorldRenderContext context) {
        for (Ring ring : rings) {
            float progress = ring.age / 24.0f;
            float alpha = (1.0f - progress) * 0.9f;
            Render3D.ring(context, ring.pos.add(0, 0.06, 0), 0.35 + progress * 2.2, 0x00F5FF, alpha);
        }
    }

    private static class Ring {
        final Vec3d pos;
        float age;

        Ring(Vec3d pos, float age) {
            this.pos = pos;
            this.age = age;
        }
    }
}
