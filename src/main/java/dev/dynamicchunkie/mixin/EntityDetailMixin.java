package dev.dynamicchunkie.mixin;

import dev.dynamicchunkie.DynamicChunkie;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
abstract class EntityDetailMixin {
    @Inject(method="extractShadow", at=@At("HEAD"), cancellable=true)
    private void dynamicchunkie$shadow(EntityRenderState state, Minecraft client, Level level, CallbackInfo ci) {
        var c=DynamicChunkie.settings();
        if (c!=null && c.enabled && c.entityShadowDistance>0 && state.distanceToCameraSq>c.entityShadowDistance*c.entityShadowDistance) {
            state.shadowPieces.clear();
            state.shadowRadius=0;
            ci.cancel();
        }
    }
}
