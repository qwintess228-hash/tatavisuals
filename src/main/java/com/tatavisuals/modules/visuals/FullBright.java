package com.tatavisuals.modules.visuals;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;

public class FullBright extends Module {
    private double previousGamma = 0.5;

    public FullBright() {
        super("FullBright", "Maximum brightness in caves and darkness", Category.VISUALS);
    }

    @Override
    public void onEnable() {
        previousGamma = TataVisualsClient.mc.options.getGamma().getValue();
        TataVisualsClient.mc.options.getGamma().setValue(10.0);
    }

    @Override
    public void onDisable() {
        TataVisualsClient.mc.options.getGamma().setValue(previousGamma);
    }

    @Override
    public void tick() {
        if (TataVisualsClient.mc.options.getGamma().getValue() < 10.0) {
            TataVisualsClient.mc.options.getGamma().setValue(10.0);
        }
    }
}
