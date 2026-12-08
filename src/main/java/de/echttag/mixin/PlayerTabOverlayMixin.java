package de.echttag.mixin;

import de.echttag.EchtTag;
import de.echttag.NameMatcher;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** TAB-Spielerliste. */
@Mixin(PlayerTabOverlay.class)
public abstract class PlayerTabOverlayMixin {
    @Inject(method = "getNameForDisplay", at = @At("RETURN"), cancellable = true)
    private void echttag$tabName(PlayerInfo info, CallbackInfoReturnable<Component> cir) {
        if (NameMatcher.isTarget(info.getProfile().name())) {
            cir.setReturnValue(EchtTag.append(cir.getReturnValue()));
        }
    }
}
