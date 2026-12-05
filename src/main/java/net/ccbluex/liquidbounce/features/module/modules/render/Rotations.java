package net.ccbluex.liquidbounce.features.module.modules.render;

import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.client.entity.IEntityPlayerSP;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.api.minecraft.network.play.client.ICPacketPlayer;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.Render3DEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.BowAimbot;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.features.module.modules.world.ChestAura;
import net.ccbluex.liquidbounce.features.module.modules.world.CivBreak;
import net.ccbluex.liquidbounce.features.module.modules.world.Fucker;
import net.ccbluex.liquidbounce.features.module.modules.world.Nuker;
import net.ccbluex.liquidbounce.features.module.modules.world.Scaffold;
import net.ccbluex.liquidbounce.features.module.modules.world.Tower;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.RotationUtils;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import org.jetbrains.annotations.NotNull;

@ModuleInfo(
        name = "Rotations",
        description = "Allows you to see server-sided head and body rotations.",
        category = ModuleCategory.RENDER)
public final class Rotations extends Module {
    private final BoolValue bodyValue;
    private Float playerYaw;

    @EventTarget
    public final void onRender3D(@NotNull Render3DEvent render3DEvent) {
        Intrinsics.checkParameterIsNotNull(render3DEvent, "");
        if (RotationUtils.be == null) return;

        if (!!(Boolean) ((Value) this.bodyValue).get()) return;
        IEntityPlayerSP player = MinecraftInstance.mc.getThePlayer();
        if (player == null) return;

        player.setRotationYawHead(RotationUtils.be.the());
    }

    @EventTarget
    public final void onPacket(@NotNull PacketEvent packetEvent) {
        IEntityPlayerSP player;

        IPacket iPacket;
        Intrinsics.checkParameterIsNotNull(packetEvent, "");
        player = MinecraftInstance.mc.getThePlayer();
        if (!((Boolean) ((Value) this.bodyValue).get()).booleanValue()) {
            return;
        }
        if (!this.shouldRotate()) {
            return;
        }
        if (player == null) {
            return;
        }
        iPacket = packetEvent.getPacket();
        if (!(MinecraftInstance.classProvider.isCPacketPlayerPosLook(iPacket)
                || MinecraftInstance.classProvider.isCPacketPlayerLook(iPacket))) {
            if (this.playerYaw != null) {
                Float f = this.playerYaw;
                if (f == null) {
                    Intrinsics.throwNpe();
                }
                player.setRenderYawOffset(((Number) f).floatValue());
            }
        } else {

            ICPacketPlayer iCPacketPlayer = iPacket.asCPacketPlayer();
            this.playerYaw = Float.valueOf(iCPacketPlayer.getYaw());
            player.setRenderYawOffset(iCPacketPlayer.getYaw());
            player.setRotationYawHead(iCPacketPlayer.getYaw());
            return;
        }

        player.setRotationYawHead(player.getRenderYawOffset());
    }

    private final boolean getState(Class type) {
        return LiquidBounce.INSTANCE.getModuleManager().getModule(type).getState();
    }

    private final boolean shouldRotate() {
        LiquidBounce he2 = LiquidBounce.INSTANCE;
        Class<KillAura> type = KillAura.class;

        Module module2 = he2.getModuleManager().requireModule(type);
        if (module2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type net.ccbluex.liquidbounce.features.module.modules.combat.KillAura");
        }
        KillAura killAura = (KillAura) module2;

        if (!this.getState(Scaffold.class) && !this.getState(Tower.class)) {
            if (this.getState(KillAura.class) && killAura.getTarget() != null) {
                return true;
            }

            if (this.getState(BowAimbot.class)) {
                return true;
            }

            if (this.getState(Fucker.class)) {
                return true;
            }

            if (!this.getState(CivBreak.class)) {
                if (this.getState(Nuker.class)) {
                    return true;
                }

                return this.getState(ChestAura.class);
            }
        }
        return true;
    }

    public Rotations() {
        this.bodyValue = new BoolValue("Body", true);
    }
}
