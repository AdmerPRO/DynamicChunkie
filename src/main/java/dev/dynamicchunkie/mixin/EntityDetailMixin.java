package dev.dynamicchunkie.mixin;
import dev.dynamicchunkie.DynamicChunkie;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Mixin(net.minecraft.client.renderer.entity.EntityRenderDispatcher.class)
abstract class EntityDetailMixin {
    @Inject(method="renderShadow",at=@At("HEAD"),cancellable=true)
    private static void dynamicchunkie$shadow(CallbackInfo ci,@com.llamalad7.mixinextras.sugar.Local(argsOnly=true) Entity entity) {
        var settings=DynamicChunkie.settings();
        if (settings!=null && settings.enabled && settings.entityShadowDistance>0 &&
                Minecraft.getInstance().gameRenderer.getMainCamera().getPosition().distanceToSqr(entity.position())>settings.entityShadowDistance*settings.entityShadowDistance) ci.cancel();
    }
}
