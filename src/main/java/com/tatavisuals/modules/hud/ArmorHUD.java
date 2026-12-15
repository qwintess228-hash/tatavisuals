package com.tatavisuals.modules.hud;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.module.Category;
import com.tatavisuals.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;

public class ArmorHUD extends Module {
    public ArmorHUD() {
        super("ArmorHUD", "Armor pieces and durability near the hotbar", Category.HUD);
    }

    @Override
    public void renderHud(DrawContext context, float tickDelta) {
        if (TataVisualsClient.mc.player == null) return;
        int screenWidth = TataVisualsClient.mc.getWindow().getScaledWidth();
        int screenHeight = TataVisualsClient.mc.getWindow().getScaledHeight();
        int x = screenWidth / 2 + 104;
        int y = screenHeight - 58;
        EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        for (int i = 0; i < slots.length; i++) {
            ItemStack stack = TataVisualsClient.mc.player.getEquippedStack(slots[i]);
            if (stack.isEmpty()) continue;
            int drawY = y + i * 17;
            context.fill(x, drawY, x + 17, drawY + 17, 0xB0101016);
            context.drawItem(stack, x, drawY);
            if (stack.isDamageable()) {
                int max = stack.getMaxDamage();
                int left = max - stack.getDamage();
                float ratio = left / (float) max;
                int color = ratio > 0.5f ? 0xFF55FF77 : ratio > 0.25f ? 0xFFFFD34D : 0xFFFF4D67;
                context.fill(x + 1, drawY + 14, x + 16, drawY + 16, 0xFF202028);
                context.fill(x + 1, drawY + 14, x + 1 + (int) (15 * ratio), drawY + 16, color);
            }
        }
    }
}
