package net.ccbluex.liquidbounce.features.module.modules.movement;

import java.util.Iterator;
import java.util.LinkedList;
import net.ccbluex.liquidbounce.event.CancellableEvent;
import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.MoveEvent;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.features.module.Module;
import net.ccbluex.liquidbounce.features.module.Module$AutoDisableMode;
import net.ccbluex.liquidbounce.features.module.ModuleCategory;
import net.ccbluex.liquidbounce.features.module.ModuleInfo;
import net.ccbluex.liquidbounce.injection.backend.PacketImplKt;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.ccbluex.liquidbounce.value.BoolValue;
import net.ccbluex.liquidbounce.value.Value;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.client.CPacketPlayer;

@ModuleInfo(
        name = "NoC03s",
        description = "OMG",
        category = ModuleCategory.MOVEMENT,
        autoDisableMode = Module$AutoDisableMode.WORLDCHANGE)
public class NoC03s extends Module {
    private final BoolValue betterValue;
    private final LinkedList<CPacketConfirmTransaction> be;

    public NoC03s() {
        this.betterValue = new BoolValue("Better", false);
        this.be = new LinkedList();
    }

    @EventTarget
    public void onMove(MoveEvent moveEvent) {
        moveEvent.of();
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        Packet<?> packet = PacketImplKt.unwrap(packetEvent.getPacket());
        if (packet instanceof CPacketPlayer) {
            ((CancellableEvent) packetEvent).be();
        }
        if (!(packet instanceof CPacketConfirmTransaction)) {
            return;
        }

        if (!((Boolean) ((Value) this.betterValue).get()).booleanValue()) {
            return;
        }

        this.be.add((CPacketConfirmTransaction) packet);

        ((CancellableEvent) packetEvent).be();
    }

    @EventTarget
    public void onWorld(WorldEvent worldEvent) {
        ((Module) this).toggle();

        Iterator iterator2 = this.be.iterator();
        while (true) {
            if (!iterator2.hasNext()) {
                this.be.clear();
                return;
            }
            CPacketConfirmTransaction cPacketConfirmTransaction = (CPacketConfirmTransaction) iterator2.next();
            MinecraftInstance.mc2.func_147114_u().func_147297_a(cPacketConfirmTransaction);
        }
    }

    @Override
    public void onDisable() {
        Iterator iterator2 = this.be.iterator();
        while (true) {
            if (!iterator2.hasNext()) {
                this.be.clear();
                return;
            }
            CPacketConfirmTransaction cPacketConfirmTransaction = (CPacketConfirmTransaction) iterator2.next();
            MinecraftInstance.mc2.func_147114_u().func_147297_a(cPacketConfirmTransaction);
        }
    }
}
