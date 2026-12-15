package com.tatavisuals.module;

import com.tatavisuals.modules.hud.ArmorHUD;
import com.tatavisuals.modules.hud.Keystrokes;
import com.tatavisuals.modules.hud.Watermark;
import com.tatavisuals.modules.utilities.FreeLook;
import com.tatavisuals.modules.utilities.ShulkerPreview;
import com.tatavisuals.modules.utilities.Zoom;
import com.tatavisuals.modules.visuals.CustomHand;
import com.tatavisuals.modules.visuals.FullBright;
import com.tatavisuals.modules.visuals.HitBubble;
import com.tatavisuals.modules.visuals.HitColor;
import com.tatavisuals.modules.visuals.JumpCircles;
import com.tatavisuals.modules.visuals.KillEffect;
import com.tatavisuals.modules.visuals.TargetESP;
import com.tatavisuals.modules.visuals.Trails;
import com.tatavisuals.modules.world.CustomSky;
import com.tatavisuals.modules.world.TimeChanger;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        add(new FullBright());
        add(new JumpCircles());
        add(new TargetESP());
        add(new HitBubble());
        add(new KillEffect());
        add(new Trails());
        add(new CustomHand());
        add(new HitColor());

        add(new CustomSky());
        add(new TimeChanger());

        add(new Watermark());
        add(new ArmorHUD());
        add(new Keystrokes());

        add(new FreeLook());
        add(new Zoom());
        add(new ShulkerPreview());
    }

    private void add(Module module) {
        modules.add(module);
    }

    public List<Module> all() {
        return modules;
    }

    public List<Module> byCategory(Category category) {
        return modules.stream().filter(m -> m.category == category).toList();
    }

    public <T extends Module> T get(Class<T> type) {
        for (Module module : modules) {
            if (type.isInstance(module)) return type.cast(module);
        }
        return null;
    }

    public Module byName(String name) {
        return modules.stream().filter(m -> m.name.equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public void tick() {
        for (Module module : modules) {
            module.updateAnimation();
            if (module.isEnabled()) module.tick();
        }
    }

    public void renderWorld(net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext context) {
        for (Module module : modules) {
            if (module.isEnabled()) module.renderWorld(context);
        }
    }

    public void renderHud(net.minecraft.client.gui.DrawContext context, float tickDelta) {
        for (Module module : modules) {
            if (module.isEnabled()) module.renderHud(context, tickDelta);
        }
    }
}
