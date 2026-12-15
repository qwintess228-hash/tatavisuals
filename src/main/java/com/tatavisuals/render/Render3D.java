package com.tatavisuals.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

import java.util.List;

public final class Render3D {
    private Render3D() {
    }

    public static int alpha(int rgb, int a) {
        return (a << 24) | (rgb & 0xFFFFFF);
    }

    private static void setup() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(ShaderProgramKeys.POSITION_COLOR);
        RenderSystem.lineWidth(2.0f);
    }

    private static void cleanup() {
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    public static void ring(WorldRenderContext context, Vec3d center, double radius, int color, float alpha) {
        MatrixStack matrices = context.matrixStack();
        if (matrices == null) return;
        Camera camera = context.camera();
        Vec3d cam = camera.getPos();
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        setup();
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.begin(VertexFormat.DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
        int a = (int) (alpha * 255.0f);
        int rgb = color & 0xFFFFFF;
        int segments = 72;
        float inner = (float) (radius * 0.86);
        float outer = (float) radius;
        for (int i = 0; i <= segments; i++) {
            double angle = Math.PI * 2.0 * i / segments;
            float cos = (float) Math.cos(angle);
            float sin = (float) Math.sin(angle);
            float x = (float) (center.x - cam.x);
            float y = (float) (center.y - cam.y);
            float z = (float) (center.z - cam.z);
            buffer.vertex(matrix, x + cos * inner, y, z + sin * inner).color(rgb | (a << 24));
            buffer.vertex(matrix, x + cos * outer, y, z + sin * outer).color(rgb | (a << 24));
        }
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        cleanup();
        matrices.pop();
    }

    public static void bubble(WorldRenderContext context, Vec3d center, double radius, int color, float alpha) {
        for (int layer = 0; layer < 5; layer++) {
            double t = (layer + 1) / 6.0;
            double r = radius * Math.sin(t * Math.PI);
            double y = center.y - radius + radius * 2.0 * t;
            ring(context, new Vec3d(center.x, y, center.z), r, color, alpha * (0.35f + 0.55f * (float) Math.sin(t * Math.PI)));
        }
    }

    public static void trail(WorldRenderContext context, List<Vec3d> points, int color) {
        if (points.size() < 2) return;
        MatrixStack matrices = context.matrixStack();
        if (matrices == null) return;
        Vec3d cam = context.camera().getPos();
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        setup();
        BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        for (int i = 1; i < points.size(); i++) {
            Vec3d a = points.get(i - 1);
            Vec3d b = points.get(i);
            float fade = i / (float) points.size();
            int alpha = (int) (210 * fade);
            int c = (color & 0xFFFFFF) | (alpha << 24);
            buffer.vertex(matrix, (float) (a.x - cam.x), (float) (a.y - cam.y), (float) (a.z - cam.z)).color(c);
            buffer.vertex(matrix, (float) (b.x - cam.x), (float) (b.y - cam.y), (float) (b.z - cam.z)).color(c);
        }
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        cleanup();
        matrices.pop();
    }

    public static void outlineBox(WorldRenderContext context, Box box, int color) {
        MatrixStack matrices = context.matrixStack();
        if (matrices == null) return;
        Vec3d cam = context.camera().getPos();
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        setup();
        BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        float x1 = (float) (box.minX - cam.x);
        float y1 = (float) (box.minY - cam.y);
        float z1 = (float) (box.minZ - cam.z);
        float x2 = (float) (box.maxX - cam.x);
        float y2 = (float) (box.maxY - cam.y);
        float z2 = (float) (box.maxZ - cam.z);
        float[][] edges = {
                {x1,y1,z1,x2,y1,z1}, {x2,y1,z1,x2,y1,z2}, {x2,y1,z2,x1,y1,z2}, {x1,y1,z2,x1,y1,z1},
                {x1,y2,z1,x2,y2,z1}, {x2,y2,z1,x2,y2,z2}, {x2,y2,z2,x1,y2,z2}, {x1,y2,z2,x1,y2,z1},
                {x1,y1,z1,x1,y2,z1}, {x2,y1,z1,x2,y2,z1}, {x2,y1,z2,x2,y2,z2}, {x1,y1,z2,x1,y2,z2}
        };
        for (float[] e : edges) {
            buffer.vertex(matrix, e[0], e[1], e[2]).color(color);
            buffer.vertex(matrix, e[3], e[4], e[5]).color(color);
        }
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        cleanup();
        matrices.pop();
    }

    public static void lightning(WorldRenderContext context, Vec3d base, int color, long seed) {
        MatrixStack matrices = context.matrixStack();
        if (matrices == null) return;
        Vec3d cam = context.camera().getPos();
        matrices.push();
        Matrix4f matrix = matrices.peek().getPositionMatrix();
        setup();
        BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINES, VertexFormats.POSITION_COLOR);
        java.util.Random random = new java.util.Random(seed);
        float x = (float) (base.x - cam.x);
        float z = (float) (base.z - cam.z);
        float y = (float) (base.y - cam.y);
        for (int i = 0; i < 18; i++) {
            float nx = x + (random.nextFloat() - 0.5f) * 0.45f;
            float nz = z + (random.nextFloat() - 0.5f) * 0.45f;
            float ny = y + i * 0.55f;
            buffer.vertex(matrix, x, y + (i - 1) * 0.55f, z).color(color);
            buffer.vertex(matrix, nx, ny, nz).color(color);
            x = nx;
            z = nz;
        }
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        cleanup();
        matrices.pop();
    }
}
