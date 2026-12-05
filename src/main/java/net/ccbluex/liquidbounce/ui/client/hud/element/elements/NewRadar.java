package net.ccbluex.liquidbounce.ui.client.hud.element.elements;

import java.awt.Color;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.modules.render.CustomColor;
import net.ccbluex.liquidbounce.features.module.modules.render.ESP;
import net.ccbluex.liquidbounce.ui.client.hud.element.AbstractHudElement;
import net.ccbluex.liquidbounce.ui.client.hud.element.Border;
import net.ccbluex.liquidbounce.ui.client.hud.element.HudElementInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.render.ColorBlendUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.render.ShapeRenderer;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Vector2f;

@HudElementInfo(the = "NewRadar")
public final class NewRadar extends AbstractHudElement {
    private final FloatValue sizeValue;
    private final FloatValue viewDistanceValue;
    private final ListValue playerShapeValue;
    private final FloatValue playerSizeValue;
    private final FloatValue in;
    private final BoolValue shadowValue;
    private static final float have;
    public static final NewRadarCompanion the;

    @Override
    @Nullable
    public Border you() {
        float f;
        boolean flag;
        Tessellator tessellator;
        Number number = (Number) ((Value) CustomColor.the).get();
        Number number2 = (Number) ((Value) CustomColor.be).get();
        Number number3 = (Number) ((Value) CustomColor.and).get();
        Number number4 = (Number) ((Value) CustomColor.to).get();
        Color color = new Color(number.intValue(), number2.intValue(), number3.intValue(), number4.intValue());
        Number number5 = (Number) ((Value) CustomColor.the).get();
        Number number6 = (Number) ((Value) CustomColor.be).get();
        Number number7 = (Number) ((Value) CustomColor.and).get();
        Number number8 = (Number) ((Value) CustomColor.to).get();
        Color color2 = new Color(number5.intValue(), number6.intValue(), number7.intValue(), number8.intValue());
        Number number9 = (Number) ((Value) CustomColor.of).get();
        Number number10 = (Number) ((Value) CustomColor.a).get();
        Number number11 = (Number) ((Value) CustomColor.in).get();
        Number number12 = (Number) ((Value) CustomColor.have).get();
        Color color3 = new Color(number9.intValue(), number10.intValue(), number11.intValue(), number12.intValue());
        Number number13 = (Number) ((Value) CustomColor.of).get();
        Number number14 = (Number) ((Value) CustomColor.a).get();
        Number number15 = (Number) ((Value) CustomColor.in).get();
        Number number16 = (Number) ((Value) CustomColor.have).get();
        Color color4 = new Color(number13.intValue(), number14.intValue(), number15.intValue(), number16.intValue());
        IEntity iEntity = MinecraftInstance.mc.getRenderViewEntity();
        f = ((Number) ((Value) this.sizeValue).get()).floatValue();
        float floatValue = ((Number) ((Value) this.viewDistanceValue).get()).floatValue() * 16.0F;
        Number number19 = (Number) ((Value) this.in).get();
        Number number20 = (Number) ((Value) this.in).get();
        double d = ((double) floatValue + (double) number19.floatValue()) * ((double) floatValue + (double) number20.floatValue());
        float floatValue2 = f / 2.0f;
        ShapeRenderer.the(0.0f, 0.0f, f, f, ((Number)((Value) CustomColor.it).get()).floatValue(), ColorBlendUtils.the(color4, 0.85F), color, color3, color2);
        if (((Boolean) ((Value) this.shadowValue).get()).booleanValue()) {
            RenderUtilities.be(0.0f, 0.0f, f, f, 255.0F);
        }
        float floatValue3 = (float) ((AbstractHudElement) this).on();
        float floatValue4 = (float) ((AbstractHudElement) this).recoveredMethod_65ea33ed25a7();
        float floatValue5 = (float) ((AbstractHudElement) this).on();
        boolean flag2;
        float floatValue6 = (float) Math.ceil(f);
        float floatValue7 = floatValue3 + floatValue6;
        floatValue6 = (float) ((AbstractHudElement) this).recoveredMethod_65ea33ed25a7();
        floatValue3 = floatValue7;
        RenderUtilities.a(floatValue5, floatValue4, floatValue3, floatValue6 + (float) Math.ceil(f));
        GL11.glEnable(3089);
        GL11.glPushMatrix();
        GL11.glTranslatef(floatValue2, floatValue2, 0.0f);
        if (iEntity == null) {
            Intrinsics.throwNpe();
        }
        GL11.glRotatef(iEntity.getRotationYaw(), 0.0f, 0.0f, -1.0F);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(3553);
        GL11.glEnable(2848);
        flag2 = StringsKt__StringsJVMKt.equals((String)((Value) this.playerShapeValue).get(), "circle", true);
        Tessellator tessellator2 = tessellator = Tessellator.func_178181_a();
        Intrinsics.checkExpressionValueIsNotNull(tessellator2, "");
        BufferBuilder bufferBuilder = tessellator2.func_178180_c();
        if (flag2) {
            GL11.glEnable(2832);
        }
        float floatValue8 = ((Number) ((Value) this.playerSizeValue).get()).floatValue();
        GL11.glEnable(2881);
        bufferBuilder.func_181668_a(0, DefaultVertexFormats.field_181706_f);
        GL11.glPointSize(floatValue8);
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        Iterator iterator2 = iWorldClient.getLoadedEntityList().iterator();
        while (true) {
            Color color5;
            Vector2f vector2f;
            if (!(iterator2.hasNext())) {
                tessellator.func_78381_a();
                flag = flag2;
                if ((((flag))) || (((flag)))) {

                    GL11.glDisable(2832);
                }
                GL11.glDisable(2881);
                GL11.glEnable(3553);
                GL11.glDisable(3042);
                GL11.glDisable(2848);
                GL11.glDisable(3089);
                GL11.glPopMatrix();
                return new Border(0.0f, 0.0f, f, f);
            } else {
                IEntity iEntity3 = (IEntity) iterator2.next();
                if ((((iEntity3 == null) || (iEntity3 == MinecraftInstance.mc.getThePlayer()))
                                || (!(EntityTargetingUtils.the(iEntity3, false))))
                        || (d
                                < (double)
                                        (vector2f = new Vector2f((float)(iEntity.getPosX() - iEntity3.getPosX()), (float)(iEntity.getPosZ() - iEntity3.getPosZ()))).lengthSquared())) {
                    continue;
                } else {
                    boolean flag3 = ((Number) ((Value) this.in).get()).floatValue() > 0.0f;
                    if (flag3) {
                        GL11.glPushMatrix();
                        GL11.glTranslatef(vector2f.x / floatValue * f, vector2f.y / floatValue * f, 0.0f);
                        GL11.glRotatef(iEntity3.getRotationYaw(), 0.0f, 0.0f, 1.0f);
                    }
                    LiquidBounce he2 = LiquidBounce.INSTANCE;
                    Class<ESP> type = ESP.class;
                    Module module2 = he2.getModuleManager().getModule(type);
                    if (module2 == null) {
                        throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.ESP");
                    }
                    Color color6 = color5 = ((ESP) module2).getColor(iEntity3);
                    Color color7 = color5;
                    Color color8 = color5;
                    bufferBuilder.func_181662_b(vector2f.x / floatValue * f, vector2f.y / floatValue * f, 0.0).func_181666_a(
                                    (float) color6.getRed() / 255.0F,
                                    (float) color7.getGreen() / 255.0F,
                                    (float) color8.getBlue() / 255.0F,
                                    1.0f).func_181675_d();
                    if (!(flag3)) {
                        continue;
                    } else {
                        GL11.glPopMatrix();
                    }
                }
            }
        }
    }

    public NewRadar(double d, double doubleValue) {
        super(d, doubleValue, 0.0f, null, 12, null);
        this.sizeValue = new FloatValue("Size", 90.0F, 30.0F, 500.0F);
        this.viewDistanceValue = new FloatValue("View Distance", 4.0F, 0.5F, 32.0F);
        this.playerShapeValue = new ListValue("Player Shape", new String[] {"Rectangle", "Circle"}, "Circle");
        this.playerSizeValue = new FloatValue("Player Size", 5.0F, 0.5F, 20.0F);
        this.in = new FloatValue("FOV Size", 10.0F, 0.0f, 50.0F);
        this.shadowValue = new BoolValue("Shadow", false);
    }

    public NewRadar(
            double d,
            double doubleValue,
            int intValue,
            DefaultConstructorMarker defaultConstructorMarker) {
        this((intValue & 1) != 0 ? 5.0D : d, (intValue & 2) != 0 ? 130.0D : doubleValue);
    }

    public NewRadar() {
        this(0.0, 0.0, 3, (DefaultConstructorMarker) null);
    }

    static {
        the = new NewRadarCompanion(null);

        have = (float) Math.sqrt(2.0f);
    }
}
