package net.ccbluex.liquidbounce.features.module.modules.misc;

import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.play.server.ISPacketPosLook;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.Rotation;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "NoRotateSet",
        description = "Prevents the server from rotating your head.",
        category = ModuleCategory.MISC)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public final class NoRotateSet extends Module {
    private final BoolValue confirmValue;
    private final BoolValue confirmIllegalRotationValue;
    private final BoolValue noZeroValue;

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        ISPacketPosLook iSPacketPosLook;
        IEntityPlayerSP player;

        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        IEntityPlayerSP player2 = MinecraftInstance.mc.getThePlayer();
        if (player2 == null) return;
        player = player2;
        if (!MinecraftInstance.classProvider.isSPacketPlayerPosLook(packetEvent.getPacket())) {
            return;
        }
        iSPacketPosLook = packetEvent.getPacket().asSPacketPosLook();
        if (((Boolean) ((Value) this.noZeroValue).get()).booleanValue()
                && iSPacketPosLook.getYaw() == 0.0f
                && iSPacketPosLook.getPitch() == 0.0f) return;
        if (!(((Boolean) ((Value) this.confirmIllegalRotationValue).get()).booleanValue())) {
            if (!((!((iSPacketPosLook.getPitch() <= 90.0F)))
                    || ((!((iSPacketPosLook.getPitch() >= -90.0F)))
                            || (RotationUtils.be == null)))) {
                Rotation rotation = RotationUtils.be;
                if ((iSPacketPosLook.getYaw() != rotation.the())) {
                    Rotation rotation2 = RotationUtils.be;
                    if (!(((iSPacketPosLook.getPitch() == rotation2.be()))
                            || (!(((Boolean) ((Value) this.confirmValue).get()).booleanValue())))) {

                        MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                        MinecraftInstance.classProvider.createCPacketPlayerLook(iSPacketPosLook.getYaw(), iSPacketPosLook.getPitch(), player.getOnGround()));
                    }
                }
            }
        } else {
            if (((Boolean) ((Value) this.confirmValue).get()).booleanValue()) {

                MinecraftInstance.mc.getNetHandler().addToSendQueue(
                                MinecraftInstance.classProvider.createCPacketPlayerLook(iSPacketPosLook.getYaw(), iSPacketPosLook.getPitch(), player.getOnGround()));
            }
        }

        iSPacketPosLook.setYaw(player.getRotationYaw());
        iSPacketPosLook.setPitch(player.getRotationPitch());
    }

    public NoRotateSet() {
        this.confirmValue = new BoolValue("Confirm", true);
        this.confirmIllegalRotationValue = new BoolValue("ConfirmIllegalRotation", false);
        this.noZeroValue = new BoolValue("NoZero", false);
    }
}
