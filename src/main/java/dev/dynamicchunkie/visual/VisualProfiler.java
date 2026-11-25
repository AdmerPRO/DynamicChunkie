package dev.dynamicchunkie.visual;
import dev.dynamicchunkie.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
/** Main-thread frame history; counts refer to extracted render states, not simulated entities. */
public final class VisualProfiler {
    private static final dev.dynamicchunkie.performance.FrameWindow frames=new dev.dynamicchunkie.performance.FrameWindow(180);
    private static long lastFrame;
    private VisualProfiler() {}
    public static void frame() {
        var c=DynamicChunkie.settings();
        if(c==null || !c.profilerOverlay) {
            if(lastFrame!=0){frames.clear();lastFrame=0;}
            return;
        }
        var client=Minecraft.getInstance();long now=System.nanoTime();
        if(client.level!=null && !client.isPaused() && lastFrame!=0)frames.add((now-lastFrame)/1e6);
        else frames.clear();
        lastFrame=now;
    }
    public static String[] lines(Minecraft client) {
        var manager=DynamicChunkie.distanceManager();var perf=manager.performance();
        String renderer=net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("sodium")?"Sodium":"vanilla";
        return new String[]{"DynamicChunkie profiler / "+renderer,
            String.format(java.util.Locale.ROOT,"FPS %d | frame mean/p95 %.1f / %.1f ms",client.getFps(),perf.meanMs(),perf.p95Ms()),
            String.format(java.util.Locale.ROOT,"Render-thread CPU EMA %.1f ms",perf.cpuMs()),
            "Native candidates / skipped: "+dev.dynamicchunkie.terrain.TerrainCulling.candidates()+" / "+dev.dynamicchunkie.terrain.TerrainCulling.skipped(),
            "Hot sections / deferred: "+dev.dynamicchunkie.sections.HotSoftSections.hotCount()+" / "+dev.dynamicchunkie.sections.HotSoftSections.pending(),
            "GPU timing: "+(Double.isNaN(perf.gpuPercent())?"unavailable":String.format(java.util.Locale.ROOT,"%.0f%%",perf.gpuPercent())),
            "Analysis cache charged: "+manager.cacheBytes()+" bytes (geometry VRAM unknown)",
            "Frame time history: 180 frames / 0-100 ms"};
    }
    public static void drawGraph(GuiGraphicsExtractor graphics, int y) {
        graphics.fill(5,y,185,y+50,0xB0000000);
        for(int i=0;i<frames.size();i++) {
            double ms=frames.oldest(i);
            int height=(int)Math.min(48,ms*.48);
            graphics.fill(5+i,y+49-height,6+i,y+49,ms>33?0xFFFF5555:0xFF55FF88);
        }
    }
}
