package com.tatavisuals.mixin;

import com.tatavisuals.modules.world.CustomSky;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "getSkyColor", at = @At("RETURN"), cancellable = true)
    private void tatavisuals$customSky(Vec3d cameraPos, float tickDelta, CallbackInfoReturnable<Vec3d> cir) {
        int color = CustomSky.activeColor();
        if (color != -1) {
            cir.setReturnValue(new Vec3d(((color >> 16) & 255) / 255.0, ((color >> 8) & 255) / 255.0, (color & 255) / 255.0));
        }
    }
}
