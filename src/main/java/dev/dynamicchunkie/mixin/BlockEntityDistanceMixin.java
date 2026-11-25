package dev.dynamicchunkie.mixin;
import dev.dynamicchunkie.DynamicChunkie;
import dev.dynamicchunkie.visual.EntityVisualPolicy;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
@Mixin(BlockEntityRenderDispatcher.class)
abstract class BlockEntityDistanceMixin {
    @Inject(method="tryExtractRenderState",at=@At("HEAD"),cancellable=true)
    private void dynamicchunkie$distance(BlockEntity block,float tick,
            net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay overlay,
            CallbackInfoReturnable<?> cir) {
        var c=DynamicChunkie.settings();
        if(c==null || !c.enabled)return;
        var pos=block.getBlockPos();
        if(!c.enableAdaptiveEntityDistance)return;
        double limit=EntityVisualPolicy.blockDistance();
        var camera=Minecraft.getInstance().gameRenderer.getMainCamera().getPosition();
        if(camera.distanceToSqr(pos.getX()+.5,pos.getY()+.5,pos.getZ()+.5)>limit*limit)cir.setReturnValue(null);
    }
}
