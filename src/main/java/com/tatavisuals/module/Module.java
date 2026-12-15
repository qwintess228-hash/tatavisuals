package com.tatavisuals.module;

import com.tatavisuals.settings.Setting;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.gui.DrawContext;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public abstract class Module {
    public final String name;
    public final String description;
    public final Category category;
    public final List<Setting<?>> settings = new ArrayList<>();
    private boolean enabled;
    public boolean expanded;
    public float toggleProgress;

    protected Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    protected void add(Setting<?>... values) {
        settings.addAll(Arrays.asList(values));
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        this.enabled = enabled;
        if (enabled) onEnable();
        else onDisable();
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void onEnable() {
    }

    public void onDisable() {
    }

    public void tick() {
    }

    public void renderWorld(WorldRenderContext context) {
    }

    public void renderHud(DrawContext context, float tickDelta) {
    }

    public void updateAnimation() {
        float target = enabled ? 1.0f : 0.0f;
        toggleProgress += (target - toggleProgress) * 0.22f;
    }
}
