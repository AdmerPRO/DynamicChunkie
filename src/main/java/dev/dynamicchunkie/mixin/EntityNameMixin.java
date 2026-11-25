package dev.dynamicchunkie.mixin;
import dev.dynamicchunkie.DynamicChunkie;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Mixin(net.minecraft.client.renderer.entity.EntityRenderer.class)
abstract class EntityNameMixin {
    @Inject(method="shouldShowName",at=@At("HEAD"),cancellable=true)
    private void dynamicchunkie$name(Entity entity,CallbackInfoReturnable<Boolean> result) {
        var settings=DynamicChunkie.settings();
        if (settings==null || !settings.enabled || settings.entityNameDistance==0 ||
                entity instanceof Player || entity.isCustomNameVisible() || entity.isCurrentlyGlowing()) return;
        if (Minecraft.getInstance().gameRenderer.getMainCamera().getPosition().distanceToSqr(entity.position())>settings.entityNameDistance*settings.entityNameDistance) result.setReturnValue(false);
    }
}
