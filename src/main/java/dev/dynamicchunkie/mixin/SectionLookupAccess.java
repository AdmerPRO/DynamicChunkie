package dev.dynamicchunkie.mixin;
import net.minecraft.client.renderer.ViewArea;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
@Mixin(ViewArea.class)
public interface SectionLookupAccess {
    @Invoker("getRenderSectionAt") RenderSection dynamicchunkie$section(BlockPos position);
}
