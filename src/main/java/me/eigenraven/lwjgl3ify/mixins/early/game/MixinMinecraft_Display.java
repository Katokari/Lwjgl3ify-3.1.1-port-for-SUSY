package me.eigenraven.lwjgl3ify.mixins.early.game;

import net.minecraft.client.Minecraft;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

@Mixin(Minecraft.class)
public class MixinMinecraft_Display {

    @ModifyExpressionValue(
        method = "checkWindowResize",
        at = @At(value = "FIELD", target = "Lnet/minecraft/client/Minecraft;fullscreen:Z"))
    private boolean lwjgl3ify$alwaysUpdateScreenSize(boolean wasFullscreen) {
        // Negated in original code: return false so (!this.fullscreen && Display.wasResized()) always checks Display.wasResized()
        return false;
    }
}
