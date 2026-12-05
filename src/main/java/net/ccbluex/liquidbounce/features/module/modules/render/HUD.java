package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.shader.IShaderGroup;
import net.ccbluex.liquidbounce.event.BlurEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.KeyEvent;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.ScreenEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.ColorBlendUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.ColorValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.GlStateManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "HUD",
        description = "Toggles visibility of the HUD.",
        category = ModuleCategory.RENDER,
        array = false)
public final class HUD extends Module {
    @NotNull private ColorValue hudColorValue;
    private final BoolValue inGameGuiValue;
    @NotNull private final BoolValue fontChatValue;
    @NotNull private final IntegerValue globalBlurStrengthValue;
    @NotNull private final BoolValue inventoryParticleValue;
    private final BoolValue guiBlurValue;
    @NotNull private final IntegerValue redValue;
    @NotNull private final IntegerValue greenValue;
    @NotNull private final IntegerValue blueValue;
    @NotNull private final IntegerValue red2Value;
    @NotNull private final IntegerValue green2Value;
    @NotNull private final IntegerValue blue2Value;
    @NotNull private final IntegerValue blurRadiusValue;
    private final Map<String, String> bottomLeftText;

    @NotNull
    public final ColorValue getHudColorValue() {
        return this.hudColorValue;
    }

    public final void the(@NotNull ColorValue culture2) {
        Intrinsics.checkParameterIsNotNull(culture2, "");

        this.hudColorValue = culture2;
    }

    @NotNull
    public final BoolValue getFontChatValue() {
        return this.fontChatValue;
    }

    @NotNull
    public final IntegerValue getGlobalBlurStrengthValue() {
        return this.globalBlurStrengthValue;
    }

    @NotNull
    public final BoolValue getInventoryParticleValue() {
        return this.inventoryParticleValue;
    }

    @NotNull
    public final IntegerValue getRedValue() {
        return this.redValue;
    }

    @NotNull
    public final IntegerValue getGreenValue() {
        return this.greenValue;
    }

    @NotNull
    public final IntegerValue getBlueValue() {
        return this.blueValue;
    }

    @NotNull
    public final IntegerValue getRed2Value() {
        return this.red2Value;
    }

    @NotNull
    public final IntegerValue getGreen2Value() {
        return this.green2Value;
    }

    @NotNull
    public final IntegerValue I() {
        return this.blue2Value;
    }

    @NotNull
    public final IntegerValue getBlurRadiusValue() {
        return this.blurRadiusValue;
    }

    @NotNull
    public final BoolValue getInGameGuiValue() {
        return this.inGameGuiValue;
    }

    private final Color the(HUD hUD) {
        Number number = (Number) ((Value) CustomColor.the).get();

        Number number2 = (Number) ((Value) CustomColor.be).get();

        Number number3 = (Number) ((Value) CustomColor.and).get();
        return new Color(number.intValue(), number2.intValue(), number3.intValue());
    }

    private final Color be(HUD hUD) {
        Number number = (Number) ((Value) CustomColor.of).get();

        Number number2 = (Number) ((Value) CustomColor.a).get();

        Number number3 = (Number) ((Value) CustomColor.in).get();
        return new Color(number.intValue(), number2.intValue(), number3.intValue());
    }

    private final Color[] getClientColors(HUD hUD) {
        Color color = this.mixColors(this.the(hUD), this.be(hUD));
        Color color2 = this.mixColors(this.be(hUD), this.the(hUD));
        return new Color[] {color, color2};
    }

    @EventTarget
    public final void shader(@NotNull BlurEvent blurEvent) {
        Intrinsics.checkParameterIsNotNull(blurEvent, "");
        if (MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) return;
        this.you();
    }

    private final void you() {
        GlStateManager.func_179117_G();
    }

    @EventTarget
    public final void onRender2D(@Nullable Render2DEvent render2DEvent) {
        if (MinecraftInstance.classProvider.isGuiHudDesigner(MinecraftInstance.mc.getCurrentScreen())) {
            return;
        }

        LiquidBounce.INSTANCE.getHud().render(false);
        this.you();
    }

    private final Color mixColors(Color color, Color color2) {
        Color color3 = ColorBlendUtils.the(15, 1, color, color2, (Boolean)((Value) CustomColor.that).get());
        Intrinsics.checkExpressionValueIsNotNull(color3, "");
        return color3;
    }

    private final double calculateBPS() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }
        double d = player.getPosX();
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) {
            Intrinsics.throwNpe();
        }
        double doubleValue = d - player2.getPrevPosX();
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }
        double posZ = player3.getPosZ();
        IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
        if (player4 == null) {
            Intrinsics.throwNpe();
        }

        return (double)
                        MathKt__MathJVMKt.roundToLong(
                                Math.hypot(doubleValue, posZ - player4.getPrevPosZ())
                                        * (double) MinecraftInstance.mc.getTimer().getTimerSpeed()
                                        * 20.0D
                                        * 100.0D)
                / 100.0D;
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        LiquidBounce.INSTANCE.getHud().and();
    }

    @EventTarget
    public final void onKey(@NotNull KeyEvent keyEvent) {
        Intrinsics.checkParameterIsNotNull(keyEvent, "");
        LiquidBounce he2 = LiquidBounce.INSTANCE;

        int key = keyEvent.getKey();

        he2.getHud().handleKey('a', key);
    }

    @EventTarget(ignoreCondition = true)
    public final void onScreen(@NotNull ScreenEvent screenEvent) {
        Intrinsics.checkParameterIsNotNull(screenEvent, "");
        if (MinecraftInstance.mc.getTheWorld() == null
                || MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }

        if (((Module) this).getState()
                && ((Boolean) ((Value) this.guiBlurValue).get()).booleanValue()) {
            ScreenEvent screenEvent2;

            if (!MinecraftInstance.mc.getEntityRenderer().isShaderActive()
                    && (screenEvent2 = screenEvent).getGuiScreen() != null
                    && !MinecraftInstance.classProvider.isGuiChat(screenEvent.getGuiScreen())
                    && !MinecraftInstance.classProvider.isGuiHudDesigner(screenEvent.getGuiScreen())) {
                MinecraftInstance.mc.getEntityRenderer().loadShader(MinecraftInstance.classProvider.createResourceLocation("more/blur.json"));
                return;
            }
        }
        if (MinecraftInstance.mc.getEntityRenderer().getShaderGroup() == null) return;
        IShaderGroup iShaderGroup = MinecraftInstance.mc.getEntityRenderer().getShaderGroup();
        if (iShaderGroup == null) {
            Intrinsics.throwNpe();
        }

        if (!StringsKt__StringsKt.contains((CharSequence) iShaderGroup.getShaderGroupName(), "more/blur.json", false)) return;
        MinecraftInstance.mc.getEntityRenderer().stopUseShader();
    }

    public HUD() {
        Color color = new Color(121, 106, 229);
        this.hudColorValue = new ColorValue("HudColor", color.getRGB());
        this.inGameGuiValue = new BoolValue("InGameGui", false);
        this.fontChatValue = new BoolValue("FontChat", false);
        this.globalBlurStrengthValue = new IntegerValue("GlobalBlurStrength", 1, 1, 20);
        this.inventoryParticleValue = new BoolValue("InventoryParticle", false);
        this.guiBlurValue = new BoolValue("GuiBlur", false);
        this.redValue = new IntegerValue("Red", 255, 0, 255);
        this.greenValue = new IntegerValue("Green", 255, 0, 255);
        this.blueValue = new IntegerValue("Blue", 255, 0, 255);
        this.red2Value = new IntegerValue("Red2", 255, 0, 255);
        this.green2Value = new IntegerValue("Green2", 255, 0, 255);
        this.blue2Value = new IntegerValue("Blue2", 255, 0, 255);
        this.blurRadiusValue = new IntegerValue("BlurRadius", 10, 1, 50);
        this.bottomLeftText = new LinkedHashMap();

        ((Module) this).setState(true);
    }
}
