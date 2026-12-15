package com.tatavisuals.modules.world;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.settings.Setting;

public class TimeChanger extends Module {
    public enum Time {
        DAY("Day", 6000),
        SUNSET("Sunset", 12500),
        NIGHT("Night", 18000);

        public final String label;
        public final long time;

        Time(String label, long time) {
            this.label = label;
            this.time = time;
        }
    }

    private final Setting.Mode<Time> time = new Setting.Mode<>("Time", Time.DAY);

    public TimeChanger() {
        super("TimeChanger", "Client-side visual time of day", Category.WORLD);
        add(time);
    }

    @Override
    public void tick() {
        if (TataVisualsClient.mc.world != null && TataVisualsClient.mc.player != null && TataVisualsClient.mc.player.age % 10 == 0) {
            TataVisualsClient.mc.world.setTimeOfDay(time.get().time);
        }
    }
}
