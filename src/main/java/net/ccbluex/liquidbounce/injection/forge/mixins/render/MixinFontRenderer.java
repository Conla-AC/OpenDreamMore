package net.ccbluex.liquidbounce.injection.forge.mixins.render;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.TextEvent;
import net.ccbluex.liquidbounce.utils.render.shader.RainbowFontShader;
import net.minecraft.client.gui.FontRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL20;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Debug(export = true, print = true)
@SideOnly(value = Side.CLIENT)
@Mixin(value = {FontRenderer.class})
public class MixinFontRenderer {
    private boolean rainbowEnabled0 = false;
    private boolean rainbowEnabled1 = false;

    @Debug(print = true)
    @Inject(
            method = {"drawString(Ljava/lang/String;FFIZ)I"},
            at = {
                @At(
                        value = "INVOKE",
                        target =
                                "Lnet/minecraft/client/gui/FontRenderer;renderString(Ljava/lang/String;FFIZ)I",
                        ordinal = 0)
            },
            require = 1,
            allow = 1)
    private void injectShadow1(
            String text,
            float x,
            float y,
            int color,
            boolean dropShadow,
            CallbackInfoReturnable<Integer> cir) {
        this.rainbowEnabled0 = RainbowFontShader.the.in();
        if (this.rainbowEnabled0) {
            GL20.glUseProgram(0);
        }
    }

    @Debug(print = true)
    @Inject(
            method = {"drawString(Ljava/lang/String;FFIZ)I"},
            at = {
                @At(
                        value = "INVOKE",
                        target =
                                "Lnet/minecraft/client/gui/FontRenderer;renderString(Ljava/lang/String;FFIZ)I",
                        ordinal = 1)
            },
            require = 1,
            allow = 1)
    private void injectShadow2(
            String text,
            float x,
            float y,
            int color,
            boolean dropShadow,
            CallbackInfoReturnable<Integer> cir) {
        if (this.rainbowEnabled0) {
            GL20.glUseProgram(RainbowFontShader.the.a());
        }
    }

    @Debug(print = true)
    @Inject(
            method = {"renderStringAtPos"},
            at = {@At(value = "HEAD")},
            require = 1,
            allow = 1)
    private void injectRainbow5(String text, boolean shadow, CallbackInfo ci) {
        this.rainbowEnabled1 = RainbowFontShader.the.in();
    }

    @Debug(print = true)
    @Inject(
            method = {"renderStringAtPos"},
            at = {@At(value = "RETURN")},
            require = 1,
            allow = 1)
    private void injectRainbow6(String text, boolean shadow, CallbackInfo ci) {
        if (this.rainbowEnabled1) {
            GL20.glUseProgram(RainbowFontShader.the.a());
        }
    }

    @Debug(print = true)
    @Inject(
            method = {"renderStringAtPos"},
            at = {
                @At(
                        value = "INVOKE",
                        target = "Lnet/minecraft/client/gui/FontRenderer;setColor(FFFF)V",
                        ordinal = 0)
            },
            require = 1,
            allow = 1)
    private void injectRainbow3(String text, boolean shadow, CallbackInfo ci) {
        if (this.rainbowEnabled1) {
            GL20.glUseProgram(0);
        }
    }

    @Debug(print = true)
    @Inject(
            method = {"renderStringAtPos"},
            at = {
                @At(
                        value = "INVOKE",
                        target = "Lnet/minecraft/client/gui/FontRenderer;setColor(FFFF)V",
                        ordinal = 1)
            },
            require = 1,
            allow = 1)
    private void injectRainbow4(String text, boolean shadow, CallbackInfo ci) {
        if (this.rainbowEnabled1) {
            GL20.glUseProgram(RainbowFontShader.the.a());
        }
    }

    @ModifyVariable(
            method = {"renderString"},
            at = @At(value = "HEAD"),
            require = 1,
            ordinal = 0,
            argsOnly = true)
    private String renderString(String text) {
        if (text == null) {
            return null;
        }
        if (LiquidBounce.eventManager == null) {
            return text;
        }
        TextEvent textEvent = new TextEvent(text);
        LiquidBounce.eventManager.callEvent(textEvent);
        return textEvent.getText();
    }

    @ModifyVariable(
            method = {"getStringWidth"},
            at = @At(value = "HEAD"),
            require = 1,
            ordinal = 0,
            argsOnly = true)
    private String getStringWidth(String text) {
        if (text == null) {
            return null;
        }
        if (LiquidBounce.eventManager == null) {
            return text;
        }
        TextEvent textEvent = new TextEvent(text);
        LiquidBounce.eventManager.callEvent(textEvent);
        return textEvent.getText();
    }
}
