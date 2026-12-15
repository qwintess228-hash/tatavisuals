package com.tatavisuals.mixin;

import com.tatavisuals.TataVisualsClient;
import com.tatavisuals.modules.visuals.CustomHand;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void tatavisuals$customHand(AbstractClientPlayerEntity player, float tickDelta, float pitch, Hand hand, float swingProgress, ItemStack item, float equipProgress, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, CallbackInfo ci) {
        CustomHand module = TataVisualsClient.getModule(CustomHand.class);
        if (module == null || !module.isEnabled()) return;
        matrices.translate(module.offsetX.asFloat(), module.offsetY.asFloat(), module.offsetZ.asFloat());
        float scale = module.scale.asFloat();
        matrices.scale(scale, scale, scale);
    }
}
