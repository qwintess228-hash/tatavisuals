package com.tatavisuals.modules.visuals;

import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import com.tatavisuals.settings.Setting;

public class CustomHand extends Module {
    public final Setting.Number offsetX = new Setting.Number("Offset X", 0.0, -1.0, 1.0, 0.01);
    public final Setting.Number offsetY = new Setting.Number("Offset Y", 0.0, -1.0, 1.0, 0.01);
    public final Setting.Number offsetZ = new Setting.Number("Offset Z", 0.0, -1.0, 1.0, 0.01);
    public final Setting.Number scale = new Setting.Number("Scale", 1.0, 0.4, 2.0, 0.01);

    public CustomHand() {
        super("CustomHand", "Change position and scale of the item in your hand", Category.VISUALS);
        add(offsetX, offsetY, offsetZ, scale);
    }
}
