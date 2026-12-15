package com.tatavisuals.util;

import com.tatavisuals.TataVisualsClient;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.util.ActionResult;

public final class Events {
    private Events() {
    }

    public static void register() {
        WorldRenderEvents.END.register(context -> {
            if (context.matrixStack() != null) {
                TataVisualsClient.modules.renderWorld(context);
            }
        });

        HudRenderCallback.EVENT.register((context, tickCounter) ->
                TataVisualsClient.modules.renderHud(context, tickCounter.getTickDelta(false)));

        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            HitTracker.onAttack(entity);
            return ActionResult.PASS;
        });
    }
}
