package net.ccbluex.liquidbounce.features.module.modules.render;

import java.awt.Color;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ModuleInfo(
        name = "Breadcrumbs",
        description = "Leaves a trail behind you.",
        category = ModuleCategory.RENDER)
public final class Breadcrumbs extends Module {
    @NotNull private final IntegerValue rValue;
    @NotNull private final IntegerValue gValue;
    @NotNull private final IntegerValue bValue;
    @NotNull private final BoolValue rainbowValue;
    private final LinkedList<double[]> positions;

    @NotNull
    public final IntegerValue getRValue() {
        return this.rValue;
    }

    @NotNull
    public final IntegerValue getGValue() {
        return this.gValue;
    }

    @NotNull
    public final IntegerValue getBValue() {
        return this.bValue;
    }

    @NotNull
    public final BoolValue getColorRainbow() {
        return this.rainbowValue;
    }

    @EventTarget
    public final void onRender3D(@Nullable final Render3DEvent render3DEvent) {
        final Color color =
                this.rainbowValue.get()
                        ? ColorUtils.rainbow()
                        : new Color(((Number) this.rValue.get()).intValue(), ((Number) this.gValue.get()).intValue(), ((Number) this.bValue.get()).intValue());
        final LinkedList<double[]> positions = this.positions;
        synchronized (positions) {
            GL11.glPushMatrix();
            GL11.glDisable(3553);
            GL11.glBlendFunc(770, 771);
            GL11.glEnable(2848);
            GL11.glEnable(3042);
            GL11.glDisable(2929);
            MinecraftInstance.mc.getEntityRenderer().disableLightmap();
            GL11.glBegin(3);
            RenderUtilities.the(color);
            final double viewerPosX = MinecraftInstance.mc.getRenderManager().getViewerPosX();
            final double viewerPosY = MinecraftInstance.mc.getRenderManager().getViewerPosY();
            final double viewerPosZ = MinecraftInstance.mc.getRenderManager().getViewerPosZ();
            for (double[] position : this.positions) {
                GL11.glVertex3d(position[0] - viewerPosX, position[1] - viewerPosY, position[2] - viewerPosZ);
            }
            GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
            GL11.glEnd();
            GL11.glEnable(2929);
            GL11.glDisable(2848);
            GL11.glDisable(3042);
            GL11.glEnable(3553);
            GL11.glPopMatrix();
            final Unit unit = Unit.INSTANCE;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        LinkedList<double[]> linkedList = this.positions;

        synchronized (linkedList) {
            try {
                LinkedList<double[]> linkedList2 = this.positions;
                double[] dArray = new double[3];
                IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                if (player == null) {
                    Intrinsics.throwNpe();
                }
                dArray[0] = player.getPosX();
                IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
                if (player2 == null) {
                    Intrinsics.throwNpe();
                }
                dArray[1] = player2.getEntityBoundingBox().getMinY();
                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                if (player3 == null) {
                    Intrinsics.throwNpe();
                }
                dArray[2] = player3.getPosZ();
                linkedList2.add(dArray);
                return;
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onEnable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        LinkedList<double[]> linkedList = this.positions;

        synchronized (linkedList) {
            double[] dArray;
            LinkedList<double[]> linkedList2;
            try {
                linkedList2 = this.positions;
                double[] dArray2 = new double[3];
                dArray2[0] = player.getPosX();
                dArray2[1] = player.getEntityBoundingBox().getMinY() + (double)(player.getEyeHeight() * 0.5F);
                dArray = dArray2;
                dArray2[2] = player.getPosZ();
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
            linkedList2.add(dArray);

            double[] dArray3 = new double[] { player.getPosX(), player.getEntityBoundingBox().getMinY(), player.getPosZ() };

            this.positions.add(dArray3);
        }
        super.onEnable();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public void onDisable() {
        LinkedList<double[]> linkedList = this.positions;

        // MONITORENTER : linkedList
        try {
        } catch (Throwable throwable) {
            Throwable throwable2 = throwable;
            // MONITOREXIT : linkedList
            throw Throwables.rethrow(throwable2);
        }

        this.positions.clear();
        Unit unit = Unit.INSTANCE;
        // MONITOREXIT : linkedList
        super.onDisable();
    }

    public Breadcrumbs() {
        this.rValue = new IntegerValue("R", 255, 0, 255);
        this.gValue = new IntegerValue("G", 179, 0, 255);
        this.bValue = new IntegerValue("B", 72, 0, 255);
        this.rainbowValue = new BoolValue("Rainbow", false);
        this.positions = new LinkedList();
    }
}
