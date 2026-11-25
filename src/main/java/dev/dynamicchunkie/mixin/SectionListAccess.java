package dev.dynamicchunkie.mixin;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.ViewArea;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher.RenderSection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
@Mixin(LevelRenderer.class)
public interface SectionListAccess {
    @Accessor("visibleSections") ObjectArrayList<RenderSection> dynamicchunkie$list();
    @Accessor("viewArea") ViewArea dynamicchunkie$area();
}
