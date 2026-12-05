package net.ccbluex.liquidbounce.injection.forge.mixins.render;

import java.awt.Color;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.features.module.modules.render.Chams;
import net.ccbluex.liquidbounce.features.module.modules.render.ESP;
import net.ccbluex.liquidbounce.features.module.modules.render.NameTags;
import net.ccbluex.liquidbounce.features.module.modules.render.TrueSight;
import net.ccbluex.liquidbounce.injection.backend.EntityLivingBaseImplKt;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.StencilUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SideOnly(value = Side.CLIENT)
@Mixin(value = {RenderLivingBase.class})
public abstract class MixinRendererLivingEntity extends MixinRender {
    @Shadow protected ModelBase field_77045_g;

    @Inject(
            method = {"doRender"},
            at = {@At(value = "HEAD")})
    private <T extends EntityLivingBase> void injectChamsPre(
            T entity,
            double x,
            double y,
            double z,
            float entityYaw,
            float partialTicks,
            CallbackInfo callbackInfo) {
        Chams chams = (Chams) LiquidBounce.moduleManager.requireModule(Chams.class);
        if (chams.getState()
                && ((Boolean) chams.getTargetsValue().get()).booleanValue()
                && EntityTargetingUtils.the(EntityLivingBaseImplKt.wrap(entity), false)) {
            GL11.glEnable(32823);
            GL11.glPolygonOffset(1.0f, -1000000.0f);
        }
    }

    @Inject(
            method = {"doRender"},
            at = {@At(value = "RETURN")})
    private <T extends EntityLivingBase> void injectChamsPost(
            T entity,
            double x,
            double y,
            double z,
            float entityYaw,
            float partialTicks,
            CallbackInfo callbackInfo) {
        Chams chams = (Chams) LiquidBounce.moduleManager.requireModule(Chams.class);
        if (chams.getState()
                && ((Boolean) chams.getTargetsValue().get()).booleanValue()
                && EntityTargetingUtils.the(EntityLivingBaseImplKt.wrap(entity), false)) {
            GL11.glPolygonOffset(1.0f, 1000000.0f);
            GL11.glDisable(32823);
        }
    }

    @Inject(
            method = {"canRenderName"},
            at = {@At(value = "HEAD")},
            cancellable = true)
    private <T extends EntityLivingBase> void canRenderName(
            T entity, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (!ESP.of
                || LiquidBounce.moduleManager.requireModule(NameTags.class).getState()
                        && EntityTargetingUtils.the(EntityLivingBaseImplKt.wrap(entity), false)) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }

    @Overwrite
    protected <T extends EntityLivingBase> void func_77036_a(
            T entitylivingbaseIn,
            float p_77036_2_,
            float p_77036_3_,
            float p_77036_4_,
            float p_77036_5_,
            float p_77036_6_,
            float scaleFactor) {
        boolean visible = !entitylivingbaseIn.func_82150_aj();
        TrueSight trueSight = (TrueSight) LiquidBounce.moduleManager.requireModule(TrueSight.class);
        boolean semiVisible =
                !visible
                        && (!entitylivingbaseIn.func_98034_c(Minecraft.func_71410_x().field_71439_g)
                                || trueSight.getState()
                                        && (Boolean) trueSight.getEntitiesValue().get());
        if ((visible) || (semiVisible)) {
            if (!this.func_180548_c(entitylivingbaseIn)) {
                return;
            }
            if (semiVisible) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 0.15F);
                GlStateManager.func_179132_a(false);
                GL11.glEnable(3042);
                GlStateManager.func_179112_b(770, 771);
                GlStateManager.func_179092_a(516, 0.003921569F);
            }
            ESP esp = (ESP) LiquidBounce.moduleManager.requireModule(ESP.class);
            if (((esp.getState())
                            && (EntityTargetingUtils.the(EntityLivingBaseImplKt.wrap(entitylivingbaseIn), false)))
                    || (!(Minecraft.func_71410_x().field_71441_e.field_72996_f.contains(entitylivingbaseIn)))) {
                Minecraft mc;
                boolean fancyGraphics;
                float gamma;
                mc = Minecraft.func_71410_x();
                fancyGraphics = mc.field_71474_y.field_74347_j;
                mc.field_71474_y.field_74347_j = false;
                gamma = mc.field_71474_y.field_74333_Y;
                mc.field_71474_y.field_74333_Y = 100000.0F;
                String text = ((String) esp.modeValue.get()).toLowerCase();
                byte byteValue = -1;
                switch (text) {
                    case "outline":
                        {
                            byteValue = 1;
                            switch (byteValue) {
                                case 0:
                                    {
                                        GL11.glPushMatrix();
                                        GL11.glPushAttrib(1048575);
                                        GL11.glPolygonMode(1032, 6913);
                                        GL11.glDisable(3553);
                                        GL11.glDisable(2896);
                                        GL11.glDisable(2929);
                                        GL11.glEnable(2848);
                                        GL11.glEnable(3042);
                                        GL11.glBlendFunc(770, 771);
                                        RenderUtilities.the(esp.getColor(EntityLivingBaseImplKt.wrap(entitylivingbaseIn)));
                                        GL11.glLineWidth((Float) esp.and.get());
                                        this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                        GL11.glPopAttrib();
                                        GL11.glPopMatrix();

                                        break;
                                    }
                                case 1:
                                    {
                                        ClientUtils.be();
                                        GlStateManager.func_179117_G();
                                        Color color2 = esp.getColor(EntityLivingBaseImplKt.wrap(entitylivingbaseIn));
                                        StencilUtils.be(color2);
                                        StencilUtils.the((Float) esp.be.get());
                                        this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                        StencilUtils.be(color2);
                                        StencilUtils.the();
                                        this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                        StencilUtils.be(color2);
                                        StencilUtils.be();
                                        this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                        StencilUtils.be(color2);
                                        StencilUtils.the(color2);
                                        this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                        StencilUtils.be(color2);
                                        StencilUtils.and();
                                        StencilUtils.be(Color.WHITE);
                                        break;
                                    }
                                default:
                                    {
                                        break;
                                    }
                            }
                            break;
                        }
                    case "wireframe":
                        {
                            GL11.glPushMatrix();
                            GL11.glPushAttrib(1048575);
                            GL11.glPolygonMode(1032, 6913);
                            GL11.glDisable(3553);
                            GL11.glDisable(2896);
                            GL11.glDisable(2929);
                            GL11.glEnable(2848);
                            GL11.glEnable(3042);
                            GL11.glBlendFunc(770, 771);
                            RenderUtilities.the(esp.getColor(EntityLivingBaseImplKt.wrap(entitylivingbaseIn)));
                            GL11.glLineWidth((Float) esp.and.get());
                            this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                            GL11.glPopAttrib();
                            GL11.glPopMatrix();

                            break;
                        }
                    default:
                        {
                            if (!((text.hashCode() == -1106245566)
                                    || (text.hashCode() == -941784056))) {
                                switch (byteValue) {
                                    case 0:
                                        {
                                            GL11.glPushMatrix();
                                            GL11.glPushAttrib(1048575);
                                            GL11.glPolygonMode(1032, 6913);
                                            GL11.glDisable(3553);
                                            GL11.glDisable(2896);
                                            GL11.glDisable(2929);
                                            GL11.glEnable(2848);
                                            GL11.glEnable(3042);
                                            GL11.glBlendFunc(770, 771);
                                            RenderUtilities.the(esp.getColor(EntityLivingBaseImplKt.wrap(entitylivingbaseIn)));
                                            GL11.glLineWidth((Float) esp.and.get());
                                            this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                            GL11.glPopAttrib();
                                            GL11.glPopMatrix();

                                            break;
                                        }
                                    case 1:
                                        {
                                            ClientUtils.be();
                                            GlStateManager.func_179117_G();
                                            Color color3 = esp.getColor(EntityLivingBaseImplKt.wrap(entitylivingbaseIn));
                                            StencilUtils.be(color3);
                                            StencilUtils.the((Float) esp.be.get());
                                            this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                            StencilUtils.be(color3);
                                            StencilUtils.the();
                                            this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                            StencilUtils.be(color3);
                                            StencilUtils.be();
                                            this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                            StencilUtils.be(color3);
                                            StencilUtils.the(color3);
                                            this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
                                            StencilUtils.be(color3);
                                            StencilUtils.and();
                                            StencilUtils.be(Color.WHITE);
                                            break;
                                        }
                                    default:
                                        {
                                            break;
                                        }
                                }
                            }
                            break;
                        }
                }
                mc.field_71474_y.field_74347_j = fancyGraphics;
                mc.field_71474_y.field_74333_Y = gamma;
            }
            this.field_77045_g.func_78088_a(entitylivingbaseIn, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, scaleFactor);
            if (semiVisible) {
                GlStateManager.func_179084_k();
                GlStateManager.func_179092_a(516, 0.1F);
                GlStateManager.func_179121_F();
                GlStateManager.func_179132_a(true);
            }
        }
        return;
    }
}
