package com.tatavisuals.mixin;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.modules.utilities.ShulkerPreview;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public class HandledScreenMixin {
    @Shadow
    protected Slot focusedSlot;

    @Inject(method = "render", at = @At("TAIL"))
    private void tatavisuals$renderShulkerPreview(DrawContext context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        ShulkerPreview module = TataVisualsClient.getModule(ShulkerPreview.class);
        if (module == null || !module.isEnabled() || focusedSlot == null) return;
        ItemStack stack = focusedSlot.getStack();
        ContainerComponent container = stack.get(DataComponentTypes.CONTAINER);
        if (container == null) return;

        int x = mouseX + 12;
        int y = mouseY - 8;
        context.fill(x - 4, y - 20, x + 3 * 18 + 4, y + 3 * 18 + 4, 0xF0101016);
        context.drawText(TataVisualsClient.mc.textRenderer, stack.getName(), x, y - 16, 0xFFFFFFFF, false);
        int index = 0;
        for (ItemStack item : container.iterateNonEmpty()) {
            if (index >= 27) break;
            int ix = x + (index % 3) * 18;
            int iy = y + (index / 3) * 18;
            context.drawItem(item, ix, iy);
            context.drawItemInSlot(TataVisualsClient.mc.textRenderer, item, ix, iy);
            index++;
        }
    }
}
