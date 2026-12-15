package com.tatavisuals.modules.visuals;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.render.Render3D;
import com.tatavisuals.settings.Setting;
import com.tatavisuals.util.HitTracker;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.entity.Entity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;

public class KillEffect extends Module {
    public enum Effect {
        LIGHTNING("Lightning"),
        EXPLOSION("Explosion"),
        SOULS("Souls");

        public final String label;

        Effect(String label) {
            this.label = label;
        }
    }

    private final Setting.Mode<Effect> effect = new Setting.Mode<>("Effect", Effect.LIGHTNING);
    private Vec3d effectPos;
    private int effectTicks;
    private long effectSeed;

    public KillEffect() {
        super("KillEffect", "Special effect when you kill an entity", Category.VISUALS);
        add(effect);
    }

    @Override
    public void tick() {
        Entity target = HitTracker.target;
        if (target != null && !target.isAlive() && effectTicks <= 0) {
            effectPos = target.getPos();
            effectTicks = 30;
            effectSeed = System.nanoTime();
            if (TataVisualsClient.mc.world != null) {
                if (effect.get() == Effect.EXPLOSION) {
                    for (int i = 0; i < 55; i++) {
                        double vx = (Math.random() - 0.5) * 0.8;
                        double vy = Math.random() * 0.8;
                        double vz = (Math.random() - 0.5) * 0.8;
                        TataVisualsClient.mc.world.addParticle(ParticleTypes.EXPLOSION, target.getX(), target.getBodyY(0.5), target.getZ(), vx, vy, vz);
                    }
                } else if (effect.get() == Effect.SOULS) {
                    for (int i = 0; i < 40; i++) {
                        double vx = (Math.random() - 0.5) * 0.45;
                        double vy = Math.random() * 0.9;
                        double vz = (Math.random() - 0.5) * 0.45;
                        TataVisualsClient.mc.world.addParticle(ParticleTypes.SOUL, target.getX(), target.getBodyY(0.4), target.getZ(), vx, vy, vz);
                    }
                }
            }
            HitTracker.target = null;
        }
        if (effectTicks > 0) effectTicks--;
    }

    @Override
    public void renderWorld(WorldRenderContext context) {
        if (effectTicks <= 0 || effectPos == null) return;
        float progress = 1.0f - effectTicks / 30.0f;
        if (effect.get() == Effect.LIGHTNING) {
            Render3D.lightning(context, effectPos, (int) ((1.0f - progress) * 255) << 24 | 0x8FE9FF, effectSeed);
            Render3D.ring(context, effectPos.add(0, 0.05, 0), 0.4 + progress * 2.0, 0x6FE7FF, 1.0f - progress);
        } else if (effect.get() == Effect.EXPLOSION) {
            Render3D.bubble(context, effectPos.add(0, 0.7, 0), 0.5 + progress * 2.3, 0xFF7A18, 1.0f - progress);
        } else {
            Render3D.bubble(context, effectPos.add(0, 0.8, 0), 0.4 + progress * 1.8, 0x28FFD0, 1.0f - progress);
        }
    }
}
