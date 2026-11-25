package dev.dynamicchunkie.mixin;
import dev.dynamicchunkie.sections.HotSoftSections;
import dev.dynamicchunkie.sections.SectionView;
import dev.dynamicchunkie.terrain.TerrainCulling;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.culling.Frustum;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
@Mixin(LevelRenderer.class)
abstract class SectionPassMixin {
    @WrapOperation(method="renderLevel",at=@At(value="INVOKE",target="Lnet/minecraft/client/renderer/LevelRenderer;setupRender(Lnet/minecraft/client/Camera;Lnet/minecraft/client/renderer/culling/Frustum;ZZ)V"))
    private void dynamicchunkie$capture(LevelRenderer renderer,Camera camera,Frustum frustum,boolean flag,boolean spectator,Operation<Void> nativeCull) {
        nativeCull.call(renderer,camera,frustum,flag,spectator);
        SectionView.begin(frustum);
        TerrainCulling.prepareForDraw();
        HotSoftSections.capture();
    }
}
