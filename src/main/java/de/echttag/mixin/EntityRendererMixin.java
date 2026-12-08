package de.echttag.mixin;

import de.echttag.EchtTag;
import de.echttag.NameMatcher;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Namensschild über dem Spieler. */
@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
    @Inject(method = "getNameTag", at = @At("RETURN"), cancellable = true)
    private void echttag$nameTag(Entity entity, CallbackInfoReturnable<Component> cir) {
        if (entity instanceof Player player
                && NameMatcher.isTarget(player.getGameProfile().name())
                && cir.getReturnValue() != null) {
            cir.setReturnValue(EchtTag.append(cir.getReturnValue()));
        }
    }
}
