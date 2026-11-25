package dev.dynamicchunkie.benchmark;

import com.google.gson.Gson;
import dev.dynamicchunkie.DynamicChunkie;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;

public final class WorldBenchmark {
    private static long deadline;
    private WorldBenchmark() {}
    public static boolean start() {
        if (FrameCapture.recording()) return false;
        FrameCapture.begin();
        deadline=System.nanoTime()+30_000_000_000L;
        return true;
    }
    public static void disconnect() {
        if (deadline!=0) {deadline=0; FrameCapture.cancel();}
    }
    public static void tick(Minecraft client) {
        if (deadline==0 || System.nanoTime()<deadline) return;
        deadline=0;
        var result=FrameCapture.end();
        Path file=client.gameDirectory.toPath().resolve("tmp/dynamicchunkie/benchmark-"+UUID.randomUUID()+".json");
        CompletableFuture.runAsync(()->{
            try {
                Files.createDirectories(file.getParent());
                Files.writeString(file,new Gson().toJson(result));
                DynamicChunkie.LOG.info("Saved benchmark to {}",file);
            } catch (java.io.IOException error) {
                DynamicChunkie.LOG.error("Cannot write benchmark {}",file,error);
            }
        });
    }
}
