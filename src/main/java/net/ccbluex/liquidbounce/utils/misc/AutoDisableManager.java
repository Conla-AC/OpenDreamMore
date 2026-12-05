package net.ccbluex.liquidbounce.utils.misc;

import net.ccbluex.liquidbounce.event.EventTarget;
import net.ccbluex.liquidbounce.event.Listenable;
import net.ccbluex.liquidbounce.event.PacketEvent;
import net.ccbluex.liquidbounce.event.UpdateEvent;
import net.ccbluex.liquidbounce.event.WorldEvent;
import net.ccbluex.liquidbounce.injection.backend.PacketImplKt;
import net.ccbluex.liquidbounce.utils.MinecraftInstance;
import net.minecraft.network.play.server.SPacketPlayerPosLook;

public class AutoDisableManager extends MinecraftInstance implements Listenable {
    @EventTarget
    public void onWorld(WorldEvent worldEvent) {
        WorldChangeAutoDisableTask project$1 = new WorldChangeAutoDisableTask(this, "Disabled module");

        ((Thread) project$1).setDaemon(true);

        ((Thread) project$1).start();
    }

    @EventTarget
    public void onUpdate(UpdateEvent updateEvent) {
        if (MinecraftInstance.mc.getThePlayer() == null) return;
        if (MinecraftInstance.mc.getTheWorld() == null) {
            return;
        }
        if (!(MinecraftInstance.mc.getThePlayer().getHealth() <= 0.0f)
                && !MinecraftInstance.mc.getThePlayer().isDead()) {
            return;
        }
        DeathAutoDisableTask project$2 = new DeathAutoDisableTask(this, "Disabled module");

        ((Thread) project$2).setDaemon(true);

        ((Thread) project$2).start();
    }

    @EventTarget
    public void onPacket(PacketEvent packetEvent) {
        if (!(PacketImplKt.unwrap(packetEvent.getPacket()) instanceof SPacketPlayerPosLook)) {
            return;
        }
        LagAutoDisableTask project$3 = new LagAutoDisableTask(this, "Disabled module");

        ((Thread) project$3).setDaemon(true);

        ((Thread) project$3).start();
    }

    @Override
    public boolean handleEvents() {
        return true;
    }
}
