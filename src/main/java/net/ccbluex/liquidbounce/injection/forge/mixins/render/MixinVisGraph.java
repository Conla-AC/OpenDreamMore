package net.ccbluex.liquidbounce.injection.forge.mixins.render;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.XRay;
import net.minecraft.client.renderer.chunk.VisGraph;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = {VisGraph.class})
public class MixinVisGraph {
    @Inject(
            method = {"setOpaqueCube"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void func_178606_a(CallbackInfo callbackInfo) {
        if (LiquidBounce.moduleManager.requireModule(XRay.class).getState()) {
            callbackInfo.cancel();
        }
    }
}
