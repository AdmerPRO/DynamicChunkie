package dev.dynamicchunkie.mixin;

import dev.dynamicchunkie.DynamicChunkie;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
abstract class EntityRenderDispatcherMixin {
    @Inject(method = "shouldRender", at = @At("RETURN"), cancellable = true)
    private void dynamicchunkie$occluded(Entity entity, Frustum frustum, double x, double y, double z,
            CallbackInfoReturnable<Boolean> cir) {
        var reason=dev.dynamicchunkie.diagnostics.EntityRejections.Reason.NATIVE_OTHER;
        if (cir.getReturnValueZ()) {
            reason=dev.dynamicchunkie.visual.EntityVisualPolicy.rejection(entity,x,y,z);
            if (reason==null && DynamicChunkie.entityCulling()!=null && DynamicChunkie.entityCulling().shouldCull(entity,x,y,z))
                reason=dev.dynamicchunkie.diagnostics.EntityRejections.Reason.OCCLUSION;
            if (reason!=null) cir.setReturnValue(false);
        }
        if (reason!=null) dev.dynamicchunkie.diagnostics.EntityRejections.record(reason,entity.getId());
    }

    @Inject(method="render(Lnet/minecraft/world/entity/Entity;DDDFFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",at=@At("HEAD"))
    private void dynamicchunkie$head(org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci,
            @com.llamalad7.mixinextras.sugar.Local(argsOnly=true) Entity entity,
            @com.llamalad7.mixinextras.sugar.Share("modelTime") com.llamalad7.mixinextras.sugar.ref.LocalLongRef clock) {
        clock.set(dev.dynamicchunkie.visual.EntityModelCosts.begin(entity.getType()));
    }

    @Inject(method="render(Lnet/minecraft/world/entity/Entity;DDDFFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",at=@At("RETURN"))
    private void dynamicchunkie$return(org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci,
            @com.llamalad7.mixinextras.sugar.Local(argsOnly=true) Entity entity,
            @com.llamalad7.mixinextras.sugar.Share("modelTime") com.llamalad7.mixinextras.sugar.ref.LocalLongRef clock) {
        dev.dynamicchunkie.visual.EntityModelCosts.finish(entity.getType(),clock.get());
    }
}
