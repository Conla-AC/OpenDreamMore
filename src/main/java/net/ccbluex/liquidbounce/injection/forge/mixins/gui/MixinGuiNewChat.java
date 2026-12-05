package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.ui.font.UiFontCatalog;
import net.ccbluex.liquidbounce.utils.animation.Interpolation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ChatLine;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = {GuiNewChat.class})
public abstract class MixinGuiNewChat {
    @Shadow @Final private Minecraft field_146247_f;
    @Shadow @Final private List<ChatLine> field_146253_i;
    @Shadow private int field_146250_j;
    @Shadow private boolean field_146251_k;

    @Shadow
    public abstract int func_146232_i();

    @Shadow
    public abstract boolean func_146241_e();

    @Shadow
    public abstract float func_146244_h();

    @Shadow
    public abstract int func_146228_f();

    @Inject(
            method = {"drawChat"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void drawChat(int updateCounter, CallbackInfo callbackInfo) {
        HUD hud = (HUD) LiquidBounce.moduleManager.requireModule(HUD.class);
        if (hud.getState() && ((Boolean) hud.getFontChatValue().get()).booleanValue()) {
            callbackInfo.cancel();
            if (this.field_146247_f.field_71474_y.field_74343_n
                    != EntityPlayer.EnumChatVisibility.HIDDEN) {
                int i = this.func_146232_i();
                boolean flag = false;
                int j = 0;
                int k = this.field_146253_i.size();
                float f = this.field_146247_f.field_71474_y.field_74357_r * 0.9f + 0.1f;
                if (k > 0) {
                    if (this.func_146241_e()) {
                        flag = true;
                    }
                    float floatValue = this.func_146244_h();
                    MathHelper.func_76123_f((float) this.func_146228_f() / floatValue);
                    GlStateManager.func_179094_E();
                    GlStateManager.func_179109_b(2.0f, 20.0f, 0.0f);
                    GlStateManager.func_179152_a(floatValue, floatValue, 1.0f);

                    if (((ArrayList)
                                            this.field_146253_i.stream().filter(
                                                            chatLine -> {
                                                                int j1 = updateCounter - chatLine.func_74540_b();
                                                                double doubleValue = (double) j1 / 200.0;
                                                                doubleValue = 1.0 - doubleValue;
                                                                doubleValue *= 10.0;
                                                                doubleValue = MathHelper.func_151237_a(doubleValue, 0.0, 1.0);
                                                                doubleValue *= doubleValue;
                                                                int intValue = (int)(255.0 * doubleValue);
                                                                if (this.func_146241_e()) {
                                                                    intValue = 255;
                                                                }
                                                                return (intValue = (int)((float) intValue * f)) > 3;
                                                            }).collect(Collectors.toList())).size()
                            < 1) {
                        if (LiquidBounce.INSTANCE.be() > 0.0f) {
                            LiquidBounce.INSTANCE.the(Interpolation.the(LiquidBounce.INSTANCE.be(), -14.0f, 60.0f, 0.3f));
                        } else if (LiquidBounce.INSTANCE.be() != -14.0f) {
                            LiquidBounce.INSTANCE.the(Interpolation.the(LiquidBounce.INSTANCE.be(), -14.0f, 60.0f, 0.3f));
                        }
                    } else {
                        LiquidBounce.INSTANCE.the(
                                Interpolation.the(LiquidBounce.INSTANCE.be(), Math.min(this.func_146241_e() ? 240.0f : 120.0f, LiquidBounce.INSTANCE.and()), 60.0f, 0.3f));
                    }
                    for (int intValue2 = 0;
                            intValue2 + this.field_146250_j < this.field_146253_i.size()
                                    && intValue2 < i;
                            ++intValue2) {
                        int j1;
                        ChatLine chatline = this.field_146253_i.get(intValue2 + this.field_146250_j);
                        if (chatline == null
                                || (j1 = updateCounter - chatline.func_74540_b()) >= 200 && !flag)
                            continue;
                        double doubleValue2 = (double) j1 / 200.0;
                        doubleValue2 = 1.0 - doubleValue2;
                        doubleValue2 *= 10.0;
                        doubleValue2 = MathHelper.func_151237_a(doubleValue2, 0.0, 1.0);
                        doubleValue2 *= doubleValue2;
                        int intValue3 = (int) (255.0 * doubleValue2);
                        if (flag) {
                            intValue3 = 255;
                        }
                        intValue3 = (int) ((float) intValue3 * f);
                        ++j;
                        if (intValue3 <= 3) continue;

                        int j2 = -intValue2 * 9;
                        String s = chatline.func_151461_a().func_150254_d();
                        GlStateManager.func_179147_l();
                        UiFontCatalog.and.and(s, (float) 0 + 7.0f, (float) j2 - 3.0f, 0xFFFFFF + (intValue3 << 24));
                        GlStateManager.func_179118_c();
                        GlStateManager.func_179084_k();
                        LiquidBounce.INSTANCE.be((float) Math.abs(j2) + 1.5f);
                    }
                    GlStateManager.func_179121_F();
                }
            }
        }
    }

    @Inject(
            method = {"getChatComponent"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void getChatComponent(
            int p_getChatComponent_1_,
            int p_getChatComponent_2_,
            CallbackInfoReturnable<ITextComponent> callbackInfo) {
        HUD hud = (HUD) LiquidBounce.moduleManager.requireModule(HUD.class);
        if (hud.getState() && ((Boolean) hud.getFontChatValue().get()).booleanValue()) {
            if (this.func_146241_e()) {
                int lvt_4_1_ = new ScaledResolution(this.field_146247_f).func_78325_e();
                float lvt_5_1_ = this.func_146244_h();
                int lvt_6_1_ = p_getChatComponent_1_ / lvt_4_1_ - 3;
                int lvt_7_1_ = p_getChatComponent_2_ / lvt_4_1_ - 27;
                lvt_6_1_ = MathHelper.func_76141_d((float) lvt_6_1_ / lvt_5_1_);
                lvt_7_1_ = MathHelper.func_76141_d((float) lvt_7_1_ / lvt_5_1_);
                if (lvt_6_1_ >= 0 && lvt_7_1_ >= 0) {
                    int lvt_9_1_;
                    int l = Math.min(this.func_146232_i(), this.field_146253_i.size());
                    if (lvt_6_1_
                                    <= MathHelper.func_76141_d((float) this.func_146228_f() / this.func_146244_h())
                            && lvt_7_1_ < UiFontCatalog.and.be * l + l
                            && (lvt_9_1_ = lvt_7_1_ / UiFontCatalog.and.be + this.field_146250_j)
                                    >= 0
                            && lvt_9_1_ < this.field_146253_i.size()) {
                        ChatLine lvt_10_1_ = this.field_146253_i.get(lvt_9_1_);
                        int j1 = 0;
                        for (ITextComponent lvt_13_1_ : lvt_10_1_.func_151461_a()) {
                            if (!(lvt_13_1_ instanceof TextComponentString)
                                    || (j1 +=
                                                    UiFontCatalog.and.the(GuiUtilRenderComponents.func_178909_a(((TextComponentString) lvt_13_1_).func_150265_g(), false)))
                                            <= lvt_6_1_) continue;
                            callbackInfo.setReturnValue(lvt_13_1_);
                            return;
                        }
                    }
                }
            }
            callbackInfo.setReturnValue(null);
        }
    }
}
