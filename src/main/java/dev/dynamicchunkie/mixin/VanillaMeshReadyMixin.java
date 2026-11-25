package dev.dynamicchunkie.mixin;
import dev.dynamicchunkie.sections.HotSoftSections;
import dev.dynamicchunkie.render.SectionMeshCost;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
@Mixin(RenderSection.class)
abstract class VanillaMeshReadyMixin implements SectionMeshCost {
    @Unique private long dynamicchunkie$cost=-2;
    public long dynamicchunkie$geometryCost() {
        if (dynamicchunkie$cost!=-2) return dynamicchunkie$cost;
        var section=(RenderSection)(Object)this;
        return dynamicchunkie$cost=section.getCompiled()!=net.minecraft.client.renderer.chunk.SectionRenderDispatcher.CompiledSection.UNCOMPILED && section.getCompiled().hasRenderableLayers() ? 1 : -1;
    }
    @Inject(method="reset",at=@At("HEAD"))
    private void dynamicchunkie$reset(org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) {dynamicchunkie$cost=-2;}
    @Inject(method="setCompiled",at=@At("RETURN"))
    private void dynamicchunkie$published(org.spongepowered.asm.mixin.injection.callback.CallbackInfo ci) {
        dynamicchunkie$cost=-2;
        var pos=((RenderSection)(Object)this).getRenderOrigin();
        HotSoftSections.meshCompleted(pos.getX()>>4,pos.getY()>>4,pos.getZ()>>4);
    }
}
