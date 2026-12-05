package net.ccbluex.liquidbounce.features.module.modules.hyt;

import java.util.concurrent.LinkedBlockingDeque;
import net.ccbluex.liquidbounce.LiquidBounce;
import net.ccbluex.liquidbounce.api.minecraft.network.IPacket;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.features.module.modules.combat.KillAura;
import net.ccbluex.liquidbounce.script.api.global.Chat;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.utils.annotation.ClassProtectionOptions;
import net.ccbluex.liquidbounce.utils.annotation.EnableDisableMarker;
import net.ccbluex.liquidbounce.utils.annotation.PerformanceHint;
import net.ccbluex.liquidbounce.utils.annotation.ProtectionMarkerOf;

@ModuleInfo(name = "HytBlink", description = "LiYingNMSL", category = ModuleCategory.HYT)
@ProtectionMarkerOf
@EnableDisableMarker(the = "enable")
@ClassProtectionOptions(the = "enable")
@PerformanceHint(the = "fast")
public class HytBlink extends Module {
    private boolean the;
    private LinkedBlockingDeque<IPacket> be;

    public HytBlink() {
        this.the = false;
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        IPacket iPacket = packetEvent.getPacket();

        if (this.the) {
            return;
        }
        if (MinecraftInstance.mc.getThePlayer() == null) {
            return;
        }

        if (!iPacket.toString().contains("client")) {
            return;
        }

        this.be.add(iPacket);

        ((CancellableEvent) packetEvent).be();
        Class<KillAura> type = KillAura.class;

        KillAura killAura = (KillAura) LiquidBounce.moduleManager.requireModule(type);

        if (!((Module) killAura).getState()) {
            return;
        }

        ((Module) killAura).setState(false);
    }

    @Override
    public void onEnable() {
        this.the = false;

        this.be = new LinkedBlockingDeque();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onDisable() {
        this.the = true;
        while (true) {
            if (this.be.isEmpty()) {
                return;
            }
            Chat.print("send");

            try {
                MinecraftInstance.mc.getNetHandler().getNetworkManager().sendPacket((IPacket) this.be.take());
            } catch (Exception exception) {
                throw new RuntimeException(exception);
            }
            continue;
        }
    }
}
