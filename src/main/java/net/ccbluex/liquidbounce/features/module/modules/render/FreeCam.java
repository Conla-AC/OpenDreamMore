package net.ccbluex.liquidbounce.features.module.modules.render;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.player.IEntityOtherPlayerMP;
import net.ccbluex.liquidbounce.api.minecraft.client.multiplayer.IWorldClient;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.MovementUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.FloatValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ModuleInfo(
        name = "FreeCam",
        description = "Allows you to move out of your body.",
        category = ModuleCategory.RENDER)
public final class FreeCam extends Module {
    private final FloatValue speedValue;
    private final BoolValue flyValue;
    private final BoolValue noClipValue;
    private IEntityOtherPlayerMP fakePlayer;
    private double a;
    private double in;
    private double to;

    @Override
    public void onEnable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            return;
        }

        this.a = player.getPosX();

        this.in = player.getPosY();

        this.to = player.getPosZ();
        IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient == null) {
            Intrinsics.throwNpe();
        }
        IEntityOtherPlayerMP iEntityOtherPlayerMP = MinecraftInstance.classProvider.createEntityOtherPlayerMP(iWorldClient, player.getGameProfile());
        iEntityOtherPlayerMP.setRotationYawHead(player.getRotationYawHead());
        iEntityOtherPlayerMP.setRenderYawOffset(player.getRenderYawOffset());
        iEntityOtherPlayerMP.setRotationYawHead(player.getRotationYawHead());
        iEntityOtherPlayerMP.copyLocationAndAnglesFrom(player);
        IWorldClient iWorldClient2 = MinecraftInstance.mc.getTheWorld();
        if (iWorldClient2 == null) {
            Intrinsics.throwNpe();
        }
        iWorldClient2.addEntityToWorld(-1000, iEntityOtherPlayerMP);

        if (((Boolean) ((Value) this.noClipValue).get()).booleanValue()) {
            player.setNoClip(true);
        }

        this.fakePlayer = iEntityOtherPlayerMP;
    }

    @Override
    public void onDisable() {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        if (this.fakePlayer != null) {
            player.setPositionAndRotation(this.a, this.in, this.to, player.getRotationYaw(), player.getRotationPitch());
            IWorldClient iWorldClient = MinecraftInstance.mc.getTheWorld();
            if (iWorldClient == null) {
                Intrinsics.throwNpe();
            }

            IEntityOtherPlayerMP iEntityOtherPlayerMP = this.fakePlayer;
            if (iEntityOtherPlayerMP == null) {
                Intrinsics.throwNpe();
            }
            iWorldClient.removeEntityFromWorld(iEntityOtherPlayerMP.getEntityId());
            IEntityOtherPlayerMP iEntityOtherPlayerMP2 = null;

            this.fakePlayer = iEntityOtherPlayerMP2;
            player.setMotionX(0.0);
            player.setMotionY(0.0);
            player.setMotionZ(0.0);
            return;
        }
    }

    @EventTarget
    public final void onUpdate(@Nullable UpdateEvent updateEvent) {
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) {
            Intrinsics.throwNpe();
        }

        if (((Boolean) ((Value) this.noClipValue).get()).booleanValue()) {
            player.setNoClip(true);
        }
        player.setFallDistance(0.0f);

        if (((Boolean) ((Value) this.flyValue).get()).booleanValue()) {
            float f = ((Number) ((Value) this.speedValue).get()).floatValue();
            player.setMotionY(0.0);
            player.setMotionX(0.0);
            player.setMotionZ(0.0);
            if (MinecraftInstance.mc.getGameSettings().getKeyBindJump().isKeyDown()) {
                player.setMotionY(player.getMotionY() + (double) f);
            }
            if (MinecraftInstance.mc.getGameSettings().getKeyBindSneak().isKeyDown()) {
                player.setMotionY(player.getMotionY() - (double) f);
            }
            MovementUtils.strafe(f);
        }
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {

        int intValue;

        Intrinsics.checkParameterIsNotNull(packetEvent, "");

        IPacket iPacket = packetEvent.getPacket();
        if (!(MinecraftInstance.classProvider.isCPacketPlayer(iPacket)
                        || (intValue =
                                        MinecraftInstance.classProvider.isCPacketEntityAction(iPacket)
                                                ? 1
                                                : 0)
                                != 0)
                && intValue == 0) return;

        ((CancellableEvent) packetEvent).be();
    }

    public FreeCam() {
        this.speedValue = new FloatValue("Speed", 0.8F, 0.1F, 2.0f);
        this.flyValue = new BoolValue("Fly", true);
        this.noClipValue = new BoolValue("NoClip", true);
    }
}
