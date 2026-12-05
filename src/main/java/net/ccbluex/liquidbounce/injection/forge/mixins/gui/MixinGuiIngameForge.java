package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.Animations;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.math.SmoothingUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraftforge.client.GuiIngameForge;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = {GuiIngameForge.class})
public abstract class MixinGuiIngameForge extends MixinGuiInGame {
    public float xScale = 0.0f;

    @Shadow(remap = false)
    abstract boolean pre(RenderGameOverlayEvent.ElementType elementType);

    @Shadow(remap = false)
    abstract void post(RenderGameOverlayEvent.ElementType elementType);

    @Inject(
            method = {"renderChat"},
            slice = {
                @Slice(
                        from =
                                @At(
                                        value = "INVOKE",
                                        target =
                                                "Lnet/minecraftforge/fml/common/eventhandler/EventBus;post(Lnet/minecraftforge/fml/common/eventhandler/Event;)Z",
                                        ordinal = 0,
                                        remap = false))
            },
            at = {@At(value = "RETURN", ordinal = 0)},
            remap = false)
    private void fixProfilerSectionNotEnding(int width, int height, CallbackInfo ci) {
        Minecraft mc = Minecraft.func_71410_x();
        if (mc.field_71424_I.func_76322_c().endsWith("chat")) {
            mc.field_71424_I.func_76319_b();
        }
    }

    @Inject(
            method = {"renderExperience"},
            at = {@At(value = "HEAD")},
            remap = false)
    private void enableExperienceAlpha(int filled, int top, CallbackInfo ci) {
        GlStateManager.func_179141_d();
    }

    @Inject(
            method = {"renderExperience"},
            at = {@At(value = "RETURN")},
            remap = false)
    private void disableExperienceAlpha(int filled, int top, CallbackInfo ci) {
        GlStateManager.func_179118_c();
    }

    @Inject(
            method = {"renderExperience"},
            at = {@At(value = "HEAD")},
            cancellable = true,
            remap = false)
    private void renderExperience(int width, int height, CallbackInfo ci) {
        ci.cancel();

        if (!((Boolean)((HUD) LiquidBounce.moduleManager.requireModule(HUD.class)).getInGameGuiValue().get()).booleanValue()) {
            ci.cancel();
        }
    }

    @Inject(
            method = {"renderToolHighlight"},
            at = {@At(value = "HEAD")},
            cancellable = true,
            remap = false)
    protected void renderToolHighlight(ScaledResolution res, CallbackInfo ci) {
        ci.cancel();

        if (!((Boolean)((HUD) LiquidBounce.moduleManager.requireModule(HUD.class)).getInGameGuiValue().get()).booleanValue()) {
            ci.cancel();
        }
    }

    @Inject(
            method = {"renderFood"},
            at = {@At(value = "HEAD")},
            cancellable = true,
            remap = false)
    private void renderPlayerStats(int width, int height, CallbackInfo ci) {
        ci.cancel();

        if (!((Boolean)((HUD) LiquidBounce.moduleManager.requireModule(HUD.class)).getInGameGuiValue().get()).booleanValue()) {
            ci.cancel();
        }
    }

    @Inject(
            method = {"renderHealth"},
            at = {@At(value = "HEAD")},
            cancellable = true,
            remap = false)
    private void renderHealth(int width, int height, CallbackInfo ci) {
        ci.cancel();

        if (!((Boolean)((HUD) LiquidBounce.moduleManager.requireModule(HUD.class)).getInGameGuiValue().get()).booleanValue()) {
            ci.cancel();
        }
    }

    @Inject(
            method = {"renderArmor"},
            at = {@At(value = "HEAD")},
            cancellable = true,
            remap = false)
    private void renderArmor(int width, int height, CallbackInfo ci) {
        ci.cancel();

        if (!((Boolean)((HUD) LiquidBounce.moduleManager.requireModule(HUD.class)).getInGameGuiValue().get()).booleanValue()) {
            // empty if block
        }
    }

    @Overwrite(remap = false)
    protected void renderPlayerList(int width, int height) {
        Minecraft mc = Minecraft.func_71410_x();
        ScoreObjective scoreobjective = mc.field_71441_e.func_96441_U().func_96539_a(0);
        NetHandlerPlayClient handler = MinecraftInstance.mc2.field_71439_g.field_71174_a;
        if (((mc.func_71387_A()) && (handler.func_175106_d().size() <= 1))
                && (scoreobjective == null)) {

            this.field_175196_v.func_175246_a(false);

        } else {
            this.xScale =
                    SmoothingUtils.the(
                            mc.field_71474_y.field_74321_H.func_151470_d() ? 100.0F : 0.0F,
                            this.xScale,
                            ((String) Animations.say.get()).equalsIgnoreCase("none")
                                    ? 1.0F
                                    : 0.0125F * RenderUtilities.the);
            float rescaled = this.xScale / 100.0F;
            boolean displayable = rescaled > 0.0F;
            this.field_175196_v.func_175246_a(displayable);
            if (!displayable || this.pre(ElementType.PLAYER_LIST)) {
                return;
            }
            GlStateManager.func_179094_E();
            String text = ((String) Animations.say.get()).toLowerCase();
            byte byteValue = -1;
            switch (text) {
                case "none":
                    {
                        byteValue = 2;
                        switch (byteValue) {
                            case 0:
                                {
                                    GlStateManager.func_179109_b(width / 2.0F * (1.0F - rescaled), 0.0F, 0.0F);
                                    GlStateManager.func_179152_a(rescaled, rescaled, rescaled);

                                    break;
                                }
                            case 1:
                                {
                                    GlStateManager.func_179152_a(1.0F, rescaled, 1.0F);
                                    break;
                                }
                            case 2:
                            default:
                                {
                                    break;
                                }
                        }
                        break;
                    }
                case "zoom":
                    {
                        GlStateManager.func_179109_b(width / 2.0F * (1.0F - rescaled), 0.0F, 0.0F);
                        GlStateManager.func_179152_a(rescaled, rescaled, rescaled);

                        break;
                    }
                case "slide":
                    {
                        GlStateManager.func_179152_a(1.0F, rescaled, 1.0F);
                        break;
                    }
                default:
                    {
                        if (!((((text.hashCode() == 3387192)) || ((text.hashCode() == 3744723)))
                                || ((text.hashCode() == 109526449)))) {
                            switch (byteValue) {
                                case 0:
                                    {
                                        GlStateManager.func_179109_b(width / 2.0F * (1.0F - rescaled), 0.0F, 0.0F);
                                        GlStateManager.func_179152_a(rescaled, rescaled, rescaled);

                                        break;
                                    }
                                case 1:
                                    {
                                        GlStateManager.func_179152_a(1.0F, rescaled, 1.0F);
                                        break;
                                    }
                                case 2:
                                default:
                                    {
                                        break;
                                    }
                            }
                        }
                        break;
                    }
            }
            this.field_175196_v.func_175249_a(width, mc.field_71441_e.func_96441_U(), scoreobjective);
            GlStateManager.func_179121_F();
            this.post(ElementType.PLAYER_LIST);
        }
        return;
    }
}
