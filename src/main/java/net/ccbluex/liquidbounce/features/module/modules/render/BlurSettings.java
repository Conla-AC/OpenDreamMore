package net.ccbluex.liquidbounce.features.module.modules.render;

import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.event.BlurEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.render.shader.GaussianBlurPassShader;
import net.ccbluex.liquidbounce.render.shader.KawaseBlurShader;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.GaussianBlurRenderer;
import net.ccbluex.liquidbounce.utils.render.stencil.BlurFramebufferStencil;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.minecraft.client.shader.Framebuffer;

@ModuleInfo(name = "BlurSettings", description = "Shader effect.", category = ModuleCategory.RENDER)
public class BlurSettings extends Module {
    private final IntegerValue blurIterationsValue;
    private final IntegerValue blurOffsetValue;
    public BoolValue blurValue;
    public ListValue blurModeValue;
    public IntegerValue blurRadiusValue;
    public BoolValue shadowOnValue;
    public IntegerValue shadowRadiusValue;
    public IntegerValue shadowOffsetValue;
    public Framebuffer to;

    public BlurSettings() {
        this.blurIterationsValue = new IntegerValue("BlurIterations", 4, 1, 15);
        this.blurOffsetValue = new IntegerValue("BlurOffset", 3, 1, 20);
        this.blurValue = new BoolValue("Blur", false);
        this.blurModeValue = new ListValue("BlurMode", new String[] {"Kawase", "Gaussian"}, "Gaussian");
        this.blurRadiusValue = new IntegerValue("BlurRadius", 6, 1, 60);
        this.shadowOnValue = new BoolValue("ShadowOn", false);
        this.shadowRadiusValue = new IntegerValue("ShadowRadius", 6, 1, 60);
        this.shadowOffsetValue = new IntegerValue("ShadowOffset", 2, 1, 15);
        this.to = new Framebuffer(1, 1, false);
    }

    public void the() {
        if (((Boolean) this.blurValue.get())) {
            BlurFramebufferStencil.the();
            LiquidBounce.eventManager.callEvent(new BlurEvent(false));
            BlurFramebufferStencil.the(1);
            String blurMode = (String) this.blurModeValue.get();
            byte byteValue = -1;
            int intValue = blurMode.hashCode();
            switch (intValue) {
                case -1461628389:
                    {
                        boolean flag = blurMode.equals("Gaussian");
                        boolean flag2;
                        if (((flag))) {

                            GaussianBlurPassShader.the(((Integer) this.blurRadiusValue.getValue()).floatValue());
                        }
                        break;
                    }
                case -2054557422:
                    {
                        boolean flag4 = blurMode.equals("Kawase");

                        if (((flag4))) {
                            byteValue = 1;

                            switch (byteValue ^ 1062919659) {
                                case 1062919658:
                                    {
                                        IntegerValue blurIterationsValue = this.blurIterationsValue;
                                        Integer value = (Integer) blurIterationsValue.getValue();
                                        int intValue3 = value.intValue();
                                        IntegerValue blurOffsetValue = this.blurOffsetValue;
                                        Integer value2 = (Integer) blurOffsetValue.getValue();
                                        KawaseBlurShader.the(intValue3, value2.intValue());
                                        break;
                                    }
                                case 1062919659:
                                    {
                                        GaussianBlurPassShader.the(((Integer) this.blurRadiusValue.getValue()).floatValue());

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
                default:
                    {
                        switch (byteValue ^ 1062919659) {
                            case 1062919658:
                                {
                                    IntegerValue blurIterationsValue = this.blurIterationsValue;
                                    Integer value = (Integer) blurIterationsValue.getValue();
                                    int intValue3 = value.intValue();
                                    IntegerValue blurOffsetValue = this.blurOffsetValue;
                                    Integer value2 = (Integer) blurOffsetValue.getValue();
                                    KawaseBlurShader.the(intValue3, value2.intValue());
                                    break;
                                }
                            case 1062919659:
                                {
                                    GaussianBlurPassShader.the(((Integer) this.blurRadiusValue.getValue()).floatValue());

                                    break;
                                }
                            default:
                                {
                                    break;
                                }
                        }
                        break;
                    }
            }
            BlurFramebufferStencil.be();
        }
        if ((Boolean) this.shadowOnValue.get()) {
            this.to = RenderUtilities.the(this.to);
            this.to.func_147614_f();
            this.to.func_147610_a(true);

            LiquidBounce.eventManager.callEvent(new BlurEvent(true));
            this.to.func_147609_e();

            GaussianBlurRenderer.the(this.to.field_147617_g, ((Integer) this.shadowRadiusValue.get()).intValue(), ((Integer) this.shadowOffsetValue.get()).intValue());
        }
        return;
    }
}
