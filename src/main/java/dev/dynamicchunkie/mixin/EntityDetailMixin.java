package dev.dynamicchunkie.mixin;
import dev.dynamicchunkie.DynamicChunkie;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Mixin(net.minecraft.client.renderer.entity.EntityRenderDispatcher.class)
abstract class EntityDetailMixin {
    @Inject(method="renderShadow",at=@At("HEAD"),cancellable=true)
    private static void dynamicchunkie$shadow(CallbackInfo ci,@com.llamalad7.mixinextras.sugar.Local(argsOnly=true) net.minecraft.client.renderer.entity.state.EntityRenderState state) {
        var settings=DynamicChunkie.settings();
        if (settings!=null && settings.enabled && settings.entityShadowDistance>0 &&
                state.distanceToCameraSq>settings.entityShadowDistance*settings.entityShadowDistance) ci.cancel();
    }
}
