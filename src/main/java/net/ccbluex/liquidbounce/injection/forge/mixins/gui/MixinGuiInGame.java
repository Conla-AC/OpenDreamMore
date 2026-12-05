package net.ccbluex.liquidbounce.injection.forge.mixins.gui;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.features.module.modules.render.AntiBlind;
import net.ccbluex.liquidbounce.features.module.modules.render.BlurSettings;
import net.ccbluex.liquidbounce.features.module.modules.render.HUD;
import net.ccbluex.liquidbounce.features.module.modules.render.NoScoreboard;
import net.ccbluex.liquidbounce.ui.client.hud.element.elements.Scoreboard;
import net.ccbluex.liquidbounce.ui.font.AwtGlyphFontRenderer;
import net.ccbluex.liquidbounce.utils.reflect.ClassLookupCache;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {GuiIngame.class})
public abstract class MixinGuiInGame extends MixinGui {
    @Shadow @Final protected static ResourceLocation field_110330_c;
    @Shadow @Final protected Minecraft field_73839_d;
    @Shadow public GuiPlayerTabOverlay field_175196_v;

    @Shadow
    protected abstract void func_184044_a(
            int intValue,
            int intValue2,
            float floatValue,
            EntityPlayer entityPlayer,
            ItemStack itemStack);

    @Inject(
            method = {"renderScoreboard"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void renderScoreboard(CallbackInfo callbackInfo) {
        if (LiquidBounce.moduleManager.requireModule(HUD.class).getState()
                        && NoScoreboard.the.getState()
                || LiquidBounce.hud.the().contains(new Scoreboard())) {
            callbackInfo.cancel();
        }
    }

    @Overwrite
    protected void func_180479_a(ScaledResolution sr, float partialTicks) {
        if (Minecraft.func_71410_x().func_175606_aa() instanceof EntityPlayer) {
            float floatValue;
            EntityPlayer entityPlayer = (EntityPlayer) this.field_73839_d.func_175606_aa();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            EnumHandSide enumhandside = entityPlayer.func_184591_cq().func_188468_a();
            int middleScreen = sr.func_78326_a() / 2;
            float f = this.field_73735_i;

            this.field_73735_i = -90.0f;
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GuiIngame.func_73734_a(middleScreen - 91, sr.func_78328_b() - 24, middleScreen + 90, sr.func_78328_b(), Integer.MIN_VALUE);
            GuiIngame.func_73734_a(
                    middleScreen - 91 - 1 + entityPlayer.field_71071_by.field_70461_c * 20 + 1,
                    sr.func_78328_b() - 24,
                    middleScreen - 91 - 1 + entityPlayer.field_71071_by.field_70461_c * 20 + 22,
                    sr.func_78328_b() - 22 - 1 + 24,
                    Integer.MAX_VALUE);
            this.field_73839_d.func_110434_K().func_110577_a(field_110330_c);
            this.field_73735_i = f;
            GlStateManager.func_179091_B();
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(
                    GlStateManager.SourceFactor.SRC_ALPHA,
                    GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
                    GlStateManager.SourceFactor.ONE,
                    GlStateManager.DestFactor.ZERO);
            RenderHelper.func_74520_c();
            for (int l = 0; l < 9; ++l) {
                this.func_184044_a(middleScreen - 90 + l * 20 + 2, sr.func_78328_b() - 16 - 3, partialTicks, entityPlayer, entityPlayer.field_71071_by.field_70462_a.get(l));
            }
            if (this.field_73839_d.field_71474_y.field_186716_M == 2
                    && (floatValue = this.field_73839_d.field_71439_g.func_184825_o(0.0f)) < 1.0f) {
                int intValue = sr.func_78328_b() - 20;
                int j2 = middleScreen + 91 + 6;
                if (enumhandside == EnumHandSide.RIGHT) {
                    j2 = middleScreen - 91 - 22;
                }
                this.field_73839_d.func_110434_K().func_110577_a(Gui.field_110324_m);
                int k1 = (int) (floatValue * 19.0f);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                this.func_73729_b(j2, intValue, 0, 94, 18, 18);
                this.func_73729_b(j2, intValue + 18 - k1, 18, 112 - k1, 18, k1);
            }
            RenderHelper.func_74518_a();
            GlStateManager.func_179101_C();
            GlStateManager.func_179084_k();
        }
    }

    @Inject(
            method = {"renderHotbar"},
            at = {@At(value = "RETURN")})
    private void renderTooltipPost(
            ScaledResolution sr, float partialTicks, CallbackInfo callbackInfo) {
        if (!ClassLookupCache.the("net.labymod.api.LabyModAPI")) {
            ((BlurSettings) LiquidBounce.moduleManager.requireModule(BlurSettings.class)).the();
            LiquidBounce.eventManager.callEvent(new Render2DEvent(partialTicks));
            AwtGlyphFontRenderer.the.and();
        }
    }

    @Inject(
            method = {"renderPumpkinOverlay"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private void renderPumpkinOverlay(CallbackInfo callbackInfo) {
        AntiBlind antiBlind = (AntiBlind) LiquidBounce.moduleManager.requireModule(AntiBlind.class);
        if (antiBlind.getState() && ((Boolean) antiBlind.getPumpkinValue().get()).booleanValue()) {
            callbackInfo.cancel();
        }
    }
}
