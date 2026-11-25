package dev.dynamicchunkie.sections;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.Vec3;

/** Scope each snapshot to the native terrain pass, including its effective projection. */
public final class SectionView {
    private static Frustum current;
    private Vec3 eye;
    private float pitch,yaw;
    private long frame;
    private static long pass;
    public static void begin(Frustum frustum) { current=frustum; pass++; }
    public static void end() { current=null; }
    static Frustum frustum() {return current;}
    void capture(Minecraft client) {eye=client.gameRenderer.getMainCamera().getPosition(); frame=pass; pitch=client.player.getXRot(); yaw=client.player.getYRot();}
    boolean matches(Minecraft client,double margin) {
        return current!=null && eye!=null && frame==pass && client.player!=null && pitch==client.player.getXRot() && yaw==client.player.getYRot() && eye.distanceToSqr(client.gameRenderer.getMainCamera().getPosition())<=margin*margin;
    }
}
