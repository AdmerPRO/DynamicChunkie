package dev.dynamicchunkie.render;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;

final class VanillaSectionBackend implements SectionBackend {
    private final BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

    @Override public boolean collect(Visitor visitor) {
        var client = Minecraft.getInstance();
        if (((dev.dynamicchunkie.mixin.SectionListAccess)client.levelRenderer).dynamicchunkie$area() == null) return false;
        for (var section : ((dev.dynamicchunkie.mixin.SectionListAccess)client.levelRenderer).dynamicchunkie$list()) {
            var origin = section.getRenderOrigin();
            if (!visitor.visit(origin.getX(), origin.getY(), origin.getZ())) return false;
        }
        return true;
    }

    @Override public long geometryCost(int x, int y, int z) {
        var area = ((dev.dynamicchunkie.mixin.SectionListAccess)Minecraft.getInstance().levelRenderer).dynamicchunkie$area();
        var section = area == null ? null : ((dev.dynamicchunkie.mixin.SectionLookupAccess)area).dynamicchunkie$section(cursor.set(x * 16, y * 16, z * 16));
        return section==null ? -1 : ((SectionMeshCost)section).dynamicchunkie$geometryCost();
    }

    @Override public void requestRebuild(int x, int y, int z) {
        Minecraft.getInstance().levelRenderer.setSectionDirty(x, y, z);
    }
}
