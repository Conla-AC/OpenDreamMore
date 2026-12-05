package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.IExtractedFunctions;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@HudElementInfo(the = "Model")
public final class Model extends AbstractHudElement {
    private final ListValue yawValue;
    private final FloatValue customYawValue;
    private final ListValue pitchValue;
    private final FloatValue customPitchValue;
    private float a;
    private boolean in;

    @NotNull
    @Override
    public Border you() {
        String yaw = (String) this.yawValue.get();
        int intValue;
        if (yaw == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        float floatValue;

        String text = yaw.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text, "");
        yaw = text;
        switch (yaw) {
            case "animation":
                {
                    intValue = RenderUtilities.the;
                    if (!this.in) {
                        if (!(this.a >= -70.0F)) {
                            this.in = true;

                            this.a = -70.0F;
                        } else {
                            this.a = this.a - 0.12F * intValue;
                        }
                    } else {
                        if (!(this.a <= 70.0F)) {
                            this.in = false;

                            this.a = 70.0F;
                        } else {
                            this.a = this.a + 0.12F * intValue;
                        }
                    }
                    floatValue = this.a;
                    break;
                }
            case "player":
                {
                    IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                    if (player == null) {
                        Intrinsics.throwNpe();
                    }
                    floatValue = player.getRotationYaw();
                    break;
                }
            case "custom":
                {
                    floatValue = ((Number) this.customYawValue.get()).floatValue();
                    break;
                }
            default:
                {
                    floatValue = 0.0F;

                    break;
                }
        }

        float floatValue2 = floatValue;

        String pitch = (String) this.pitchValue.get();

        if (pitch == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }

        String text2 = pitch.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text2, "");
        int intValue2 = text2.hashCode();
        switch (intValue2) {
            case -985752863:
                {
                    if (!text2.equals("player")) {
                        floatValue = 0.0F;

                        break;
                    }

                    IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                    if (player2 == null) {
                        Intrinsics.throwNpe();
                    }
                    floatValue = player2.getRotationPitch();
                    break;
                }
            case -1349088399:
                {
                    if (text2.equals("custom")) {
                        floatValue = ((Number) this.customPitchValue.get()).floatValue();
                        break;
                    }

                    floatValue = 0.0F;

                    break;
                }
            default:
                {
                    floatValue = 0.0F;

                    break;
                }
        }

        float floatValue3 = floatValue;
        if (floatValue3 > 0) {
            floatValue = -floatValue3;
        } else {
            floatValue = Math.abs(floatValue3);
        }

        float floatValue4 = floatValue;
        IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
        if (player3 == null) {
            Intrinsics.throwNpe();
        }

        this.the(floatValue2, floatValue4, player3);

        float floatValue5 = -30.0F;

        return new Border(30.0F, 10.0F, floatValue5, (-100.0F));
    }

    private final void the(float f, float floatValue, IEntityLivingBase iEntityLivingBase) {
        MinecraftInstance.classProvider.getGlStateManager().resetColor();
        MinecraftInstance.classProvider.getGlStateManager().enableColorMaterial();
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 0.0f, 50.0F);
        GL11.glScalef(-50.0F, 50.0F, 50.0F);
        GL11.glRotatef(180.0F, 0.0f, 0.0f, 1.0f);
        float renderYawOffset = iEntityLivingBase.getRenderYawOffset();
        float rotationYaw = iEntityLivingBase.getRotationYaw();
        float rotationPitch = iEntityLivingBase.getRotationPitch();
        float prevRotationYawHead = iEntityLivingBase.getPrevRotationYawHead();
        float rotationYawHead = iEntityLivingBase.getRotationYawHead();
        GL11.glRotatef(135.0F, 0.0f, 1.0f, 0.0f);
        Model.recoveredMethod_e7f727e1676a().enableStandardItemLighting();
        GL11.glRotatef(-135.0F, 0.0f, 1.0f, 0.0f);
        float floatValue2 = floatValue / 40.0F;

        GL11.glRotatef(-((float) Math.atan(floatValue2)) * 20.0F, 1.0f, 0.0f, 0.0f);
        floatValue2 = f / 40.0F;
        IEntityLivingBase entity = iEntityLivingBase;

        float floatValue3 = (float) Math.atan(floatValue2);
        entity.setRenderYawOffset(floatValue3 * 20.0F);
        floatValue2 = f / 40.0F;
        entity = iEntityLivingBase;

        floatValue3 = (float) Math.atan(floatValue2);
        entity.setRotationYaw(floatValue3 * 40.0F);
        floatValue2 = floatValue / 40.0F;
        entity = iEntityLivingBase;

        floatValue3 = (float) Math.atan(floatValue2);
        entity.setRotationPitch(-floatValue3 * 20.0F);
        iEntityLivingBase.setRotationYawHead(iEntityLivingBase.getRotationYaw());
        iEntityLivingBase.setPrevRotationYawHead(iEntityLivingBase.getRotationYaw());
        GL11.glTranslatef(0.0f, 0.0f, 0.0f);
        IRenderManager iRenderManager = MinecraftInstance.mc.getRenderManager();
        iRenderManager.setPlayerViewY(180.0F);
        iRenderManager.setRenderShadow(false);
        iRenderManager.renderEntityWithPosYaw(iEntityLivingBase, 0.0, 0.0, 0.0, 0.0f, 1.0f);
        iRenderManager.setRenderShadow(true);
        iEntityLivingBase.setRenderYawOffset(renderYawOffset);
        iEntityLivingBase.setRotationYaw(rotationYaw);
        iEntityLivingBase.setRotationPitch(rotationPitch);
        iEntityLivingBase.setPrevRotationYawHead(prevRotationYawHead);
        iEntityLivingBase.setRotationYawHead(rotationYawHead);
        GL11.glPopMatrix();
        Model.recoveredMethod_e7f727e1676a().disableStandardItemLighting();
        MinecraftInstance.classProvider.getGlStateManager().disableRescaleNormal();
        Model.recoveredMethod_e7f727e1676a().setActiveTextureLightMapTexUnit();
        MinecraftInstance.classProvider.getGlStateManager().disableTexture2D();
        Model.recoveredMethod_e7f727e1676a().setActiveTextureDefaultTexUnit();
        MinecraftInstance.classProvider.getGlStateManager().resetColor();
    }

    public Model(double d, double doubleValue) {
        super(d, doubleValue, 0.0f, null, 12, null);
        String[] stringArray = new String[] {"Player", "Animation", "Custom"};

        this.yawValue = new ListValue("Yaw", stringArray, "Animation");
        this.customYawValue = new FloatValue("CustomYaw", 0.0f, (-180.0F), 180.0F);
        this.pitchValue = new ListValue("Pitch", new String[] {"Player", "Custom"}, "Player");
        this.customPitchValue = new FloatValue("CustomPitch", 0.0f, (-90.0F), 90.0F);
    }

    public Model(
            double d,
            double doubleValue,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this((intValue & 1) != 0 ? 40.0D : d, (intValue & 2) != 0 ? 100.0D : doubleValue);
    }

    public Model() {
        this(0.0, 0.0, 3, (DefaultConstructorMarker) null);
    }

    public static final IExtractedFunctions recoveredMethod_e7f727e1676a() {
        return MinecraftInstance.functions;
    }
}
