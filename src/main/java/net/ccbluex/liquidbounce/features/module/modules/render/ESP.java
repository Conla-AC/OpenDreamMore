package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityLivingBase;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.renderer.entity.IRenderManager;
import net.ccbluex.liquidbounce.api.minecraft.util.IAxisAlignedBB;
import net.ccbluex.liquidbounce.api.minecraft.util.IIChatComponent;
import net.ccbluex.liquidbounce.api.minecraft.util.ITimer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render2DEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.internal.throwable.LegacyThrowableSlotQuestion;
import net.ccbluex.liquidbounce.ui.font.LegacyFontRenderer;
import net.ccbluex.liquidbounce.utils.ClientUtils;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.ProjectionUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.shader.FramebufferShader;
import net.ccbluex.liquidbounce.utils.render.shader.GlowShader;
import net.ccbluex.liquidbounce.utils.render.shader.OutlineShader;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector2f;
import org.lwjgl.util.vector.Vector3f;

@ModuleInfo(
        name = "ESP",
        description = "Allows you to see targets through walls.",
        category = ModuleCategory.RENDER)
public final class ESP extends Module {
    @JvmField @NotNull public final ListValue modeValue;
    @JvmField @NotNull public final FloatValue be;
    @JvmField @NotNull public final FloatValue and;
    private final FloatValue shaderOutlineRadiusValue;
    private final FloatValue shaderGlowRadiusValue;
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;
    private final BoolValue rainbowValue;
    private final BoolValue teamValue;
    @JvmField public static boolean of;
    public static final LegacyThrowableSlotQuestion a;

    @EventTarget
    public final void onRender3D(@Nullable Render3DEvent render3DEvent) {
        byte index = 4;
        int intValue;

        byte index2 = 3;

        byte index3 = 2;

        String mode = (String) this.modeValue.get();
        Matrix4f matrix4f = ProjectionUtils.the(2982);

        Matrix4f matrix4f2 = ProjectionUtils.the(2983);
        boolean flag = StringsKt__StringsJVMKt.equals(mode, "real2d", true);
        if (flag) {
            intValue = Integer.MIN_VALUE;

            GL11.glPushAttrib(8192);

            GL11.glEnable(3042);
            GL11.glDisable(3553);

            GL11.glDisable(2929);

            GL11.glMatrixMode(5889);
            GL11.glPushMatrix();
            GL11.glLoadIdentity();
            GL11.glOrtho(0.0, MinecraftInstance.mc.getDisplayWidth(), MinecraftInstance.mc.getDisplayHeight(), 0.0, -1.0D, 1.0);

            GL11.glMatrixMode(5888);
            GL11.glPushMatrix();
            GL11.glLoadIdentity();

            GL11.glDisable(2929);

            GL11.glBlendFunc(770, 771);
            MinecraftInstance.classProvider.getGlStateManager().enableTexture2D();
            GL11.glDepthMask(true);
            GL11.glLineWidth(1.0F);
        }

        IWorldClient world = MinecraftInstance.mc.getTheWorld();
        if (world == null) {
            Intrinsics.throwNpe();
        }

        for (IEntity entity : world.getLoadedEntityList()) {
            if (!Intrinsics.areEqual(entity, MinecraftInstance.mc.getThePlayer())
                    && EntityTargetingUtils.the(entity, false)) {
                IEntityLivingBase entity2 = entity.asEntityLivingBase();
                IEntity entity3 = entity2;
                Color color = this.getColor(entity3);

                if (mode == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }

                String text = mode.toLowerCase();
                Intrinsics.checkExpressionValueIsNotNull(text, "");

                intValue = text.hashCode();

                int rgb;

                switch (intValue) {
                    case -1171135301:
                        if (!text.equals("otherbox")) {
                            continue;
                        }
                        break;
                    case -934973296:
                        if (!text.equals("real2d")) {
                            continue;
                        }

                        IRenderManager renderManager = MinecraftInstance.mc.getRenderManager();
                        ITimer timer = MinecraftInstance.mc.getTimer();
                        IAxisAlignedBB axisAlignedBB =
                                entity2.getEntityBoundingBox().offset(-entity2.getPosX(), -entity2.getPosY(), -entity2.getPosZ()).offset(
                                                entity2.getLastTickPosX()
                                                        + (entity2.getPosX()
                                                                        - entity2.getLastTickPosX())
                                                                * timer.getRenderPartialTicks(),
                                                entity2.getLastTickPosY()
                                                        + (entity2.getPosY()
                                                                        - entity2.getLastTickPosY())
                                                                * timer.getRenderPartialTicks(),
                                                entity2.getLastTickPosZ()
                                                        + (entity2.getPosZ()
                                                                        - entity2.getLastTickPosZ())
                                                                * timer.getRenderPartialTicks()).offset(
                                                -renderManager.getRenderPosX(),
                                                -renderManager.getRenderPosY(),
                                                -renderManager.getRenderPosZ());
                        intValue = 134217728;
                        String text2 = "32b";
                        byte byteValue = 24;
                        int intValue2 = 1;
                        String text3 = "44";
                        double[][] doubleValueArrayArray = new double[8][];
                        double[] doubleValueArray = new double[index2];
                        doubleValueArray[0] = axisAlignedBB.getMinX();
                        doubleValueArray[1] = axisAlignedBB.getMinY();
                        doubleValueArray[index3] = axisAlignedBB.getMinZ();
                        doubleValueArrayArray[0] = doubleValueArray;
                        double[] doubleValueArray2 = new double[index2];
                        doubleValueArray2[0] = axisAlignedBB.getMinX();
                        doubleValueArray2[1] = axisAlignedBB.getMaxY();
                        doubleValueArray2[index3] = axisAlignedBB.getMinZ();
                        doubleValueArrayArray[1] = doubleValueArray2;
                        double[] doubleValueArray3 = new double[index2];
                        doubleValueArray3[0] = axisAlignedBB.getMaxX();
                        doubleValueArray3[1] = axisAlignedBB.getMaxY();
                        doubleValueArray3[index3] = axisAlignedBB.getMinZ();
                        doubleValueArrayArray[index3] = doubleValueArray3;
                        double[] doubleValueArray4 = new double[index2];
                        doubleValueArray4[0] = axisAlignedBB.getMaxX();
                        doubleValueArray4[1] = axisAlignedBB.getMinY();
                        doubleValueArray4[index3] = axisAlignedBB.getMinZ();
                        doubleValueArrayArray[index2] = doubleValueArray4;
                        double[] doubleValueArray5 = new double[index2];
                        doubleValueArray5[0] = axisAlignedBB.getMinX();
                        doubleValueArray5[1] = axisAlignedBB.getMinY();
                        doubleValueArray5[index3] = axisAlignedBB.getMaxZ();
                        doubleValueArrayArray[index] = doubleValueArray5;
                        double[] doubleValueArray6 = new double[index2];
                        doubleValueArray6[0] = axisAlignedBB.getMinX();
                        doubleValueArray6[1] = axisAlignedBB.getMaxY();
                        doubleValueArray6[index3] = axisAlignedBB.getMaxZ();
                        doubleValueArrayArray[5] = doubleValueArray6;
                        int intValue3 = 192210995;
                        String text4 = "-19g0379";
                        int intValue4 = 23;
                        double[] doubleValueArray7 = new double[index2];
                        doubleValueArray7[0] = axisAlignedBB.getMaxX();
                        doubleValueArray7[1] = axisAlignedBB.getMaxY();
                        doubleValueArray7[index3] = axisAlignedBB.getMaxZ();
                        doubleValueArrayArray[6] = doubleValueArray7;
                        byte byteValue2 = 112;
                        String text5 = "62";
                        double[] doubleValueArray8 = new double[index2];
                        doubleValueArray8[0] = axisAlignedBB.getMaxX();
                        doubleValueArray8[1] = axisAlignedBB.getMinY();
                        doubleValueArray8[index3] = axisAlignedBB.getMaxZ();
                        doubleValueArrayArray[7] = doubleValueArray8;
                        double[][] doubleValueArrayArray2 = doubleValueArrayArray;
                        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
                        float maX_VALUE = floatCompanionObject.getMAX_VALUE();
                        FloatCompanionObject floatCompanionObject2 = FloatCompanionObject.INSTANCE;
                        float maX_VALUE2 = floatCompanionObject2.getMAX_VALUE();
                        intValue2 = 2052355594;
                        ;;
                        intValue2 = 654435490;
                        ;;;
                        float floatValue = -1.0F;
                        intValue2 = -1082130432;
                        int intValue5 = 1208;
                        ;;
                        float floatValue2 = -1.0F;
                        double[][] doubleValueArrayArray3 = doubleValueArrayArray2;
                        int length = doubleValueArrayArray2.length;
                        int index4 = 0;

                        for (; (index4 < length); index4++) {
                            double[] doubleValueArray9 = doubleValueArrayArray3[index4];
                            Vector2f vector2f =
                                    ProjectionUtils.the(
                                            new Vector3f((float) doubleValueArray9[0], (float) doubleValueArray9[1], (float) doubleValueArray9[index3]),
                                            matrix4f,
                                            matrix4f2,
                                            MinecraftInstance.mc.getDisplayWidth(),
                                            MinecraftInstance.mc.getDisplayHeight());
                            if (vector2f != null) {
                                maX_VALUE = Math.min(vector2f.x, maX_VALUE);
                                maX_VALUE2 = Math.min(vector2f.y, maX_VALUE2);
                                floatValue = Math.max(vector2f.x, floatValue);
                                floatValue2 = Math.max(vector2f.y, floatValue2);
                            }
                        }

                        if (!(maX_VALUE > 0)
                                && !(maX_VALUE2 > 0)
                                && !(floatValue <= MinecraftInstance.mc.getDisplayWidth())
                                && !(floatValue2 <= MinecraftInstance.mc.getDisplayWidth())) {
                            continue;
                        }

                        float red = color.getRed();
                        String text6 = "49";
                        intValue5 = -764335557;
                        ;;
                        float floatValue3 = red / 255.0F;
                        float green = color.getGreen();
                        int intValue6 = -367095576;
                        ;
                        String text7 = "35";
                        float floatValue4 = green / 255.0F;
                        float blue = color.getBlue();
                        ;
                        String text8 = "1dle6qi";
                        byte byteValue3 = 33;
                        intValue4 = 1825642947;
                        String text9 = "49";
                        intValue4 = -1840613659;
                        String text10 = "66";
                        GL11.glColor4f(floatValue3, floatValue4, blue / 255.0F, 1.0F);
                        GL11.glBegin(index3);
                        GL11.glVertex2f(maX_VALUE, maX_VALUE2);
                        GL11.glVertex2f(maX_VALUE, floatValue2);
                        GL11.glVertex2f(floatValue, floatValue2);
                        GL11.glVertex2f(floatValue, maX_VALUE2);
                        GL11.glEnd();
                        continue;
                    case 97739:
                        if (!text.equals("box")) {
                            continue;
                        }
                        break;
                    case 1650:
                        if (text.equals("2d")) {
                            IRenderManager renderManager2 = MinecraftInstance.mc.getRenderManager();
                            ITimer timer2 = MinecraftInstance.mc.getTimer();
                            double doubleValue =
                                    entity2.getLastTickPosX()
                                            + (entity2.getPosX() - entity2.getLastTickPosX())
                                                    * timer2.getRenderPartialTicks()
                                            - renderManager2.getRenderPosX();
                            double doubleValue2 =
                                    entity2.getLastTickPosY()
                                            + (entity2.getPosY() - entity2.getLastTickPosY())
                                                    * timer2.getRenderPartialTicks()
                                            - renderManager2.getRenderPosY();
                            double doubleValue3 =
                                    entity2.getLastTickPosZ()
                                            + (entity2.getPosZ() - entity2.getLastTickPosZ())
                                                    * timer2.getRenderPartialTicks()
                                            - renderManager2.getRenderPosZ();
                            rgb = color.getRGB();
                            Color color2 = Color.BLACK;
                            Intrinsics.checkExpressionValueIsNotNull(Color.BLACK, "");

                            RenderUtilities.the(entity2, doubleValue, doubleValue2, doubleValue3, rgb, color2.getRGB());
                        }
                    default:
                        continue;
                }

                RenderUtilities.the(entity, color, !StringsKt__StringsJVMKt.equals(mode, "otherbox", true));
            }
        }

        if (flag) {
            GL11.glEnable(2929);
            GL11.glMatrixMode(5889);
            GL11.glPopMatrix();

            GL11.glMatrixMode(5888);
            GL11.glPopMatrix();
            GL11.glPopAttrib();
        }
    }

    @EventTarget
    public final void onRender2D(@NotNull Render2DEvent render2DEvent) {
        float f = 0.0F;
        Object value;
        FramebufferShader technology2;
        String text;
        GlowShader baby2;
        Intrinsics.checkParameterIsNotNull(render2DEvent, "");
        value = (String) ((Value) this.modeValue).get();
        String text2 = (String) value;
        if (text2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String text3 = text2.toLowerCase();
        Intrinsics.checkExpressionValueIsNotNull(text3, "");
        text = text3;
        if (!StringsKt__StringsJVMKt.equals(text, "shaderoutline", true)) {

            if (!StringsKt__StringsJVMKt.equals(text, "shaderglow", true)) {
                baby2 = null;

            } else {
                baby2 = GlowShader.to;
            }

            technology2 = baby2;

        } else {
            technology2 = OutlineShader.to;
        }
        if (technology2 == null) {
            return;
        }
        value = technology2;
        float partialTicks = render2DEvent.getPartialTicks();
        ((FramebufferShader) value).the(partialTicks);
        of = false;
        try {
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }
            for (IEntity iEntity2 : iWorldClient.getLoadedEntityList()) {
                if (!EntityTargetingUtils.the(iEntity2, false)) continue;
                MinecraftInstance.mc.getRenderManager().renderEntityStatic(iEntity2, MinecraftInstance.mc.getTimer().getRenderPartialTicks(), true);
            }
        } catch (Exception exception) {
            Exception exception2 = exception;
            ClientUtils.getLogger().error("An error occurred while rendering all entities for shader esp", (Throwable) exception2);
        }
        of = true;
        if (!(StringsKt__StringsJVMKt.equals(text, "shaderoutline", true))) {
            if ((StringsKt__StringsJVMKt.equals(text, "shaderglow", true))) {

                f = ((Number) ((Value) this.shaderGlowRadiusValue).get()).floatValue();

            } else {
                f = 1.0f;
            }
        } else {
            f = ((Number) ((Value) this.shaderOutlineRadiusValue).get()).floatValue();
        }
        float floatValue = f;
        IEntity iEntity3 = null;
        Color color = this.getColor(iEntity3);
        ((FramebufferShader) value).the(color, floatValue, 1.0f);
        return;
    }

    @Override
    @NotNull
    public String getTag() {
        return (String) ((Value) this.modeValue).get();
    }

    @NotNull
    public final Color getColor(@Nullable IEntity entity2) {

        if ((entity2 != null)
                && ((byte) (MinecraftInstance.classProvider.isEntityLivingBase(entity2) ? 1 : 0)
                        != 0)) {
            IEntityLivingBase entity = entity2.asEntityLivingBase();
            if (entity.getHurtTime() > 0) {
                Color color = Color.RED;
                Intrinsics.checkExpressionValueIsNotNull(Color.RED, "");
                return color;
            }
            if (((byte) (EntityTargetingUtils.the(entity) ? 1 : 0) == 0)) {
                if ((Boolean) this.teamValue.get()) {

                    IIChatComponent displayName = entity.getDisplayName();
                    if (displayName != null) {
                        String formattedText = displayName.getFormattedText();
                        int index;
                        if (formattedText == null) {
                            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                        }

                        char[] characterArray = formattedText.toCharArray();
                        Intrinsics.checkExpressionValueIsNotNull(characterArray, "");

                        int intValue = Integer.MAX_VALUE;
                        index = 0;

                        for (int length = characterArray.length; index < length; index++) {
                            if (characterArray[index] == 167 && index + 1 < characterArray.length) {
                                char character = characterArray[index + 1];

                                int index2 = LegacyFontRenderer.the.the(character);
                                if (index2 >= 0 && index2 <= 15) {
                                    intValue = ColorUtils.hexColors[index2];
                                    break;
                                }
                            }
                        }

                        return new Color(intValue);
                    }
                }
                {
                    Boolean rainbow = (Boolean) this.rainbowValue.get();
                    Color color2;
                    if (!rainbow) {
                        int intValue2 = ((Number) this.rValue.get()).intValue();

                        int intValue3 = ((Number) this.gValue.get()).intValue();

                        Number number = (Number) this.bValue.get();
                        color2 = new Color(intValue2, intValue3, number.intValue());
                    } else {
                        color2 = ColorUtils.rainbow();
                    }

                    return color2;
                }
            }
        } else {
            {
                Boolean rainbow = (Boolean) this.rainbowValue.get();
                Color color2;
                if (!rainbow) {
                    int intValue2 = ((Number) this.rValue.get()).intValue();

                    int intValue3 = ((Number) this.gValue.get()).intValue();

                    Number number = (Number) this.bValue.get();
                    color2 = new Color(intValue2, intValue3, number.intValue());
                } else {
                    color2 = ColorUtils.rainbow();
                }

                return color2;
            }
        }

        Color color3 = Color.BLUE;
        Intrinsics.checkExpressionValueIsNotNull(Color.BLUE, "");
        return color3;
    }

    public ESP() {
        this.modeValue = new ListValue("Mode", new String[] { "Box", "OtherBox", "WireFrame", "2D", "Real2D", "Outline", "ShaderOutline", "ShaderGlow" }, "Box");
        this.be = new FloatValue("Outline-Width", 3.0F, 0.5F, 5.0F);
        this.and = new FloatValue("WireFrame-Width", 2.0f, 0.5F, 5.0F);
        this.shaderOutlineRadiusValue = new FloatValue("ShaderOutline-Radius", 1.35F, 1.0f, 2.0f);
        this.shaderGlowRadiusValue = new FloatValue("ShaderGlow-Radius", 2.3F, 2.0f, 3.0F);
        this.rValue = new IntegerValue("R", 255, 0, 255);
        this.gValue = new IntegerValue("G", 255, 0, 255);
        this.bValue = new IntegerValue("B", 255, 0, 255);
        this.rainbowValue = new BoolValue("Rainbow", false);
        this.teamValue = new BoolValue("Team", false);
    }

    static {
        a = new LegacyThrowableSlotQuestion(null);
        of = true;
    }
}
