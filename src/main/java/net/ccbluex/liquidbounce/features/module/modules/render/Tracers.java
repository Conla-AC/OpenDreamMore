package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntity;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.util.WVec3;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.entity.EntityTargetingUtils;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.ListValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.opengl.GL11;

@ModuleInfo(
        name = "Tracers",
        description = "Draws a line to targets around you.",
        category = ModuleCategory.RENDER)
public final class Tracers extends Module {
    private final ListValue colorMode;
    private final FloatValue thicknessValue;
    private final IntegerValue rValue;
    private final IntegerValue gValue;
    private final IntegerValue bValue;

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glEnable(2848);

        GL11.glLineWidth(((Number) ((Value) this.thicknessValue).get()).floatValue());
        GL11.glDisable(3553);
        GL11.glDisable(2929);
        GL11.glDepthMask(false);
        GL11.glBegin(1);
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        Iterator iterator2 = iWorldClient.getLoadedEntityList().iterator();
        while (true) {
            Color color;
            Object value;
            IEntity iEntity;

            int intValue;
            String text;
            String text2;
            if (!iterator2.hasNext()) {
                GL11.glEnd();
                GL11.glEnable(3553);
                GL11.glDisable(2848);
                GL11.glEnable(2929);
                GL11.glDepthMask(true);
                GL11.glDisable(3042);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                return;
            }
            iEntity = (IEntity) iterator2.next();
            if (!(Intrinsics.areEqual(iEntity, player) ^ true)
                    || !EntityTargetingUtils.the(iEntity, false)) continue;
            intValue = (int) (player.getDistanceToEntity(iEntity) * 2.0F);
            if (intValue > 255) {
                intValue = 255;
            }
            value = (String) ((Value) this.colorMode).get();
            if (value == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            text2 = (String) value;
            text = text2.toLowerCase();
            Intrinsics.checkExpressionValueIsNotNull(text, "");
            if (!EntityTargetingUtils.the(iEntity)) {
                if (!text.equals("custom")) {
                    if (!text.equals("distancecolor")) {
                        if (text.equals("rainbow")) {

                            color = ColorUtils.rainbow();

                        } else {

                            color = new Color(255, 255, 255, 150);
                        }
                    } else {

                        color = new Color(255 - intValue, intValue, 0, 150);
                    }
                } else {

                    Number number2 = (Number) ((Value) this.rValue).get();
                    Number number3 = (Number) ((Value) this.gValue).get();
                    Number number4 = (Number) ((Value) this.bValue).get();
                    color = new Color(number2.intValue(), number3.intValue(), number4.intValue(), 150);
                }
            } else {

                color = new Color(0, 0, 255, 150);
            }

            value = color;
            this.drawTraces(iEntity, (Color) value);
        }
    }

    private final void drawTraces(IEntity iEntity, Color color) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player != null) {
            double d =
                    iEntity.getLastTickPosX()
                            + (iEntity.getPosX() - iEntity.getLastTickPosX())
                                    * (double)
                                            MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosX();
            double doubleValue =
                    iEntity.getLastTickPosY()
                            + (iEntity.getPosY() - iEntity.getLastTickPosY())
                                    * (double)
                                            MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosY();
            double doubleValue2 =
                    iEntity.getLastTickPosZ()
                            + (iEntity.getPosZ() - iEntity.getLastTickPosZ())
                                    * (double)
                                            MinecraftInstance.mc.getTimer().getRenderPartialTicks()
                            - MinecraftInstance.mc.getRenderManager().getRenderPosZ();
            float f = (float) (-Math.toRadians(player.getRotationPitch()));
            WVec3 wVec3 = new WVec3(0.0, 0.0, 1.0);
            float yaw = (float) (-Math.toRadians(player.getRotationYaw()));

            WVec3 wVec33 = wVec3.rotatePitch(f).rotateYaw(yaw);
            RenderUtilities.the(color);

            GL11.glVertex3d(wVec33.getXCoord(), (double) player.getEyeHeight() + wVec33.getYCoord(), wVec33.getZCoord());
            GL11.glVertex3d(d, doubleValue, doubleValue2);
            GL11.glVertex3d(d, doubleValue, doubleValue2);
            GL11.glVertex3d(d, doubleValue + (double) iEntity.getHeight(), doubleValue2);
            return;
        }
    }

    public Tracers() {
        String[] stringArray = new String[] {"Custom", "DistanceColor", "Rainbow"};

        this.colorMode = new ListValue("Color", stringArray, "Custom");
        this.thicknessValue = new FloatValue("Thickness", 2.0f, 1.0f, 5.0F);
        this.rValue = new IntegerValue("R", 0, 0, 255);
        this.gValue = new IntegerValue("G", 160, 0, 255);
        this.bValue = new IntegerValue("B", 255, 0, 255);
    }
}
