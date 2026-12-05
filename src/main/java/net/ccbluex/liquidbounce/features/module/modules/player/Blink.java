package net.ccbluex.liquidbounce.features.module.modules.player;

import java.awt.Color;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.render.Breadcrumbs;
import net.ccbluex.liquidbounce.injection.backend.PacketImpl;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Throwables;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.utils.render.ColorUtils;
import net.ccbluex.liquidbounce.utils.render.RenderUtilities;
import net.ccbluex.liquidbounce.utils.time.Stopwatch;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.IntegerValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.network.play.client.CPacketConfirmTeleport;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL11;

@ModuleInfo(
        name = "Blink",
        description = "Suspends all movement packets.",
        category = ModuleCategory.PLAYER,
        autoDisableMode = Module$AutoDisableMode.WORLDCHANGE)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class Blink extends Module {
    private final LinkedBlockingQueue<Packet<?>> packets;
    private EntityOtherPlayerMP fakePlayer;
    private boolean disableLogger;
    private final LinkedList<double[]> positions;
    @NotNull private final BoolValue pulseValue;
    private final BoolValue c0FCancelValue;
    private final IntegerValue pulseDelayValue;
    private final Stopwatch have;

    @NotNull
    public final BoolValue getPulseValue() {
        return this.pulseValue;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onEnable() {
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }

        if (!((Boolean) ((Value) this.pulseValue).get()).booleanValue()) {
            World world = MinecraftInstance.mc2.field_71441_e;
            IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
            if (player == null) {
                Intrinsics.throwNpe();
            }

            this.fakePlayer = new EntityOtherPlayerMP(world, player.getGameProfile());

            EntityOtherPlayerMP entityOtherPlayerMP2 = this.fakePlayer;
            if (entityOtherPlayerMP2 == null) {
                Intrinsics.throwNpe();
            }
            entityOtherPlayerMP2.func_82149_j(MinecraftInstance.mc2.field_71439_g);

            if (this.fakePlayer == null) {
                Intrinsics.throwNpe();
            }
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            this.fakePlayer.field_70759_as = player2.getRotationYawHead();
            WorldClient worldClient = MinecraftInstance.mc2.field_71441_e;

            EntityOtherPlayerMP entityOtherPlayerMP3 = this.fakePlayer;
            if (entityOtherPlayerMP3 == null) {
                Intrinsics.throwNpe();
            }
            worldClient.func_73027_a(-114514, entityOtherPlayerMP3);
        }

        LinkedList<double[]> linkedList = this.positions;

        synchronized (linkedList) {
            try {
                LinkedList<double[]> linkedList2 = this.positions;
                double[] dArray = new double[3];
                IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
                if (player3 == null) {
                    Intrinsics.throwNpe();
                }
                dArray[0] = player3.getPosX();
                IEntityPlayerSP player4 = MinecraftInstance.mc.getThePlayer();
                if (player4 == null) {
                    Intrinsics.throwNpe();
                }
                double d = player4.getEntityBoundingBox().getMinY();
                IEntityPlayerSP player5 = MinecraftInstance.mc.getThePlayer();
                if (player5 == null) {
                    Intrinsics.throwNpe();
                }
                dArray[1] = d + (double) (player5.getEyeHeight() / 2.0F);
                IEntityPlayerSP player6 = MinecraftInstance.mc.getThePlayer();
                if (player6 == null) {
                    Intrinsics.throwNpe();
                }
                dArray[2] = player6.getPosZ();
                linkedList2.add(dArray);

                LinkedList<double[]> linkedList3 = this.positions;
                double[] dArray2 = new double[3];
                IEntityPlayerSP player7 = MinecraftInstance.mc.getThePlayer();
                if (player7 == null) {
                    Intrinsics.throwNpe();
                }
                dArray2[0] = player7.getPosX();
                IEntityPlayerSP player8 = MinecraftInstance.mc.getThePlayer();
                if (player8 == null) {
                    Intrinsics.throwNpe();
                }
                dArray2[1] = player8.getEntityBoundingBox().getMinY();
                IEntityPlayerSP player9 = MinecraftInstance.mc.getThePlayer();
                if (player9 == null) {
                    Intrinsics.throwNpe();
                }
                dArray2[2] = player9.getPosZ();
                linkedList3.add(dArray2);
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }

        this.have.the();
    }

    @Override
    public void onDisable() {
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        this.be();

        if (this.fakePlayer != null) {
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }

            EntityOtherPlayerMP entityOtherPlayerMP = this.fakePlayer;
            if (entityOtherPlayerMP == null) {
                Intrinsics.throwNpe();
            }
            iWorldClient.removeEntityFromWorld(entityOtherPlayerMP.func_145782_y());
            EntityOtherPlayerMP entityOtherPlayerMP2 = null;

            this.fakePlayer = entityOtherPlayerMP2;
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {

        Object t;

        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        t = ((PacketImpl) packetEvent.getPacket()).getWrapped();
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }
        if (this.disableLogger) {
            return;
        }
        if (t instanceof CPacketPlayer) {
            ((CancellableEvent) packetEvent).be();
        }
        if (!(t instanceof CPacketPlayer.Position)
                && !(t instanceof CPacketPlayer.PositionRotation)
                && !(t instanceof CPacketPlayerTryUseItem)) {
            if (!(t instanceof CPacketPlayerTryUseItemOnBlock)) {
                if (!(t instanceof CPacketAnimation)) {
                    if (!(t instanceof CPacketEntityAction)) {
                        if (!(t instanceof CPacketUseEntity)) {
                            if (!((Boolean) ((Value) this.c0FCancelValue).get()).booleanValue()) {
                                return;
                            }
                            if (!(t instanceof CPacketConfirmTransaction)) {
                                if (!(t instanceof CPacketConfirmTeleport)) {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }

        ((CancellableEvent) packetEvent).be();

        this.packets.add((Packet<?>) t);
        return;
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
            double[] dArray;
            LinkedList<double[]> linkedList2;
            double[] dArray3;
            try {
                linkedList2 = this.positions;
                double[] dArray2 = new double[3];
                IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
                if (player == null) {
                    Intrinsics.throwNpe();
                }
                dArray2[0] = player.getPosX();
                dArray3 = dArray2;
                dArray = dArray2;
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
            IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
            if (player2 == null) {
                Intrinsics.throwNpe();
            }
            dArray3[1] = player2.getEntityBoundingBox().getMinY();
            IEntityPlayerSP player3 = MinecraftInstance.mc.getThePlayer();
            if (player3 == null) {
                Intrinsics.throwNpe();
            }
            dArray[2] = player3.getPosZ();
            linkedList2.add(dArray);
        }

        if (!((Boolean) ((Value) this.pulseValue).get()).booleanValue()) {
            return;
        }

        long l = ((Number) ((Value) this.pulseDelayValue).get()).intValue();

        if (!this.have.the(l)) {
            return;
        }
        this.be();

        this.have.the();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventTarget
    public final void onRender3D(@Nullable Render3DEvent render3DEvent) {
        Color color;
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<Breadcrumbs> type = Breadcrumbs.class;

        Module module2 = he2.getModuleManager().requireModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.render.Breadcrumbs");
        }
        Breadcrumbs breadcrumbs = (Breadcrumbs) module2;

        if (!((Boolean) ((Value) breadcrumbs.getColorRainbow()).get()).booleanValue()) {
            Number number = (Number) ((Value) breadcrumbs.getRValue()).get();

            Number number2 = (Number) ((Value) breadcrumbs.getGValue()).get();

            Number number3 = (Number) ((Value) breadcrumbs.getBValue()).get();

            color = new Color(number.intValue(), number2.intValue(), number3.intValue());
        } else {
            color = ColorUtils.rainbow();
        }
        Color color3 = color;

        LinkedList<double[]> linkedList = this.positions;

        synchronized (linkedList) {
            try {
                GL11.glPushMatrix();
                GL11.glDisable(3553);
                GL11.glBlendFunc(770, 771);
                GL11.glEnable(2848);
                GL11.glEnable(3042);
                GL11.glDisable(2929);
                MinecraftInstance.mc.getEntityRenderer().disableLightmap();
                GL11.glBegin(3);
                RenderUtilities.the(color3);
                double d = MinecraftInstance.mc.getRenderManager().getViewerPosX();
                double viewerPosY = MinecraftInstance.mc.getRenderManager().getViewerPosY();
                double viewerPosZ = MinecraftInstance.mc.getRenderManager().getViewerPosZ();

                Iterator iterator2 = this.positions.iterator();
                while (true) {
                    if (!iterator2.hasNext()) {
                        GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
                        GL11.glEnd();
                        GL11.glEnable(2929);
                        GL11.glDisable(2848);
                        GL11.glDisable(3042);
                        GL11.glEnable(3553);
                        GL11.glPopMatrix();
                        Unit unit = Unit.INSTANCE;
                        return;
                    }
                    double[] dArray = (double[]) iterator2.next();
                    GL11.glVertex3d(dArray[0] - d, dArray[1] - viewerPosY, dArray[2] - viewerPosZ);
                }
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }
    }

    @Override
    @NotNull
    public String getTag() {
        return String.valueOf(this.packets.size());
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void be() {
        Serializable serializable;

        try {
            this.disableLogger = true;
            while (!this.packets.isEmpty()) {
                Minecraft minecraft = MinecraftInstance.mc2;
                Intrinsics.checkExpressionValueIsNotNull(minecraft, "");
                NetHandlerPlayClient netHandlerPlayClient = minecraft.func_147114_u();
                if (netHandlerPlayClient == null) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(netHandlerPlayClient, "");

                netHandlerPlayClient.func_147298_b().func_179290_a((Packet) this.packets.take());
            }

            this.disableLogger = false;
        } catch (Exception exception) {
            ((Throwable) ((Exception) (serializable = exception))).printStackTrace();

            this.disableLogger = false;
        }

        serializable = this.positions;

        synchronized (serializable) {
            try {
                this.positions.clear();
                Unit unit = Unit.INSTANCE;
                return;
            } catch (Throwable throwable) {
                Throwable throwable2 = throwable;
                throw Throwables.rethrow(throwable2);
            }
        }
    }

    public Blink() {
        this.packets = new LinkedBlockingQueue();
        this.positions = new LinkedList();
        this.pulseValue = new BoolValue("Pulse", false);
        this.c0FCancelValue = new BoolValue("C0FCancel", false);
        this.pulseDelayValue = new IntegerValue("PulseDelay", 1000, 500, 5000);
        this.have = new Stopwatch();
    }
}
