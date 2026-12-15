package com.tatavisuals.util;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public final class HitTracker {
    public static Entity target;
    public static int targetTicks;
    public static Vec3d hitPos = Vec3d.ZERO;
    public static int hitTicks;
    public static Entity killed;

    private HitTracker() {
    }

    public static void onAttack(Entity entity) {
        target = entity;
        targetTicks = 60;
        hitPos = entity.getPos().add(0, entity.getHeight() * 0.5, 0);
        hitTicks = 18;
    }

    public static void tick() {
        if (targetTicks > 0) targetTicks--;
        else target = null;
        if (hitTicks > 0) hitTicks--;
    }
}
